package com.nutech.renaldyhidayatt.simsppob.domain.requests.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(name = "FindAllTransactionRequest", description = "Request untuk mengambil daftar transaksi berdasarkan paginasi dan/atau filter pengguna.")
public class FindAllTransactionRequest {

    @Schema(description = "Posisi awal data untuk paginasi (offset). Nilai default biasanya 0.", example = "0")
    private Integer offset;

    @Schema(description = "Jumlah maksimum data transaksi yang ingin diambil dalam satu permintaan (limit).", example = "10")
    private Integer limit;
}