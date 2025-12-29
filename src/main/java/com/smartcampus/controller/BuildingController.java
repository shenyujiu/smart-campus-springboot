package com.smartcampus.controller;

import com.smartcampus.common.Result;
import com.smartcampus.entity.Building;
import com.smartcampus.service.IBuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/buildings")
@CrossOrigin
public class BuildingController {

    @Autowired
    private IBuildingService buildingService;

    @GetMapping
    public List<Building> list() {
        return buildingService.list();
    }
}
