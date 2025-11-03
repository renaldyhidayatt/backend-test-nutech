package com.nutech.renaldyhidayatt.simsppob.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.topup.CreateTopupRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.transaction.CreateTransactionRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.transaction.FindAllTransactionRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponsePagination;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.balance.BalanceResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.transaction.TransactionListResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.transaction.TransactionResponse;
import com.nutech.renaldyhidayatt.simsppob.service.BalanceService;
import com.nutech.renaldyhidayatt.simsppob.service.TopupService;
import com.nutech.renaldyhidayatt.simsppob.service.TransactionService;
import com.nutech.renaldyhidayatt.simsppob.utils.HttpStatusHelper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("")
@Tag(name = "Module Transaction", description = "API untuk mengelola transaksi, top-up, dan saldo pengguna")
public class ModuleTransactionController {
        private final TopupService topupService;
        private final TransactionService transactionService;
        private final BalanceService balanceService;

        @Operation(summary = "Ambil Saldo Pengguna", description = "Mengambil informasi saldo pengguna yang sedang login.")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Saldo berhasil diambil", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "SaldoExample", value = """
                                        {
                                          "status": 0,
                                          "message": "Get Balance Berhasil",
                                          "data": {
                                            "balance": 1000000
                                          }
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Token tidak tidak valid atau kadaluwarsa", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Unauthorized", value = """
                                        {
                                          "status": 108,
                                          "message": "Token tidak tidak valid atau kadaluwarsa",
                                          "data": null
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Saldo tidak ditemukan untuk pengguna ini", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Penguna tidak ditemukan", value = """
                                        {
                                          "status": 404,
                                          "message": "Saldo tidak ditemukan untuk pengguna ini",
                                          "data": null
                                        }
                                        """)))
        })
        @GetMapping("/balance")
        public ResponseEntity<ApiResponse<BalanceResponse>> findBalance() {
                ApiResponse<BalanceResponse> response = balanceService.findBalance();
                HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

                return ResponseEntity
                                .status(httpStatusHelper)
                                .body(response);
        }

        @Operation(summary = "Lakukan Top-Up Saldo", description = "Menambahkan saldo ke akun pengguna yang sedang login.")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Top Up Balance berhasil", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Top Up Balance berhasil", value = """
                                        {
                                          "status": 0,
                                          "message": "Top Up Balance berhasil",
                                          "data": {
                                            "balance": 2000000
                                          }
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Paramter amount hanya boleh angka dan tidak boleh lebih kecil dari 0", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Bad Request", value = """
                                        {
                                          "status": 102,
                                          "message": "Paramter amount hanya boleh angka dan tidak boleh lebih kecil dari 0",
                                          "data": null
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Token tidak tidak valid atau kadaluwarsa", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Unauthorized", value = """
                                        {
                                          "status": 108,
                                          "message": "Token tidak tidak valid atau kadaluwarsa",
                                          "data": null
                                        }
                                        """)))
        })
        @PostMapping("/topup")
        public ResponseEntity<ApiResponse<BalanceResponse>> createTopup(
                        @Parameter(description = "Data top-up, termasuk jumlah yang akan ditambahkan", required = true) @Valid @RequestBody CreateTopupRequest createTopupRequest) {
                ApiResponse<BalanceResponse> response = topupService.createTopup(createTopupRequest);
                HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

                return ResponseEntity
                                .status(httpStatusHelper)
                                .body(response);
        }

        @Operation(summary = "Buat Transaksi Baru", description = "Membuat transaksi pembayaran untuk layanan PPOB.")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Transaksi berhasil dibuat", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "TransactionSuccessExample", value = """
                                        {
                                          "status": 0,
                                          "message": "Transaksi berhasil",
                                          "data": {
                                            "invoice_number": "INV17082023-001",
                                            "service_code": "PLN_PRABAYAR",
                                            "service_name": "PLN Prabayar",
                                            "transaction_type": "PAYMENT",
                                            "total_amount": 10000,
                                            "created_on": "2023-08-17T10:10:10.000Z"
                                          }
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Service atau Layanan tidak ditemukan", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "BadRequestExample", value = """
                                        {
                                          "status": 102,
                                          "message": "Service atau Layanan tidak ditemukan",
                                          "data": null
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Token tidak tidak valid atau kadaluwarsa", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Token tidak tidak valid atau kadaluwarsa", value = """
                                        {
                                          "status": 108,
                                          "message": "Token tidak tidak valid atau kadaluwarsa",
                                          "data": null
                                        }
                                        """)))
        })
        @PostMapping("/transaction")
        public ResponseEntity<ApiResponse<TransactionResponse>> createTransaction(
                        @Parameter(description = "Data transaksi, termasuk kode layanan yang akan dibayar", required = true) @Valid @RequestBody CreateTransactionRequest createTransactionRequest) {
                ApiResponse<TransactionResponse> response = transactionService
                                .createTransaction(createTransactionRequest);
                HttpStatus httpStatusHelper = HttpStatusHelper.resolve(response.getStatus());

                return ResponseEntity
                                .status(httpStatusHelper)
                                .body(response);
        }

        @Operation(summary = "Ambil Riwayat Transaksi", description = "Mengambil daftar riwayat transaksi pengguna dengan pagination. Parameter pagination dikirim melalui query parameter (?offset=0&limit=3).")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Daftar transaksi berhasil diambil", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Berhasil mengambil data History Transaction", value = """
                                        {
                                          "status": 0,
                                          "message": "Berhasil mengambil data History Transaction",
                                          "data": {
                                            "offset": 0,
                                            "limit": 3,
                                            "records": [
                                              {
                                                "invoice_number": "INV17082023-001",
                                                "transaction_type": "TOPUP",
                                                "description": "Top Up balance",
                                                "total_amount": 100000,
                                                "created_on": "2023-08-17T10:10:10.000Z"
                                              },
                                              {
                                                "invoice_number": "INV17082023-002",
                                                "transaction_type": "PAYMENT",
                                                "description": "PLN Pascabayar",
                                                "total_amount": 10000,
                                                "created_on": "2023-08-17T11:10:10.000Z"
                                              },
                                              {
                                                "invoice_number": "INV17082023-003",
                                                "transaction_type": "PAYMENT",
                                                "description": "Pulsa Indosat",
                                                "total_amount": 40000,
                                                "created_on": "2023-08-17T12:10:10.000Z"
                                              }
                                            ]
                                          }
                                        }
                                        """))),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Token tidak valid atau kadaluwarsa", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Unauthorized", value = """
                                        {
                                          "status": 108,
                                          "message": "Token tidak valid atau kadaluwarsa",
                                          "data": null
                                        }
                                        """)))
        })
        @GetMapping("/transaction/history")
        public ResponseEntity<ApiResponsePagination<List<TransactionListResponse>>> findTransactionHistory(
                        @Parameter(description = "Offset data (mulai dari 0)", example = "0") @RequestParam(defaultValue = "0") int offset,

                        @Parameter(description = "Limit jumlah data per halaman", example = "10") @RequestParam(defaultValue = "10") int limit) {
                FindAllTransactionRequest request = new FindAllTransactionRequest(offset, limit);
                ApiResponsePagination<List<TransactionListResponse>> response = transactionService
                                .findTransactionHistory(request);

                HttpStatus httpStatus = HttpStatusHelper.resolve(response.getStatus());
                return ResponseEntity.status(httpStatus).body(response);
        }
}
