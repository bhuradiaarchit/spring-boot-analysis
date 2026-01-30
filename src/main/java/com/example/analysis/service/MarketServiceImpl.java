package com.example.analysis.service;

import com.example.analysis.entity.MarketEntity;
import com.example.analysis.model.Market;
import com.example.analysis.repository.MarketJPARepository;
import com.example.analysis.repository.MarketRepo;
import com.example.analysis.repository.MarketRepoImpl;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class MarketServiceImpl implements MarketService{

   // private final MarketRepoImpl repository;
    private final MarketJPARepository repository;

    public MarketServiceImpl(MarketJPARepository repository) {
        this.repository = repository;
    }

//    public MarketServiceImpl(MarketRepoImpl repository) {
//        this.repository = repository;
//    }
public static Market toModel(MarketEntity me){
    return new Market(me.id, me.equity, me.price);
}

    public static MarketEntity toEntity(Market me){
        return new MarketEntity(me.id==0?null:me.id, me.equity, me.price);
    }


    @Override
    public List<Market> getAllEquities() {
       // return repository.getAllEquities();
        List<MarketEntity> meList=repository.findAll();
        List<Market> mList=new ArrayList<>();
        for(int i=0;i<meList.size();i++){
            mList.add(toModel(meList.get(i)));
        }
        return mList;
    }


    @Override
    public Market getEquityById(long id) {
        MarketEntity meByid= repository.findById(id).orElseThrow();
        return toModel(meByid);
    }

    @Override
    public Market saveEquity(Market saveEquity) {

        MarketEntity addedMe = repository.save(toEntity(saveEquity));
        return toModel(addedMe);
    }

    @Override
    public Market updateEquity(long id, Market m) {
        //check if equity by id is present
        MarketEntity me= repository.findById(id).orElseThrow();
        //update fetched one with new value
        me.equity = m.equity;
        me.price = m.price;
        //save it again
        MarketEntity meUpdated= repository.save(me);

        //convert it to model instance and return
        return toModel(meUpdated);
    }

    @Override
    public void deleteEquityById(long id) {
        if(!repository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Equity not found" + id);
        }
        repository.deleteById(id);
    }
}
