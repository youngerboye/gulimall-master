package com.young.gulimall.admin;

import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 谷粒商城模块化单体统一启动入口（整合后台管理与全部业务模块）
 */
@SpringBootApplication(
        scanBasePackages = "com.young.gulimall",
        exclude = {DataSourceAutoConfiguration.class, DruidDataSourceAutoConfigure.class}
)
public class GulimallApplication {

    public static void main(String[] args) {
        SpringApplication.run(GulimallApplication.class, args);
    }

}
