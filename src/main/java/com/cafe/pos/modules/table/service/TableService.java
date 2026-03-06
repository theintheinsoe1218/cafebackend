package com.cafe.pos.modules.table.service;

import com.cafe.pos.modules.auth.repository.BranchRepository;
import com.cafe.pos.modules.table.dto.TableDto;
import com.cafe.pos.modules.table.entity.CafeTable;
import com.cafe.pos.modules.table.mapper.TableMapper;
import com.cafe.pos.modules.table.repository.TableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TableService {

    private final TableRepository tableRepository;
    private final BranchRepository branchRepository;
    private final TableMapper tableMapper;

    public List<TableDto> getTablesByBranch(Long branchId) {
        return tableRepository.findByBranchId(branchId).stream()
                .map(tableMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public TableDto createTable(TableDto tableDto) {
        CafeTable table = tableMapper.toEntity(tableDto);
        table.setBranch(branchRepository.findById(tableDto.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found")));

        CafeTable savedTable = tableRepository.save(table);
        return tableMapper.toDto(savedTable);
    }

    @Transactional
    public TableDto updateTableStatus(Long tableId, String status) {
        CafeTable table = tableRepository.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));
        table.setStatus(status);
        return tableMapper.toDto(tableRepository.save(table));
    }
}
