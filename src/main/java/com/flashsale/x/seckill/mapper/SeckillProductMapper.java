package com.flashsale.x.seckill.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.flashsale.x.seckill.entity.SeckillProduct;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

public interface SeckillProductMapper extends BaseMapper<SeckillProduct> {
    @Update("UPDATE t_seckill_product SET available_stock = available_stock - 1, version = version + 1 WHERE id = #{id} AND available_stock > 0")
    int deductStock(@Param("id") Long id);
}
