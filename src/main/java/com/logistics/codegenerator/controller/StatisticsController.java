package com.logistics.codegenerator.controller;


import com.logistics.codegenerator.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stats")
public class StatisticsController {

    private StatisticsService statisticsService;
    @Autowired

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;

    }

    @GetMapping("visits")
    public ResponseEntity<Integer>getWebsiteVisits(){
        try {
            int getVisitsCount = statisticsService.getVisitsCount();
            return new ResponseEntity<>(getVisitsCount, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}
