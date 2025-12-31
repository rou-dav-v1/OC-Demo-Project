package com.egov.oc.entity;

import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;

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
	@GeneratedValue(generator = "UUID")
	@GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
	@Column(name = "uuid", nullable = false, updatable = false)
	private UUID uuid;

	@Column(name = "application_no")
	private String applicationNo;

	@Column(name = "wf_current_state")
	private String wfCurrentState;

	@Column(name = "filestore_id")
	private String filestoreId;

	 // JSON stored as TEXT / JSONB
    @Type(type = "text")
    @Column(name = "data_json", columnDefinition = "TEXT")
	private String dataJson;

    @Type(type = "text")
    @Column(name = "wf_json", columnDefinition = "TEXT")
	private String wfJson;

}
