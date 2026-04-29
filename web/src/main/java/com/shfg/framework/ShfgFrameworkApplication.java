package com.shfg.framework;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 主启动类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@SpringBootApplication
@MapperScan({"com.shfg.framework.dao.mapper"})
public class ShfgFrameworkApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShfgFrameworkApplication.class, args);
    }

}
