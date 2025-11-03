package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.transaction.CreateTransactionRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.transaction.FindAllTransactionRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponsePagination;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponsePagination.DataWrapper;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.transaction.TransactionListResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.transaction.TransactionResponse;
import com.nutech.renaldyhidayatt.simsppob.models.service_ppob.ServicePPOB;
import com.nutech.renaldyhidayatt.simsppob.models.transaction.Transaction;
import com.nutech.renaldyhidayatt.simsppob.models.user.User;
import com.nutech.renaldyhidayatt.simsppob.repository.service_ppob.ServicePPOBRepository;
import com.nutech.renaldyhidayatt.simsppob.repository.transaction.TransactionRepository;
import com.nutech.renaldyhidayatt.simsppob.repository.user.UserRepository;
import com.nutech.renaldyhidayatt.simsppob.security.UserDetailsImpl;
import com.nutech.renaldyhidayatt.simsppob.service.TransactionService;
import com.nutech.renaldyhidayatt.simsppob.utils.TransactionDescriptionHelper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionImplService implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final ServicePPOBRepository servicePPOBRepository;
    private final UserRepository userRepository;

    @Override
    public ApiResponse<TransactionResponse> createTransaction(CreateTransactionRequest createTransactionRequest) {
        try {
            Optional<User> currentUserOpt = checkCurrentUser();
            if (currentUserOpt.isEmpty()) {
                return ApiResponse.<TransactionResponse>builder()
                        .status(103)
                        .message("Token tidak tidak valid atau kadaluwarsa")
                        .build();
            }
            User currentUser = currentUserOpt.get();

            ServicePPOB service = servicePPOBRepository.findByServiceCode(createTransactionRequest.getServiceCode())
                    .orElse(null);

            if (service == null) {
                log.warn("Service dengan code {} tidak ditemukan", createTransactionRequest.getServiceCode());
                return ApiResponse.<TransactionResponse>builder()
                        .status(102)
                        .message("Service atau Layanan tidak ditemukan")
                        .build();
            }

            int userBalance = currentUser.getBalance();
            if (userBalance < service.getServiceTarif()) {
                log.warn("Saldo tidak cukup untuk user: {}", currentUser.getEmail());
                return ApiResponse.<TransactionResponse>builder()
                        .status(400)
                        .message("Paramter amount hanya boleh angka dan tidak boleh lebih kecil dari 0")
                        .build();
            }

            int newBalance = userBalance - service.getServiceTarif();
            userRepository.updateUserBalance(currentUser.getEmail(), newBalance);

            String description = TransactionDescriptionHelper.generateDescription(service.getServiceCode(),
                    service.getServiceName(), service.getServiceTarif());

            Transaction transaction = new Transaction();
            transaction.setInvoiceNumber("INV-" + System.currentTimeMillis());
            transaction.setServiceName(service.getServiceName());
            transaction.setServiceCode(service.getServiceCode());
            transaction.setTransactionType("PAYMENT");
            transaction.setTotalAmount(service.getServiceTarif());
            transaction.setDescription(description);
            transaction.setUser(currentUser.getUserId());
            transaction.setService(service.getServiceId());
            transaction.setCreatedOn(new Date());

            transactionRepository.createTransaction(transaction);

            TransactionResponse response = TransactionResponse.from(transaction);

            log.info("Transaksi dengan invoice {} berhasil untuk user {}", transaction.getInvoiceNumber(),
                    currentUser.getEmail());

            return ApiResponse.<TransactionResponse>builder()
                    .status(0)
                    .message("Transaksi berhasil dibuat")
                    .data(response)
                    .build();

        } catch (Exception e) {
            log.error("Gagal membuat transaksi: {}", e.getMessage(), e);
            return ApiResponse.<TransactionResponse>builder()
                    .status(500)
                    .message("Terjadi kesalahan internal pada server.")
                    .build();
        }
    }

    @Override
    public ApiResponsePagination<List<TransactionListResponse>> findTransactionHistory(
            FindAllTransactionRequest request) {
        try {
            Optional<User> currentUserOpt = checkCurrentUser();
            if (currentUserOpt.isEmpty()) {
                return ApiResponsePagination.<List<TransactionListResponse>>builder()
                        .status(103)
                        .message("Token tidak tidak valid atau kadaluwarsa")
                        .build();
            }
            User currentUser = currentUserOpt.get();

            int offset = request.getOffset() != null ? request.getOffset() : 0;
            int limit = request.getLimit() != null ? request.getLimit() : 10;

            Pageable pageable = PageRequest.of(offset / limit, limit);

            Page<Transaction> transactions = transactionRepository.findTransactionHistory(currentUser.getEmail(),
                    pageable);

            if (transactions.isEmpty()) {
                log.info("Tidak ada transaksi ditemukan untuk user: {}", currentUser.getEmail());
                return ApiResponsePagination.<List<TransactionListResponse>>builder()
                        .status(0)
                        .message("Tidak ada transaksi ditemukan")
                        .data(null)
                        .build();
            }

            List<TransactionListResponse> responseList = transactions.getContent().stream()
                    .map(TransactionListResponse::from).toList();

            return ApiResponsePagination.<List<TransactionListResponse>>builder()
                    .status(0)
                    .message("Berhasil mengambil data History Transaction")
                    .data(new DataWrapper<>(offset, limit, responseList))
                    .build();

        } catch (Exception e) {
            log.error("Gagal mengambil riwayat transaksi: {}", e.getMessage(), e);
            return ApiResponsePagination.<List<TransactionListResponse>>builder()
                    .status(500)
                    .message("Terjadi kesalahan internal pada server.")
                    .data(null)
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
