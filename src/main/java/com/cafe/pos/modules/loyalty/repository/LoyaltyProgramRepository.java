package com.cafe.pos.modules.loyalty.repository;

import com.cafe.pos.modules.loyalty.entity.LoyaltyProgram;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoyaltyProgramRepository extends JpaRepository<LoyaltyProgram, Long> {
    List<LoyaltyProgram> findByIsActiveTrue();
}
