package com.egov.oc.service;

import com.egov.oc.model.OCRequest;
import com.egov.oc.model.OCResponse;
import com.egov.oc.model.OCSearchCriteria;

public interface OCService {

	OCResponse saveOCDetails(OCRequest request);
	
	OCResponse searchOCDetails(OCSearchCriteria criteria);
}
