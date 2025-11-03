package com.nutech.renaldyhidayatt.simsppob.domain.requests.profile;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(name = "UpdateUserProfileRequest", description = "Request ini untuk memperbarui profil pengguna yang berisi informasi nama depan dan nama belakang.")
public class UpdateUserProfile {
    @Schema(description = "Nama depan pengguna yang akan diperbarui. Wajib diisi dan minimal terdiri dari 1 karakter.", example = "Renaldy")
    @NotBlank(message = "Nama depan wajib diisi.")
    @JsonProperty("first_name")
    private String firstName;

    @Schema(description = "Nama belakang pengguna yang akan diperbarui. Bersifat opsional.", example = "Hidayat")
    @JsonProperty("last_name")
    private String lastName;
}