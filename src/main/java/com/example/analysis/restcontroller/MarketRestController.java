package com.example.analysis.restcontroller;

import com.example.analysis.model.Market;
import com.example.analysis.service.MarketService;
import com.example.analysis.service.MarketServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/market/1.0/")
public class MarketRestController {

 private final MarketServiceImpl marketService;

    public MarketRestController(MarketServiceImpl marketService) {
        this.marketService = marketService;
    }

    @GetMapping("/welcome")
    public String welcome(){
        return "welcome";
    }



    @GetMapping("/equities")
    public List<Market> getEquities() {
        return marketService.getAllEquities();
    }
    @GetMapping("/equities/{id}")
    public Market getEquityById(@PathVariable long id){
        return marketService.getEquityById(id);
    }
   @PostMapping("/equities/addnew")
    public Market addNewEquity(@RequestBody Market m){
        return marketService.saveEquity(m);
    }
    @PutMapping("/equities/{id}")
    public Market updateEquity(@PathVariable long id, @RequestBody Market m){
        System.out.println("Update equity"+ id+ m.equity);
       return marketService.updateEquity(id,m);
    }
@DeleteMapping("/equities/{id}")
    public void deleteEquityById(@PathVariable long id){
        marketService.deleteEquityById(id);
    }

}
