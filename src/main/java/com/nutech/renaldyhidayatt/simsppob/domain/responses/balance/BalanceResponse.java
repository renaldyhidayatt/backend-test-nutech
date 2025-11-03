package com.nutech.renaldyhidayatt.simsppob.domain.responses.balance;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Respons yang menampilkan saldo pengguna saat ini.")
public class BalanceResponse {

    @Schema(description = "Jumlah saldo pengguna dalam satuan rupiah.", example = "150000")
    private Integer balance;
}