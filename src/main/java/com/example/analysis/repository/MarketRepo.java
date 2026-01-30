package com.example.analysis.repository;

import com.example.analysis.model.Market;

import java.util.List;

public interface MarketRepo {
    List<Market> getAllEquities();
    Market getEquityById(long id);
    Market saveEquity(Market saveEquity);
}
