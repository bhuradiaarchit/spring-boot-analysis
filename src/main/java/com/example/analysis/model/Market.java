package com.example.analysis.model;

public class Market {
    public Long id;
    public String equity;
    public long price;

    public Market(long id, String equity, long price) {
        this.id = id;
        this.equity = equity;
        this.price = price;
    }
    public Market(){}

}