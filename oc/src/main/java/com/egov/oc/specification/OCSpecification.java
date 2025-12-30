package com.egov.oc.specification;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.egov.oc.entity.OCEntity;
import com.egov.oc.model.OCSearchCriteria;

import io.micrometer.common.util.StringUtils;
import jakarta.persistence.criteria.Predicate;

public class OCSpecification {

	public static Specification<OCEntity> searchCriteria(OCSearchCriteria criteria) {
		return (root, query, cb) -> {
			List<Predicate> predicates = new ArrayList<>();

			if (StringUtils.isNotEmpty(criteria.getUuid())) {
			    predicates.add(cb.equal(root.get("uuid"),
			            UUID.fromString(criteria.getUuid())));
			}
			
			if (StringUtils.isNotEmpty(criteria.getApplicationNo())) {
				predicates.add(cb.equal(root.get("applicationNo"), criteria.getApplicationNo()));
			}
			if (StringUtils.isNotEmpty(criteria.getWfCurrentState())) {
				predicates.add(cb.equal(root.get("wfCurrentState"), criteria.getWfCurrentState()));
			}
			if (criteria.getFilestoreId() != null) {
				predicates.add(cb.equal(root.get("filestoreId"), criteria.getFilestoreId()));
			}

			return cb.and(predicates.toArray(new Predicate[0]));
		};
	}
}
