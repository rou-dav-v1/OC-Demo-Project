package com.egov.oc.specification;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.persistence.criteria.Predicate;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import com.egov.oc.entity.OCEntity;
import com.egov.oc.model.OCSearchCriteria;

public class OCSpecification {

	public static Specification<OCEntity> searchCriteria(OCSearchCriteria criteria) {
		return (root, query, cb) -> {
			List<Predicate> predicates = new ArrayList<>();

			if (!StringUtils.isEmpty(criteria.getUuid())) {
			    predicates.add(cb.equal(root.get("uuid"),
			            UUID.fromString(criteria.getUuid())));
			}
			
			if (!StringUtils.isEmpty(criteria.getApplicationNo())) {
				predicates.add(cb.equal(root.get("applicationNo"), criteria.getApplicationNo()));
			}
			if (!StringUtils.isEmpty(criteria.getWfCurrentState())) {
				predicates.add(cb.equal(root.get("wfCurrentState"), criteria.getWfCurrentState()));
			}
			if (!StringUtils.isEmpty(criteria.getFilestoreId())) {
				predicates.add(cb.equal(root.get("filestoreId"), criteria.getFilestoreId()));
			}

			return cb.and(predicates.toArray(new Predicate[0]));
		};
	}
}
