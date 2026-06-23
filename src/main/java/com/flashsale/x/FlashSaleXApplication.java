package com.flashsale.x;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.flashsale.x.**.mapper")
public class FlashSaleXApplication {
    public static void main(String[] args) {
        SpringApplication.run(FlashSaleXApplication.class, args);
    }
}
