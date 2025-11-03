package com.nutech.renaldyhidayatt.simsppob.repository.service_ppob;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutech.renaldyhidayatt.simsppob.models.service_ppob.ServicePPOB;

@Repository
public interface ServicePPOBRepository extends JpaRepository<ServicePPOB, Long>, ServicePPOBRepositoryCustom {

}
