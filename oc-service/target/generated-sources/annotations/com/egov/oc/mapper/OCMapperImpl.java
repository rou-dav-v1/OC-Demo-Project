package com.egov.oc.mapper;

import com.egov.oc.entity.OCEntity;
import com.egov.oc.model.OCRequest;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-31T09:47:04+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_202 (Oracle Corporation)"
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
        oCEntity.wfCurrentState( request.getWfCurrentState() );
        oCEntity.filestoreId( request.getFilestoreId() );
        oCEntity.dataJson( request.getDataJson() );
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
        oCRequest.wfCurrentState( entity.getWfCurrentState() );
        oCRequest.filestoreId( entity.getFilestoreId() );
        oCRequest.dataJson( entity.getDataJson() );
        oCRequest.wfJson( entity.getWfJson() );

        return oCRequest.build();
    }
}
