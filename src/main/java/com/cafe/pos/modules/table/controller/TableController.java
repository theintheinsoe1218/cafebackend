package com.cafe.pos.modules.table.controller;

import com.cafe.pos.common.api.ApiResponse;
import com.cafe.pos.modules.table.dto.TableDto;
import com.cafe.pos.modules.table.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tables")
@RequiredArgsConstructor
public class TableController {

    private final TableService tableService;

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<ApiResponse<List<TableDto>>> getTablesByBranch(@PathVariable Long branchId) {
        return ResponseEntity.ok(ApiResponse.success(tableService.getTablesByBranch(branchId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TableDto>> createTable(@RequestBody TableDto tableDto) {
        return ResponseEntity.ok(ApiResponse.success(tableService.createTable(tableDto), "Table created successfully"));
    }

    @PatchMapping("/{tableId}/status")
    public ResponseEntity<ApiResponse<TableDto>> updateTableStatus(
            @PathVariable Long tableId, @RequestParam String status) {
        return ResponseEntity
                .ok(ApiResponse.success(tableService.updateTableStatus(tableId, status), "Table status updated"));
    }
}
