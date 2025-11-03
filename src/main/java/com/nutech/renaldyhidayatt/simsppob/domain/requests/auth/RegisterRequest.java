package com.nutech.renaldyhidayatt.simsppob.domain.requests.auth;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(name = "RegisterRequest", description = "Request untuk registrasi pengguna baru yang berisi data identitas dasar dan kredensial akun.")
public class RegisterRequest {
    @Schema(description = "Nama depan pengguna. Minimal 2 karakter.", example = "Renaldy")
    @NotBlank(message = "Nama depan wajib diisi.")
    @Size(min = 2, message = "Nama depan harus memiliki minimal 2 karakter.")
    @JsonProperty("first_name")
    private String firstName;

    @Schema(description = "Nama belakang pengguna. Minimal 2 karakter.", example = "Hidayat")
    @NotBlank(message = "Nama belakang wajib diisi.")
    @Size(min = 2, message = "Nama belakang harus memiliki minimal 2 karakter.")
    @JsonProperty("last_name")
    private String lastName;

    @Schema(description = "Alamat email pengguna yang valid. Digunakan untuk login dan verifikasi akun.", example = "renaldyhidayatt@gmail.com")
    @NotBlank(message = "Email wajib diisi.")
    @Email(message = "Format email tidak valid.")
    private String email;

    @Schema(description = "Kata sandi akun. Minimal 6 karakter.", example = "helloworld")
    @NotBlank(message = "Kata sandi wajib diisi.")
    @Size(min = 6, message = "Kata sandi harus memiliki minimal 6 karakter.")
    private String password;
}
