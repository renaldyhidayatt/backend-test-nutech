package com.nutech.renaldyhidayatt.simsppob.repository.banner;

import java.util.List;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.banner.CreateBannerRequest;
import com.nutech.renaldyhidayatt.simsppob.models.banner.Banner;

public interface BannerRepositoryCustom {
    void createBatch(List<CreateBannerRequest> banners);

    List<Banner> findAllBanners();
}
