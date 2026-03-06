package com.cafe.pos.modules.payment.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class BillSplitDto {
    private Long id;
    private Long orderId;
    private String splitType;
    private Integer totalParts;
    private LocalDateTime createdAt;
    private List<BillSplitItemDto> splitItems;
}
