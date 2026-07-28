package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.HanCaiErJiKuMessage;
import com.yuejun.dgwebservice.bean.HanCaiErJiKuMessageTmp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author lj
 * @create 2023-09-26 9:57
 */
@Mapper
public interface HanCaiErJiKuMessageMapper extends BaseMapper<HanCaiErJiKuMessage> {
    @Select("${sql}")
    List<HanCaiErJiKuMessage> findHancaiBaseInfoTempLists(@Param("sql")String sql);
    @Update("update DGMOMPTDGMOMGLLJJCKGLJCSJWH set  momweigth=momweigth+ ${momweigth} where id='${id}' ")
    void updateZlStatue(@Param("momweigth") Double momweigth, @Param("id") String id);
}
