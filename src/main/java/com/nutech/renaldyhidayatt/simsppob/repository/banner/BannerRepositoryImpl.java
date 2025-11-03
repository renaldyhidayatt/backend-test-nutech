package com.nutech.renaldyhidayatt.simsppob.repository.banner;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.banner.CreateBannerRequest;
import com.nutech.renaldyhidayatt.simsppob.models.banner.Banner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class BannerRepositoryImpl implements BannerRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void createBatch(List<CreateBannerRequest> banners) {
        if (banners == null || banners.isEmpty()) {
            return;
        }

        String sql = """
                    INSERT INTO banners (banner_name, banner_image, description, created_at, updated_at)
                    VALUES (:bannerName, :bannerImage, :description, NOW(), NOW())
                """;

        for (CreateBannerRequest req : banners) {
            em.createNativeQuery(sql)
                    .setParameter("bannerName", req.getBannerName())
                    .setParameter("bannerImage", req.getBannerImage())
                    .setParameter("description", req.getDescription())
                    .executeUpdate();
        }
    }

    @Override
    public List<Banner> findAllBanners() {
        String sql = "SELECT * FROM banners ORDER BY created_at DESC";
        return em.createNativeQuery(sql, Banner.class)
                .getResultList();
    }
}