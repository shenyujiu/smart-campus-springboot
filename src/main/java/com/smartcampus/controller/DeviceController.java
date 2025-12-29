package com.smartcampus.controller;

import com.smartcampus.common.Result;
import com.smartcampus.entity.Device;
import com.smartcampus.service.IDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/devices")
@CrossOrigin
public class DeviceController {

    @Autowired
    private IDeviceService deviceService;

    @GetMapping
    public List<Device> list() {
        return deviceService.list();
    }
}
