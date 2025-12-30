package com.egov.oc.entity;

import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_oc_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OCEntity {

	@Id
	@UuidGenerator
	@Column(name = "uuid", nullable = false, updatable = false, columnDefinition = "uuid")
	private UUID uuid;

	@Column(name = "application_no")
	private String applicationNo;

	@Column(name = "wf_current_state")
	private String wfCurrentState;

	@Column(name = "filestore_id")
	private String filestoreId;

	@Column(name = "data_json")
	@JdbcTypeCode(SqlTypes.JSON)
	private String dataJson;

	@Column(name = "wf_json")
	@JdbcTypeCode(SqlTypes.JSON)
	private String wfJson;

}
