package com.cafe.pos.modules.kitchen.service;

import com.cafe.pos.modules.kitchen.dto.KitchenOrderDto;
import com.cafe.pos.modules.kitchen.entity.KitchenOrder;
import com.cafe.pos.modules.kitchen.mapper.KitchenMapper;
import com.cafe.pos.modules.kitchen.repository.KitchenOrderRepository;
import com.cafe.pos.modules.kitchen.repository.KitchenStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KitchenService {

    private final KitchenOrderRepository kitchenOrderRepository;
    private final KitchenStationRepository stationRepository;
    private final KitchenMapper kitchenMapper;

    public List<KitchenOrderDto> getPendingOrdersByStation(Long stationId) {
        return kitchenOrderRepository.findByStationIdAndStatus(stationId, "PENDING").stream()
                .map(kitchenMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public KitchenOrderDto updateKitchenOrderStatus(Long kitchenOrderId, String status) {
        KitchenOrder kitchenOrder = kitchenOrderRepository.findById(kitchenOrderId)
                .orElseThrow(() -> new RuntimeException("Kitchen order not found"));
        kitchenOrder.setStatus(status);
        return kitchenMapper.toDto(kitchenOrderRepository.save(kitchenOrder));
    }

    public List<KitchenOrderDto> getActiveKitchenOrders() {
        return kitchenOrderRepository.findByStatus("PREPARING").stream()
                .map(kitchenMapper::toDto)
                .collect(Collectors.toList());
    }
}
