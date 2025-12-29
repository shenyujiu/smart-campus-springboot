package com.smartcampus.controller;

import com.smartcampus.common.Result;
import com.smartcampus.entity.EnergyData;
import com.smartcampus.service.IEnergyDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/energy")
@CrossOrigin
public class EnergyController {

    @Autowired
    private IEnergyDataService energyDataService;

    @GetMapping("/device/{sn}")
    public EnergyData getLatest(@PathVariable String sn) {
        return energyDataService.getLatest(sn);
    }

    @GetMapping("/device/{sn}/trend")
    public List<EnergyData> getTrend(@PathVariable String sn) {
        return energyDataService.getTrend(sn);
    }
}
