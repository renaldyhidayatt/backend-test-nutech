package com.nutech.renaldyhidayatt.simsppob.repository.service_ppob;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nutech.renaldyhidayatt.simsppob.domain.requests.service_ppob.CreateServicePPOBRequest;
import com.nutech.renaldyhidayatt.simsppob.models.service_ppob.ServicePPOB;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class ServicePPOBRepositoryImpl implements ServicePPOBRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void createBatch(List<CreateServicePPOBRequest> services) {
        if (services == null || services.isEmpty()) {
            return;
        }

        String sql = """
                    INSERT INTO service_ppob (service_code, service_name, service_icon, service_tarif, created_at, updated_at)
                    VALUES (:serviceCode, :serviceName, :serviceIcon, :serviceTarif, NOW(), NOW())
                """;

        for (CreateServicePPOBRequest req : services) {
            em.createNativeQuery(sql)
                    .setParameter("serviceCode", req.getServiceCode())
                    .setParameter("serviceName", req.getServiceName())
                    .setParameter("serviceIcon", req.getServiceIcon())
                    .setParameter("serviceTarif", req.getServiceTarif())
                    .executeUpdate();
        }
    }

    @Override
    public Optional<ServicePPOB> findByServiceCode(String serviceCode) {
        String sql = """
                    SELECT *
                    FROM service_ppob
                    WHERE service_code = :serviceCode
                """;

        try {
            var query = em.createNativeQuery(sql, ServicePPOB.class);
            query.setParameter("serviceCode", serviceCode);

            ServicePPOB result = (ServicePPOB) query.getSingleResult();
            return Optional.ofNullable(result);

        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<ServicePPOB> findAllServicePPOB() {
        String sql = "SELECT * FROM service_ppob ORDER BY created_at DESC";
        return em.createNativeQuery(sql, ServicePPOB.class)
                .getResultList();
    }
}
