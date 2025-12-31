package com.egov.oc.mapper;

import java.util.UUID;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.egov.oc.entity.OCEntity;
import com.egov.oc.model.OCRequest;

@Mapper(componentModel = "spring")
public interface OCMapper {

	@Mapping(target = "uuid", source = "uuid", qualifiedByName = "stringToUuid")
	OCEntity modeltoEntity(OCRequest request);

	@Mapping(target = "uuid", source = "uuid", qualifiedByName = "uuidToString")
	OCRequest entitytoModel(OCEntity entity);

	@Named("stringToUuid")
	default UUID stringToUuid(String uuid) {
		return uuid == null || uuid.isEmpty() ? null : UUID.fromString(uuid);
	}

	@Named("uuidToString")
	default String uuidToString(UUID uuid) {
		return uuid == null ? null : uuid.toString();
	}

}
