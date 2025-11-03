package com.nutech.renaldyhidayatt.simsppob.domain.responses.api;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Struktur respons umum untuk setiap permintaan API")
public class ApiResponse<T> {

    @Schema(description = "Kode status HTTP yang dikembalikan oleh server", example = "200")
    private Integer status;

    @Schema(description = "Pesan yang menjelaskan hasil dari permintaan API", example = "Permintaan berhasil diproses")
    private String message;

    @Schema(description = "Data hasil dari proses permintaan (jika ada)")
    private T data;
}