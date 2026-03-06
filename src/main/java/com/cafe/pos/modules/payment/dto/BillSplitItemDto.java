package com.cafe.pos.modules.payment.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BillSplitItemDto {
    private Long id;
    private Long orderItemId;
    private BigDecimal amount;
    private boolean isPaid;
}
