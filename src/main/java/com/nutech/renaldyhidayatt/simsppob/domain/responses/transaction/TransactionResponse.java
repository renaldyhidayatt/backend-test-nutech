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
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Respons detail dari transaksi tunggal.")
public class TransactionResponse {

    @JsonProperty("invoice_number")
    @Schema(description = "Nomor invoice unik untuk transaksi.", example = "INV-20251102-987654")
    private String invoiceNumber;

    @JsonProperty("service_code")
    @Schema(description = "Kode layanan yang digunakan pada transaksi.", example = "PDAM002")
    private String serviceCode;

    @JsonProperty("service_name")
    @Schema(description = "Nama layanan yang digunakan.", example = "Pembayaran Air PDAM")
    private String serviceName;

    @JsonProperty("transaction_type")
    @Schema(description = "Jenis transaksi (TOPUP, PAYMENT, TRANSFER, dll).", example = "PAYMENT")
    private String transactionType;

    @JsonProperty("total_amount")
    @Schema(description = "Jumlah total transaksi dalam rupiah.", example = "75000")
    private Integer totalAmount;

    @JsonProperty("created_on")
    @Schema(description = "Tanggal dan waktu transaksi dibuat.", example = "2025-11-02T10:45:00")
    private Date createdOn;

    public static TransactionResponse from(Transaction transaction) {
        return TransactionResponse.builder()
                .invoiceNumber(transaction.getInvoiceNumber())
                .serviceCode(transaction.getServiceCode())
                .serviceName(transaction.getServiceName())
                .transactionType(transaction.getTransactionType())
                .totalAmount(transaction.getTotalAmount())
                .createdOn(transaction.getCreatedOn())
                .build();
    }
}