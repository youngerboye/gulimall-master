package com.young.gulimall.admin.config;

import com.baomidou.mybatisplus.extension.plugins.PaginationInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 统一 MyBatis-Plus 与事务配置，扫描全部业务模块与系统管理模块的 DAO 接口
 */
@Configuration
@EnableTransactionManagement
@MapperScan({
        "com.young.gulimall.product.dao",
        "com.young.gulimall.coupon.dao",
        "com.young.gulimall.member.dao",
        "com.young.gulimall.order.dao",
        "com.young.gulimall.ware.dao",
        "com.young.gulimall.admin.modules.app.dao",
        "com.young.gulimall.admin.modules.job.dao",
        "com.young.gulimall.admin.modules.oss.dao",
        "com.young.gulimall.admin.modules.sys.dao"
})
public class MyBatisConfig {

    /**
     * 分页插件
     */
    @Bean
    public PaginationInterceptor paginationInterceptor() {
        PaginationInterceptor paginationInterceptor = new PaginationInterceptor();
        // 设置请求的页面大于最大页后操作，true 调回到首页，false 继续请求，默认 false
        paginationInterceptor.setOverflow(true);
        // 设置最大单页限制数量，默认 500 条，-1 不受限制
        paginationInterceptor.setLimit(1000);
        return paginationInterceptor;
    }
}
