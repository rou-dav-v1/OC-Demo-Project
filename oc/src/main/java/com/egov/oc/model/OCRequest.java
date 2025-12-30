package com.egov.oc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode
public class OCRequest {

	private String uuid;
	private String applicationNo;
	private String wfCurrentState;
	private String filestoreId;
	private String dataJson;
	private String wfJson;

}
