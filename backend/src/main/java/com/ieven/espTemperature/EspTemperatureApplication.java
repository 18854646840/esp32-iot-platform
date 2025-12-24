package com.ieven.espTemperature;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ieven.espTemperature.mapper")
public class EspTemperatureApplication {

    public static void main(String[] args) {
        SpringApplication.run(EspTemperatureApplication.class, args);
    }

}
