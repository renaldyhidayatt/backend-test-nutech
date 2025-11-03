package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.util.Date;
import java.util.Optional;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.topup.CreateTopupRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.balance.BalanceResponse;
import com.nutech.renaldyhidayatt.simsppob.models.transaction.Transaction;
import com.nutech.renaldyhidayatt.simsppob.models.user.User;
import com.nutech.renaldyhidayatt.simsppob.repository.transaction.TransactionRepository;
import com.nutech.renaldyhidayatt.simsppob.repository.user.UserRepository;
import com.nutech.renaldyhidayatt.simsppob.security.UserDetailsImpl;
import com.nutech.renaldyhidayatt.simsppob.service.TopupService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class TopupImplService implements TopupService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    @Override
    public ApiResponse<BalanceResponse> createTopup(CreateTopupRequest createTopupRequest) {
        try {
            Optional<User> currentUserOpt = checkCurrentUser();
            if (currentUserOpt.isEmpty()) {
                return ApiResponse.<BalanceResponse>builder()
                        .status(108)
                        .message("Token tidak tidak valid atau kadaluwarsa")
                        .build();
            }
            User currentUser = currentUserOpt.get();

            if (createTopupRequest.getTopupAmount() == null || createTopupRequest.getTopupAmount() <= 0) {
                return ApiResponse.<BalanceResponse>builder()
                        .status(102)
                        .message("Paramter amount hanya boleh angka dan tidak boleh lebih kecil dari 0")
                        .build();
            }

            int currentBalance = currentUser.getBalance() != null ? currentUser.getBalance() : 0;
            int newBalance = currentBalance + createTopupRequest.getTopupAmount();

            userRepository.updateUserBalance(currentUser.getEmail(), newBalance);

            String invoiceGenerate = "INV-" + System.currentTimeMillis() + "-TOPUP";

            Transaction transaction = new Transaction();
            transaction.setInvoiceNumber(invoiceGenerate);
            transaction.setTotalAmount(createTopupRequest.getTopupAmount());
            transaction.setServiceName("TOPUP_BALANCE");
            transaction.setDescription("Top Up balance");
            transaction.setTransactionType("TOPUP");
            transaction.setUser(currentUser.getUserId());
            transaction.setCreatedOn(new Date());

            transactionRepository.createTransaction(transaction);

            BalanceResponse response = new BalanceResponse(newBalance);

            log.info("Topup sebesar {} berhasil untuk user {}. Invoice: {}", createTopupRequest.getTopupAmount(),
                    currentUser.getEmail(), invoiceGenerate);

            return ApiResponse.<BalanceResponse>builder()
                    .status(0)
                    .message("Top Up Balance berhasil")
                    .data(response)
                    .build();

        } catch (Exception e) {
            log.error("Gagal melakukan top up: {}", e.getMessage(), e);
            return ApiResponse.<BalanceResponse>builder()
                    .status(500)
                    .message("Terjadi kesalahan internal pada server saat memproses top up.")
                    .build();
        }
    }

    private Optional<User> checkCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            log.warn("Token tidak tidak valid atau kadaluwarsa.");
            return Optional.empty();
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof UserDetailsImpl userDetails) {
            return userRepository.findByEmail(userDetails.getEmail());
        } else {
            log.warn("Principal user tidak valid: {}", principal.getClass().getName());
            return Optional.empty();
        }
    }
}
