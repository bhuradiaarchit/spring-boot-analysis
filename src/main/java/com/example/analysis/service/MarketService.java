package com.example.analysis.service;

import com.example.analysis.model.Market;

import java.util.List;

public interface MarketService {
    List<Market> getAllEquities();
    Market getEquityById(long id);
    Market saveEquity(Market saveEquity);

    Market updateEquity(long id,Market m);
    void deleteEquityById(long id);
}
