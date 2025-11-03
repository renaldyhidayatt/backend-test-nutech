package com.nutech.renaldyhidayatt.simsppob.repository.user;

import java.util.Optional;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.auth.RegisterRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.profile.UpdateUserProfile;
import com.nutech.renaldyhidayatt.simsppob.models.user.User;

public interface UserRepositoryCustom {
    Optional<User> findByEmail(String email);

    Boolean existsByEmail(String email);

    Optional<Integer> findBalanceByEmail(String email);

    User updateUserBalance(String email, Integer balance);

    User createUser(RegisterRequest createdUser);

    User updateUserProfile(String email, UpdateUserProfile userProfile);

    User updateUserImage(String email, String image);
}
