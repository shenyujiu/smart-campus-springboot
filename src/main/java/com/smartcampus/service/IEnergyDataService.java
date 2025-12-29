package com.smartcampus.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.smartcampus.entity.EnergyData;

import java.util.List;

public interface IEnergyDataService extends IService<EnergyData> {
    EnergyData getLatest(String deviceSn);
    List<EnergyData> getTrend(String deviceSn);
}
