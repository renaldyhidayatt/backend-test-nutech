package com.nutech.renaldyhidayatt.simsppob.utils;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.banner.CreateBannerRequest;
import com.nutech.renaldyhidayatt.simsppob.domain.requests.service_ppob.CreateServicePPOBRequest;
import com.nutech.renaldyhidayatt.simsppob.models.banner.Banner;
import com.nutech.renaldyhidayatt.simsppob.models.service_ppob.ServicePPOB;
import com.nutech.renaldyhidayatt.simsppob.repository.banner.BannerRepository;
import com.nutech.renaldyhidayatt.simsppob.repository.service_ppob.ServicePPOBRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    @Value("${app.seed.enabled:false}")
    private boolean seedEnabled;
    private final BannerRepository bannerRepository;
    private final ServicePPOBRepository servicePPOBRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Checking database for initial data...");

        seedBanners();
        seedServicesPPOB();

        log.info("Database seeding completed.");
    }

    private void seedBanners() {
        if (bannerRepository.count() == 0) {
            log.info("Banners table is empty. Seeding initial banners...");

            List<CreateBannerRequest> bannerRequests = List.of(
                    new CreateBannerRequest("Banner 1", "https://nutech-integrasi.app/dummy.jpg",
                            "Lerem Ipsum Dolor sit amet"),
                    new CreateBannerRequest("Banner 2", "https://nutech-integrasi.app/dummy.jpg",
                            "Lerem Ipsum Dolor sit amet"),
                    new CreateBannerRequest("Banner 3", "https://nutech-integrasi.app/dummy.jpg",
                            "Lerem Ipsum Dolor sit amet"),
                    new CreateBannerRequest("Banner 4", "https://nutech-integrasi.app/dummy.jpg",
                            "Lerem Ipsum Dolor sit amet"),
                    new CreateBannerRequest("Banner 5", "https://nutech-integrasi.app/dummy.jpg",
                            "Lerem Ipsum Dolor sit amet"),
                    new CreateBannerRequest("Banner 6", "https://nutech-integrasi.app/dummy.jpg",
                            "Lerem Ipsum Dolor sit amet"));

            List<Banner> bannersToSave = bannerRequests.stream()
                    .map(this::mapToBanner)
                    .toList();

            bannerRepository.saveAll(bannersToSave);
            log.info("Successfully seeded {} banners.", bannersToSave.size());
        } else {
            log.info("Banners table already contains data. Skipping banner seeding.");
        }
    }

    private void seedServicesPPOB() {
        if (servicePPOBRepository.count() == 0) {
            log.info("Services PPOB table is empty. Seeding initial services...");

            List<CreateServicePPOBRequest> serviceRequests = List.of(
                    new CreateServicePPOBRequest("PAJAK", "Pajak PBB", "https://nutech-integrasi.app/dummy.jpg", 40000),
                    new CreateServicePPOBRequest("PLN", "Listrik", "https://nutech-integrasi.app/dummy.jpg", 10000),
                    new CreateServicePPOBRequest("PDAM", "PDAM Berlangganan", "https://nutech-integrasi.app/dummy.jpg",
                            40000),
                    new CreateServicePPOBRequest("PULSA", "Pulsa", "https://nutech-integrasi.app/dummy.jpg", 40000),
                    new CreateServicePPOBRequest("PGN", "PGN Berlangganan", "https://nutech-integrasi.app/dummy.jpg",
                            50000),
                    new CreateServicePPOBRequest("MUSIK", "Musik Berlangganan",
                            "https://nutech-integrasi.app/dummy.jpg", 50000),
                    new CreateServicePPOBRequest("TV", "TV Berlangganan", "https://nutech-integrasi.app/dummy.jpg",
                            50000),
                    new CreateServicePPOBRequest("PAKET_DATA", "Paket data", "https://nutech-integrasi.app/dummy.jpg",
                            50000),
                    new CreateServicePPOBRequest("VOUCHER_GAME", "Voucher Game",
                            "https://nutech-integrasi.app/dummy.jpg",
                            100000),
                    new CreateServicePPOBRequest("VOUCHER_MAKANAN", "Voucher Makanan",
                            "https://nutech-integrasi.app/dummy.jpg",
                            100000),
                    new CreateServicePPOBRequest("QURBAN", "Qurban", "https://nutech-integrasi.app/dummy.jpg", 200000),
                    new CreateServicePPOBRequest("ZAKAT", "Zakat", "https://nutech-integrasi.app/dummy.jpg", 300000));

            List<ServicePPOB> servicesToSave = serviceRequests.stream()
                    .map(this::mapToServicePPOB)
                    .toList();

            servicePPOBRepository.saveAll(servicesToSave);
            log.info("Successfully seeded {} PPOB services.", servicesToSave.size());
        } else {
            log.info("Services PPOB table already contains data. Skipping service seeding.");
        }
    }

    private Banner mapToBanner(CreateBannerRequest request) {
        Banner banner = new Banner();
        banner.setBannerName(request.getBannerName());
        banner.setBannerImage(request.getBannerImage());
        banner.setDescription(request.getDescription());
        return banner;
    }

    private ServicePPOB mapToServicePPOB(CreateServicePPOBRequest request) {
        ServicePPOB service = new ServicePPOB();
        service.setServiceCode(request.getServiceCode());
        service.setServiceName(request.getServiceName());
        service.setServiceIcon(request.getServiceIcon());
        service.setServiceTarif(request.getServiceTarif());
        return service;
    }
}