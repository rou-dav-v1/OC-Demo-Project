package com.egov.oc.model;

import lombok.Data;

@Data
public class OCSearchCriteria {

	private String uuid;
    private String applicationNo;
    private String wfCurrentState;
    private String filestoreId;
}
