package com.smartcampus.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smartcampus.entity.Alarm;
import com.smartcampus.entity.Device;
import com.smartcampus.mapper.AlarmMapper;
import com.smartcampus.mapper.DeviceMapper;
import com.smartcampus.service.IAlarmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AlarmServiceImpl extends ServiceImpl<AlarmMapper, Alarm> implements IAlarmService {

    @Autowired
    private DeviceMapper deviceMapper;

    @Override
    public List<Alarm> listWithDevice() {
        List<Alarm> alarms = this.list();
        if (alarms.isEmpty()) return alarms;

        // Fetch all devices for these alarms
        List<String> sns = alarms.stream().map(Alarm::getDeviceSn).distinct().collect(Collectors.toList());
        if (!sns.isEmpty()) {
            List<Device> devices = deviceMapper.selectList(new LambdaQueryWrapper<Device>().in(Device::getSn, sns));
            Map<String, Device> deviceMap = devices.stream().collect(Collectors.toMap(Device::getSn, d -> d));

            for (Alarm alarm : alarms) {
                alarm.setDevice(deviceMap.get(alarm.getDeviceSn()));
            }
        }
        return alarms;
    }
}
