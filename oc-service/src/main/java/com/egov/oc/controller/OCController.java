package com.egov.oc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.egov.oc.model.OCRequest;
import com.egov.oc.model.OCResponse;
import com.egov.oc.model.OCSearchCriteria;
import com.egov.oc.service.OCService;

@RestController
@RequestMapping("/v1/oc")
public class OCController {

	@Autowired
	private OCService ocService;

	@PostMapping(value = "/_save")
	ResponseEntity<?> saveOCDetails(@RequestBody OCRequest ocRequests) {

		OCResponse saveOCDetails = ocService.saveOCDetails(ocRequests);
		
		return new ResponseEntity<>(saveOCDetails, HttpStatus.ACCEPTED);
	}
	
	@PostMapping(value = "/_search")
	ResponseEntity<?> searchOCDetails(@RequestBody OCSearchCriteria criteria){
		
		OCResponse searchOCDetails = ocService.searchOCDetails(criteria);
        
		return new ResponseEntity<>(searchOCDetails, HttpStatus.ACCEPTED);
	}
}
