package com.smartcampus.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smartcampus.entity.EnergyData;
import com.smartcampus.mapper.EnergyDataMapper;
import com.smartcampus.service.IEnergyDataService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class EnergyDataServiceImpl extends ServiceImpl<EnergyDataMapper, EnergyData> implements IEnergyDataService {
    @Override
    public EnergyData getLatest(String deviceSn) {
        return this.baseMapper.selectOne(new QueryWrapper<EnergyData>()
                .eq("device_sn", deviceSn)
                .orderByDesc("collect_time")
                .last("LIMIT 1"));
    }

    @Override
    public List<EnergyData> getTrend(String deviceSn) {
        // Get last 10 records
        List<EnergyData> list = this.baseMapper.selectList(new QueryWrapper<EnergyData>()
                .eq("device_sn", deviceSn)
                .orderByDesc("collect_time")
                .last("LIMIT 10"));
        // Reverse to be chronological for chart
        Collections.reverse(list);
        return list;
    }
}
