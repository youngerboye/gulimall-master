package com.young.gulimall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.young.common.utils.PageUtils;
import com.young.gulimall.coupon.entity.CouponEntity;

import java.util.List;
import java.util.Map;

/**
 * 优惠券信息
 *
 * @author lxy
 * @email aethon47@163.com
 * @date 2021-06-22 15:28:57
 */
public interface CouponService extends IService<CouponEntity> {

    PageUtils queryPage(Map<String, Object> params);

    /**
     * 获取会员优惠券示例列表（原 OpenFeign 测试接口下沉为本地方法）
     */
    List<CouponEntity> memberCoupons();
}

