package com.smartcampus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("alarm")
public class Alarm {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String deviceSn; // store SN for easier join or query
    private String alarmType;
    private String alarmValue;
    private String detail;
    private LocalDateTime triggerTime;

    @TableField(exist = false)
    private Device device; // For response
}
