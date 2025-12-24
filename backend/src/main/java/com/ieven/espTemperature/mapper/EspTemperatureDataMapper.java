package com.ieven.espTemperature.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ieven.espTemperature.api.dto.EspTemperatureDataDTO;
import com.ieven.espTemperature.model.EspTemperatureData;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * 若不用XML，可直接注解方式；若用XML则保留空接口，只加@Mapper
 */
@Mapper
public interface EspTemperatureDataMapper extends BaseMapper<EspTemperatureData> {

    // 方式2：XML方式（需在mappers目录下创建EspTemperatureDataMapper.xml，二选一即可）
    int insert(EspTemperatureData temperatureData);

    BigDecimal selectCurrentTemperature(@Param("deviceId") String deviceId);

    List<EspTemperatureDataDTO> selectLatestTemperatures(@Param("deviceId") String deviceId, @Param("limit") Integer limit);

}