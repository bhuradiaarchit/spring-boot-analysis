package com.example.analysis.repository;

import com.example.analysis.entity.MarketEntity;
import com.example.analysis.model.Market;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarketJPARepository extends JpaRepository<MarketEntity, Long> {
}
