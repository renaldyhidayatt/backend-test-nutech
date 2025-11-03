package com.nutech.renaldyhidayatt.simsppob.repository.user;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.auth.RegisterRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.profile.UpdateUserProfile;
import com.nutech.renaldyhidayatt.simsppob.exception.ResourceNotFoundException;
import com.nutech.renaldyhidayatt.simsppob.models.user.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class UserRepositoryImpl implements UserRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Optional<User> findByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = :email LIMIT 1";
        try {
            User user = (User) em.createNativeQuery(sql, User.class)
                    .setParameter("email", email)
                    .getSingleResult();
            return Optional.ofNullable(user);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public Boolean existsByEmail(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = :email";
        Number count = (Number) em.createNativeQuery(sql)
                .setParameter("email", email)
                .getSingleResult();
        return count.intValue() > 0;
    }

    @Override
    public Optional<Integer> findBalanceByEmail(String email) {
        String sql = "SELECT balance FROM users WHERE email = :email";

        try {
            var query = em.createNativeQuery(sql);
            query.setParameter("email", email);

            Object result = query.getSingleResult();
            if (result == null) {
                return Optional.empty();
            }

            Integer balance = Integer.parseInt(result.toString());
            return Optional.of(balance);

        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public User createUser(RegisterRequest req) {
        String sql = """
                    INSERT INTO users (firstname, lastname, email, password, profile_image, created_on, updated_on)
                    VALUES (:firstName, :lastName, :email, :password, :profileImage, NOW(), NOW())
                """;

        em.createNativeQuery(sql)
                .setParameter("firstName", req.getFirstName())
                .setParameter("lastName", req.getLastName())
                .setParameter("email", req.getEmail())
                .setParameter("password", req.getPassword())
                .setParameter("profileImage", "")
                .executeUpdate();

        return findByEmail(req.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Gagal mengambil data user setelah insert."));
    }

    @Override
    public User updateUserProfile(String email, UpdateUserProfile req) {
        String sql = """
                    UPDATE users
                    SET firstname = :firstName,
                        lastname = :lastName,
                        updated_at = NOW()
                    WHERE email = :email
                """;

        int updated = em.createNativeQuery(sql)
                .setParameter("firstName", req.getFirstName())
                .setParameter("lastName", req.getLastName())
                .setParameter("email", email)
                .executeUpdate();

        if (updated == 0) {
            throw new ResourceNotFoundException("User tidak ditemukan untuk email: " + email);
        }

        return findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan setelah update profile"));
    }

    @Override
    public User updateUserImage(String email, String image) {
        String sql = """
                    UPDATE users
                    SET profile_image = :image,
                        updated_at = NOW()
                    WHERE email = :email
                """;

        int updated = em.createNativeQuery(sql)
                .setParameter("image", image)
                .setParameter("email", email)
                .executeUpdate();

        if (updated == 0) {
            throw new ResourceNotFoundException("User tidak ditemukan untuk email: " + email);
        }

        return findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan setelah update balance"));
    }

    @Override
    public User updateUserBalance(String email, Integer balance) {
        String sql = """
                    UPDATE users
                    SET balance = :balance,
                        updated_at = NOW()
                    WHERE email = :email
                """;

        int updated = em.createNativeQuery(sql)
                .setParameter("balance", balance)
                .setParameter("email", email)
                .executeUpdate();

        if (updated == 0) {
            throw new ResourceNotFoundException("User tidak ditemukan untuk email: " + email);
        }

        return findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan setelah update balance"));
    }

}
