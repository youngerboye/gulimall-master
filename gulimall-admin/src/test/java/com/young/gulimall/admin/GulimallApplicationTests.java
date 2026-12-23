package com.young.gulimall.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.young.gulimall.product.entity.BrandEntity;
import com.young.gulimall.product.service.BrandService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

/**
 * 谷粒商城单体集成测试入口
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(classes = GulimallApplication.class)
public class GulimallApplicationTests {

    @Autowired
    BrandService brandService;

    @Test
    public void contextLoads() {
    }

    @Test
    public void testSave() {
        BrandEntity brandEntity = new BrandEntity();
        brandEntity.setBrandId(1L);
        brandEntity.setDescript("华为");
        brandEntity.setName("华为");
        brandService.save(brandEntity);
        System.out.println("保存成功....");
    }

    @Test
    public void testQuery() {
        List<BrandEntity> list = brandService.list(new QueryWrapper<BrandEntity>().eq("name", "华为"));
        list.forEach(System.out::println);
    }
}
