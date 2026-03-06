package com.cafe.pos.modules.loyalty.service;

import com.cafe.pos.modules.loyalty.dto.CustomerDto;
import com.cafe.pos.modules.loyalty.entity.Customer;
import com.cafe.pos.modules.loyalty.entity.CustomerLoyalty;
import com.cafe.pos.modules.loyalty.entity.LoyaltyProgram;
import com.cafe.pos.modules.loyalty.mapper.LoyaltyMapper;
import com.cafe.pos.modules.loyalty.repository.CustomerLoyaltyRepository;
import com.cafe.pos.modules.loyalty.repository.CustomerRepository;
import com.cafe.pos.modules.loyalty.repository.LoyaltyProgramRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LoyaltyService {

    private final CustomerRepository customerRepository;
    private final CustomerLoyaltyRepository customerLoyaltyRepository;
    private final LoyaltyProgramRepository loyaltyProgramRepository;
    private final LoyaltyMapper loyaltyMapper;

    public List<CustomerDto> searchCustomers(String query) {
        // Simple search logic for now
        return customerRepository.findAll().stream()
                .filter(c -> c.getName().contains(query) || c.getPhone().contains(query))
                .map(loyaltyMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public CustomerDto registerCustomer(CustomerDto dto) {
        Customer customer = loyaltyMapper.toEntity(dto);
        Customer savedCustomer = customerRepository.save(customer);

        // Initialize loyalty for the first active program
        List<LoyaltyProgram> programs = loyaltyProgramRepository.findByIsActiveTrue();
        if (!programs.isEmpty()) {
            CustomerLoyalty loyalty = new CustomerLoyalty();
            loyalty.setCustomer(savedCustomer);
            loyalty.setLoyaltyProgram(programs.get(0));
            customerLoyaltyRepository.save(loyalty);
        }

        return loyaltyMapper.toDto(savedCustomer);
    }

    @Transactional
    public void addPoints(Long customerId, BigDecimal orderAmount) {
        CustomerLoyalty loyalty = customerLoyaltyRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new RuntimeException("Loyalty account not found"));

        BigDecimal pointsToAdd = orderAmount.multiply(loyalty.getLoyaltyProgram().getPointsPerCurrency());
        loyalty.setPointsBalance(loyalty.getPointsBalance().add(pointsToAdd));
        customerLoyaltyRepository.save(loyalty);
    }
}
