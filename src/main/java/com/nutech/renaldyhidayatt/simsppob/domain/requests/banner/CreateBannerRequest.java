package com.nutech.renaldyhidayatt.simsppob.domain.requests.banner;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateBannerRequest {
    private String bannerName;
    private String bannerImage;
    private String description;
}
