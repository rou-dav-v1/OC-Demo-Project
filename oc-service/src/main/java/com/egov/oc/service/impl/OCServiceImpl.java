package com.egov.oc.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.egov.oc.entity.OCEntity;
import com.egov.oc.mapper.OCMapper;
import com.egov.oc.model.OCRequest;
import com.egov.oc.model.OCResponse;
import com.egov.oc.model.OCSearchCriteria;
import com.egov.oc.repository.OCRepository;
import com.egov.oc.service.OCService;
import com.egov.oc.specification.OCSpecification;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OCServiceImpl implements OCService {

	@Autowired
	private OCMapper ocMapper;

	@Autowired
	private OCRepository ocRepository;

	@Override
	public OCResponse saveOCDetails(OCRequest request) {

		OCEntity ocEntity = ocMapper.modeltoEntity(request);

		OCEntity savedOCEntity = ocRepository.save(ocEntity);

		OCRequest savedOCModel = ocMapper.entitytoModel(savedOCEntity);

		return OCResponse.builder().ocRequest(Collections.singletonList(savedOCModel)).build();
	}

	@Override
	public OCResponse searchOCDetails(OCSearchCriteria criteria) {
		List<OCEntity> ocEntityList = ocRepository.findAll(OCSpecification.searchCriteria(criteria));

		List<OCRequest> ocResponseList = new ArrayList<>();

		if (!CollectionUtils.isEmpty(ocEntityList)) {
			for (OCEntity ocEntity : ocEntityList) {
				OCRequest ocResonse = ocMapper.entitytoModel(ocEntity);
				ocResponseList.add(ocResonse);
			}
		}
		return OCResponse.builder().ocRequest(ocResponseList).build();
	}
}
