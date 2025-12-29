package com.smartcampus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("energy_data")
public class EnergyData {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String deviceSn;
    private BigDecimal voltage;
    private BigDecimal current;
    private BigDecimal realPower;
    private BigDecimal totalEnergy;
    private LocalDateTime collectTime;
}
