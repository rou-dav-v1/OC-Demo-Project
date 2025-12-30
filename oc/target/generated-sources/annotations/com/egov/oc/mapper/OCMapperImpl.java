package com.egov.oc.mapper;

import com.egov.oc.entity.OCEntity;
import com.egov.oc.model.OCRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-30T16:26:11+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.42.0.v20250526-2018, environment: Java 21.0.7 (Eclipse Adoptium)"
)
@Component
public class OCMapperImpl implements OCMapper {

    @Override
    public OCEntity modeltoEntity(OCRequest request) {
        if ( request == null ) {
            return null;
        }

        OCEntity.OCEntityBuilder oCEntity = OCEntity.builder();

        oCEntity.uuid( stringToUuid( request.getUuid() ) );
        oCEntity.applicationNo( request.getApplicationNo() );
        oCEntity.dataJson( request.getDataJson() );
        oCEntity.filestoreId( request.getFilestoreId() );
        oCEntity.wfCurrentState( request.getWfCurrentState() );
        oCEntity.wfJson( request.getWfJson() );

        return oCEntity.build();
    }

    @Override
    public OCRequest entitytoModel(OCEntity entity) {
        if ( entity == null ) {
            return null;
        }

        OCRequest.OCRequestBuilder oCRequest = OCRequest.builder();

        oCRequest.uuid( uuidToString( entity.getUuid() ) );
        oCRequest.applicationNo( entity.getApplicationNo() );
        oCRequest.dataJson( entity.getDataJson() );
        oCRequest.filestoreId( entity.getFilestoreId() );
        oCRequest.wfCurrentState( entity.getWfCurrentState() );
        oCRequest.wfJson( entity.getWfJson() );

        return oCRequest.build();
    }
}
