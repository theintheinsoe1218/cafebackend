package com.cafe.pos.modules.table.mapper;

import com.cafe.pos.modules.auth.entity.Branch;
import com.cafe.pos.modules.table.dto.TableDto;
import com.cafe.pos.modules.table.entity.CafeTable;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-06T11:32:27+0630",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 1.4.200.v20221012-0724, environment: Java 17.0.4.1 (Eclipse Adoptium)"
)
@Component
public class TableMapperImpl implements TableMapper {

    @Override
    public TableDto toDto(CafeTable entity) {
        if ( entity == null ) {
            return null;
        }

        TableDto tableDto = new TableDto();

        tableDto.setBranchId( entityBranchId( entity ) );
        tableDto.setCapacity( entity.getCapacity() );
        tableDto.setId( entity.getId() );
        tableDto.setQrCodeUrl( entity.getQrCodeUrl() );
        tableDto.setStatus( entity.getStatus() );
        tableDto.setTableNumber( entity.getTableNumber() );

        return tableDto;
    }

    @Override
    public CafeTable toEntity(TableDto dto) {
        if ( dto == null ) {
            return null;
        }

        CafeTable cafeTable = new CafeTable();

        cafeTable.setId( dto.getId() );
        cafeTable.setCapacity( dto.getCapacity() );
        cafeTable.setQrCodeUrl( dto.getQrCodeUrl() );
        cafeTable.setStatus( dto.getStatus() );
        cafeTable.setTableNumber( dto.getTableNumber() );

        return cafeTable;
    }

    private Long entityBranchId(CafeTable cafeTable) {
        if ( cafeTable == null ) {
            return null;
        }
        Branch branch = cafeTable.getBranch();
        if ( branch == null ) {
            return null;
        }
        Long id = branch.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
