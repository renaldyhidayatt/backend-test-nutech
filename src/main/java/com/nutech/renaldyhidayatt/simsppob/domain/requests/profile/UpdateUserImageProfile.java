package com.nutech.renaldyhidayatt.simsppob.domain.requests.profile;

import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(name = "UpdateUserImageProfileRequest", description = "Objek permintaan untuk memperbarui foto profil pengguna. File yang dikirim harus berupa gambar (JPG, PNG, atau JPEG).")
public class UpdateUserImageProfile {

    @Schema(description = "File gambar yang akan diunggah sebagai foto profil pengguna. "
            + "Format yang diperbolehkan: JPG dan JPEG. Ukuran maksimal ditentukan oleh konfigurasi server.", example = "profile_picture.png", type = "string", format = "binary")
    private MultipartFile image;
}