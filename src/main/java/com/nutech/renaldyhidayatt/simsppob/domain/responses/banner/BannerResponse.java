package com.nutech.renaldyhidayatt.simsppob.domain.responses.banner;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nutech.renaldyhidayatt.simsppob.models.banner.Banner;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respons yang berisi informasi banner promosi yang ditampilkan di aplikasi.")
public class BannerResponse {

    @JsonProperty("banner_name")
    @Schema(description = "Nama banner promosi.", example = "Promo Akhir Tahun")
    private String bannerName;

    @JsonProperty("banner_image")
    @Schema(description = "URL gambar banner promosi.", example = "https://cdn.example.com/banner/promo-akhir-tahun.jpeg")
    private String bannerImage;

    @JsonProperty("description")
    @Schema(description = "Deskripsi singkat mengenai banner promosi.", example = "Dapatkan cashback hingga 50% untuk transaksi pulsa.")
    private String description;

    public static BannerResponse from(Banner banner) {
        return BannerResponse.builder()
                .bannerName(banner.getBannerName())
                .bannerImage(banner.getBannerImage())
                .description(banner.getDescription())
                .build();
    }
}
