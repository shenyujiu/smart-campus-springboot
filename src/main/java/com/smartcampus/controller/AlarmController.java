package com.smartcampus.controller;

import com.smartcampus.common.Result;
import com.smartcampus.entity.Alarm;
import com.smartcampus.service.IAlarmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/alarms")
@CrossOrigin
public class AlarmController {

    @Autowired
    private IAlarmService alarmService;

    @GetMapping
    public List<Alarm> list() {
        return alarmService.listWithDevice();
    }
}
