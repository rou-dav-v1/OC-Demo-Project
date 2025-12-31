package com.egov.oc.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.egov.oc.entity.OCEntity;

@Repository
public interface OCRepository extends JpaRepository<OCEntity, UUID>, JpaSpecificationExecutor<OCEntity> {

}
