package com.nutech.renaldyhidayatt.simsppob.domain.requests.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(name = "LoginRequest", description = "Objek permintaan untuk proses autentikasi pengguna. Berisi kredensial berupa email dan kata sandi.")
public class LoginRequest {

    @Schema(description = "Alamat email pengguna yang valid. Digunakan sebagai identitas utama untuk proses login.", example = "renaldyhidayatt@gmail.com")
    @NotBlank(message = "Alamat email wajib diisi.")
    @Email(message = "Format alamat email tidak valid.")
    private String email;

    @Schema(description = "Kata sandi akun pengguna. Minimal terdiri dari 6 karakter.", example = "helloworld")
    @NotBlank(message = "Kata sandi wajib diisi.")
    @Size(min = 6, message = "Kata sandi harus memiliki minimal 6 karakter.")
    private String password;
}