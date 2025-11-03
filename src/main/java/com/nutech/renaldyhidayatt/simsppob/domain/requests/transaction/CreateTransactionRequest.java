package com.nutech.renaldyhidayatt.simsppob.domain.requests.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(name = "CreateTransactionRequest", description = "Objek permintaan untuk membuat transaksi baru berdasarkan kode layanan yang dipilih pengguna.")
public class CreateTransactionRequest {
    @Schema(description = "Kode layanan yang akan digunakan untuk transaksi. "
            + "Contoh: PULSA, PLN, PDAM, atau layanan lainnya yang tersedia.", example = "PULSA")
    @NotBlank(message = "Kode layanan wajib diisi.")
    @JsonProperty("service_code")
    private String serviceCode;
}