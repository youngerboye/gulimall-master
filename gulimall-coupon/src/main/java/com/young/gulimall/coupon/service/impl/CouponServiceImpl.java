package com.young.gulimall.coupon.service.impl;

import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.young.common.utils.PageUtils;
import com.young.common.utils.Query;

import com.young.gulimall.coupon.dao.CouponDao;
import com.young.gulimall.coupon.entity.CouponEntity;
import com.young.gulimall.coupon.service.CouponService;


@Service
public class CouponServiceImpl extends ServiceImpl<CouponDao, CouponEntity> implements CouponService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<CouponEntity> page = this.page(
                new Query<CouponEntity>().getPage(params),
                new QueryWrapper<CouponEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public List<CouponEntity> memberCoupons() {
        CouponEntity couponEntity = new CouponEntity();
        couponEntity.setCouponName("满100减10");
        return Collections.singletonList(couponEntity);
    }

}