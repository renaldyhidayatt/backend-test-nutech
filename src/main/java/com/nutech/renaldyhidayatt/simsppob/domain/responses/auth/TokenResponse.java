package com.nutech.renaldyhidayatt.simsppob.domain.responses.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respons yang berisi token autentikasi pengguna.")
public class TokenResponse {

    @Schema(description = "Token JWT yang digunakan untuk autentikasi permintaan API.", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String token;
}