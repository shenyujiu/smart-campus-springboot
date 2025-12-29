package com.smartcampus.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.smartcampus.entity.Alarm;

import java.util.List;

public interface IAlarmService extends IService<Alarm> {
    List<Alarm> listWithDevice();
}
