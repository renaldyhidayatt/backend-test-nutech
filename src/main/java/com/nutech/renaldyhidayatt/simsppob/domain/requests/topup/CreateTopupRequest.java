package com.nutech.renaldyhidayatt.simsppob.domain.requests.topup;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(name = "CreateTopupRequest", description = "Requestuntuk melakukan penambahan saldo (top up) ke akun pengguna.")
public class CreateTopupRequest {
    @Schema(description = "Jumlah nominal yang akan ditambahkan ke saldo pengguna. Nilai minimal adalah 0.", example = "50000")
    @NotNull(message = "Jumlah top up wajib diisi.")
    @Min(value = 0, message = "Jumlah minimal top up adalah 0.")
    @JsonProperty("top_up_amount")
    private Integer topupAmount;
}