package com.nutech.renaldyhidayatt.simsppob.domain.responses.transaction;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nutech.renaldyhidayatt.simsppob.models.transaction.Transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respons daftar riwayat transaksi yang dimiliki pengguna.")
public class TransactionListResponse {

    @JsonProperty("invoice_number")
    @Schema(description = "Nomor invoice unik untuk transaksi.", example = "INV-20251102-123456")
    private String invoiceNumber;

    @JsonProperty("service_code")
    @Schema(description = "Kode layanan yang digunakan pada transaksi.", example = "PLN001")
    private String serviceCode;

    @JsonProperty("description")
    @Schema(description = "Deskripsi singkat mengenai transaksi.", example = "Pembelian token listrik PLN 50.000")
    private String description;

    @JsonProperty("service_name")
    @Schema(description = "Nama layanan yang digunakan.", example = "Token Listrik PLN")
    private String serviceName;

    @JsonProperty("transaction_type")
    @Schema(description = "Tipe transaksi, misalnya TOPUP, PAYMENT, atau TRANSFER.", example = "PAYMENT")
    private String transactionType;

    @JsonProperty("total_amount")
    @Schema(description = "Total jumlah nominal transaksi dalam rupiah.", example = "50000")
    private Integer totalAmount;

    @JsonProperty("created_on")
    @Schema(description = "Tanggal dan waktu transaksi dibuat.", example = "2025-11-02T15:30:00")
    private Date createdOn;

    public static TransactionListResponse from(Transaction transaction) {
        return TransactionListResponse.builder()
                .invoiceNumber(transaction.getInvoiceNumber())
                .serviceCode(transaction.getServiceCode())
                .description(transaction.getDescription())
                .serviceName(transaction.getServiceName())
                .transactionType(transaction.getTransactionType())
                .totalAmount(transaction.getTotalAmount())
                .createdOn(transaction.getCreatedOn())
                .build();
    }
}