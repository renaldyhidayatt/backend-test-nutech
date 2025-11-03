package com.nutech.renaldyhidayatt.simsppob.domain.responses.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nutech.renaldyhidayatt.simsppob.models.user.User;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respons data profil pengguna yang sedang login.")
public class UserResponse {

    @Schema(description = "Alamat email pengguna yang terdaftar.", example = "renaldy@example.com")
    private String email;

    @JsonProperty("first_name")
    @Schema(description = "Nama depan pengguna.", example = "Renaldy")
    private String firstName;

    @JsonProperty("last_name")
    @Schema(description = "Nama belakang pengguna.", example = "Hidayat")
    private String lastName;

    @JsonProperty("profile_image")
    @Schema(description = "URL foto profil pengguna.", example = "https://api.example.com/uploads/profile-renaldy.jpeg")
    private String profileImage;

    public static UserResponse from(User user) {
        return UserResponse.builder()
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .profileImage(user.getProfileImage())
                .build();
    }

    public static UserResponse fromRegister(User user) {
        return UserResponse.builder()
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .build();
    }
}