package com.nutech.renaldyhidayatt.simsppob.repository.banner;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutech.renaldyhidayatt.simsppob.models.banner.Banner;

@Repository
public interface BannerRepository extends JpaRepository<Banner, Long>, BannerRepositoryCustom {

}
