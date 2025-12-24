/*
 * Copyright 2013-2018 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.ieven.espTemperature.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ieven.espTemperature.api.dto.EspTemperatureDataDTO;
import com.ieven.espTemperature.api.out.EspTemperatureResponse;
import com.ieven.espTemperature.model.EspTemperatureData;
import com.ieven.espTemperature.service.EspTemperatureDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author <a href="mailto:chenxilzx1@gmail.com">theonefx</a>
 */
@RestController
@RequestMapping("/temperature")
public class EspTemperatureDataController {

    @Autowired
    private EspTemperatureDataService temperatureDataService;


    @GetMapping("/getAll")
    @ResponseBody
    public String get() {
        try {
            List<EspTemperatureData> allData = temperatureDataService.selectAll();
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(allData);
        } catch (Exception e) {
            return "查询全部数据异常：" + e.getMessage();
        }
    }

    @PostMapping("/insert")
    public String insertData(@RequestBody EspTemperatureData data) {
        try {
            data.setReportTime(LocalDateTime.now());
            int rows = temperatureDataService.insertTemperatureData(data);
            return rows > 0 ? "插入成功！" : "插入失败！";
        } catch (Exception e) {
            return "插入异常：" + e.getMessage();
        }
    }

    @GetMapping("/current")
    @ResponseBody
    public EspTemperatureResponse current(@RequestParam(name = "deviceId") String deviceId) {
        return temperatureDataService.getCurrenTemperature(deviceId);
    }

    @GetMapping("/latest")
    @ResponseBody
    public List<EspTemperatureDataDTO> latest(@RequestParam(name = "deviceId") String deviceId, @RequestParam(name = "limit") Integer limit) {
        return temperatureDataService.getLatestTemperatures(deviceId, limit);
    }

}