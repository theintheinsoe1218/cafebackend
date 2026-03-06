package com.cafe.pos.modules.table.mapper;

import com.cafe.pos.modules.table.dto.TableDto;
import com.cafe.pos.modules.table.entity.CafeTable;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TableMapper {

    @Mapping(source = "branch.id", target = "branchId")
    TableDto toDto(CafeTable entity);

    @Mapping(target = "branch", ignore = true)
    @Mapping(target = "tenantId", ignore = true)
    CafeTable toEntity(TableDto dto);
}
