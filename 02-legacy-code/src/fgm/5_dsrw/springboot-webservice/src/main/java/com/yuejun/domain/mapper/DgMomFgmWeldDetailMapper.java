package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldDetail;
import org.apache.ibatis.annotations.Mapper;
/**
 * 焊缝明细表
 * 记录的是谁和谁焊，用什么焊接方法，用什么焊材信息；
 */
@Mapper
public interface DgMomFgmWeldDetailMapper extends BaseMapper<DgMomFgmWeldDetail> {
}
