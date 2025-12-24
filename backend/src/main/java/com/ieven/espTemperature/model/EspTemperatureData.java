package com.ieven.espTemperature.model;

import lombok.Data;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * 严格匹配你的实体包路径：com.ieven.esptemperature.mybatis.entity
 */
@Data
public class EspTemperatureData {

    /**
     * 主键
     */
    private Long id;

    /**
     * 设备id
     */
    private String deviceId;

    /**
     * 温度
     */
    private BigDecimal temperature;

    /**
     * 上报时间
     */
    private LocalDateTime reportTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}