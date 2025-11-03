package com.nutech.renaldyhidayatt.simsppob.service;

import java.util.List;

import com.nutech.renaldyhidayatt.simsppob.domain.responses.api.ApiResponse;
import com.nutech.renaldyhidayatt.simsppob.domain.responses.banner.BannerResponse;

public interface BannerService {
    ApiResponse<List<BannerResponse>> findAllBanners();
}
