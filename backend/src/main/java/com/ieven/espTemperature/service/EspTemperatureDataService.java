package com.ieven.espTemperature.service;

import com.ieven.espTemperature.api.dto.EspTemperatureDataDTO;
import com.ieven.espTemperature.api.out.EspTemperatureResponse;
import com.ieven.espTemperature.model.EspTemperatureData;

import java.util.List;

public interface EspTemperatureDataService {

    int insertTemperatureData(EspTemperatureData temperatureData);

    List<EspTemperatureData> selectAll();

    EspTemperatureResponse getCurrenTemperature(String deviceId);

    List<EspTemperatureDataDTO> getLatestTemperatures(String deviceId, Integer limit);

}