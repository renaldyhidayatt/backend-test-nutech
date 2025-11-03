package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.util.Optional;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.balance.BalanceResponse;
import com.nutech.renaldyhidayatt.simsppob.models.user.User;
import com.nutech.renaldyhidayatt.simsppob.repository.user.UserRepository;
import com.nutech.renaldyhidayatt.simsppob.security.UserDetailsImpl;
import com.nutech.renaldyhidayatt.simsppob.service.BalanceService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class BalanceImplService implements BalanceService {

    private final UserRepository userRepository;

    @Override
    public ApiResponse<BalanceResponse> findBalance() {
        try {
            Optional<User> currentUserOpt = checkCurrentUser();
            if (currentUserOpt.isEmpty()) {
                log.warn("Token tidak valid atau sudah kadaluwarsa.");
                return ApiResponse.<BalanceResponse>builder()
                        .status(108)
                        .message("Token tidak valid atau kadaluwarsa")
                        .data(null)
                        .build();
            }

            User currentUser = currentUserOpt.get();
            Optional<Integer> balanceOpt = userRepository.findBalanceByEmail(currentUser.getEmail());

            if (balanceOpt.isEmpty()) {
                log.warn("Saldo tidak ditemukan untuk pengguna dengan email: {}", currentUser.getEmail());
                return ApiResponse.<BalanceResponse>builder()
                        .status(404)
                        .message("Saldo tidak ditemukan untuk pengguna ini")
                        .data(null)
                        .build();
            }

            BalanceResponse response = new BalanceResponse(balanceOpt.get());

            log.info("Saldo untuk pengguna {} berhasil diambil: {}", currentUser.getEmail(), response.getBalance());

            return ApiResponse.<BalanceResponse>builder()
                    .status(0)
                    .message("Get Balance Berhasil")
                    .data(response)
                    .build();

        } catch (Exception e) {
            log.error("Terjadi kesalahan internal saat mengambil saldo: {}", e.getMessage(), e);
            return ApiResponse.<BalanceResponse>builder()
                    .status(500)
                    .message("Terjadi kesalahan internal pada server saat mengambil saldo")
                    .data(null)
                    .build();
        }
    }

    private Optional<User> checkCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            log.warn("Token tidak valid atau kadaluwarsa (autentikasi tidak ditemukan atau anonim).");
            return Optional.empty();
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof UserDetailsImpl userDetails) {
            log.debug("Mengecek pengguna dari token: {}", userDetails.getEmail());
            return userRepository.findByEmail(userDetails.getEmail());
        } else {
            log.warn("Principal pengguna tidak valid: {}", principal.getClass().getName());
            return Optional.empty();
        }
    }
}
