package com.ieven.espTemperature.service.impl;

import com.ieven.espTemperature.api.dto.EspTemperatureDataDTO;
import com.ieven.espTemperature.api.out.EspTemperatureResponse;
import com.ieven.espTemperature.mapper.EspTemperatureDataMapper;
import com.ieven.espTemperature.model.EspTemperatureData;
import com.ieven.espTemperature.service.EspTemperatureDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EspTemperatureDataServiceImpl implements EspTemperatureDataService {

    @Autowired
    private EspTemperatureDataMapper temperatureDataMapper;

    @Override
    public int insertTemperatureData(EspTemperatureData temperatureData) {
        // 调用Mapper的insert方法，返回受影响行数（1=成功，0=失败）
        return temperatureDataMapper.insert(temperatureData);
    }


    @Override
    public List<EspTemperatureData> selectAll() {
        // 调用Mapper的insert方法，返回受影响行数（1=成功，0=失败）
        return temperatureDataMapper.selectList(null);
    }

    @Override
    public EspTemperatureResponse getCurrenTemperature(String deviceId) {
        EspTemperatureResponse response = new EspTemperatureResponse();
        BigDecimal currentTemperature = temperatureDataMapper.selectCurrentTemperature(deviceId);
        response.setTemperature(currentTemperature);
        return response;
    }

    @Override
    public List<EspTemperatureDataDTO> getLatestTemperatures(String deviceId, Integer limit) {
        return temperatureDataMapper.selectLatestTemperatures(deviceId, limit);
    }


}