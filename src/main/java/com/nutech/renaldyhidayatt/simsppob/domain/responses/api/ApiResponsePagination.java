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
@Schema(description = "Struktur respons umum untuk data yang memiliki paginasi")
public class ApiResponsePagination<T> {

    @Schema(description = "Kode status HTTP yang dikembalikan oleh server", example = "200")
    private Integer status;

    @Schema(description = "Pesan yang menjelaskan hasil dari permintaan API", example = "Data berhasil diambil")
    private String message;

    @Schema(description = "Objek yang berisi informasi paginasi dan data utama")
    private DataWrapper<T> data;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "Struktur data untuk menampung informasi paginasi dan daftar data")
    public static class DataWrapper<T> {

        @Schema(description = "Nilai offset (posisi awal data yang diambil)", example = "0")
        private Integer offset;

        @Schema(description = "Nilai limit (jumlah data yang diambil per halaman)", example = "10")
        private Integer limit;

        @Schema(description = "Daftar data atau hasil pencarian")
        private T records;
    }
}