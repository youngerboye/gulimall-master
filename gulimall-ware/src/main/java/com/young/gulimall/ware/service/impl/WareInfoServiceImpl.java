package com.young.gulimall.ware.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.young.common.utils.Constant;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.young.common.utils.PageUtils;
import com.young.common.utils.Query;

import com.young.gulimall.ware.dao.WareInfoDao;
import com.young.gulimall.ware.entity.WareInfoEntity;
import com.young.gulimall.ware.service.WareInfoService;


@Service
public class WareInfoServiceImpl extends ServiceImpl<WareInfoDao, WareInfoEntity> implements WareInfoService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Object key = params.get(Constant.KEY);

        LambdaQueryWrapper<WareInfoEntity> wrapper = new LambdaQueryWrapper<>();
        if (ObjectUtils.isNotEmpty(key)) {
            wrapper = wrapper.eq(WareInfoEntity::getId,key).or()
                    .like(WareInfoEntity::getName,key).or()
                    .like(WareInfoEntity::getAddress,key).or()
                    .like(WareInfoEntity::getAreacode,key);

        }
        IPage<WareInfoEntity> page = this.page(
                new Query<WareInfoEntity>().getPage(params), wrapper
        );
        return new PageUtils(page);
    }

}