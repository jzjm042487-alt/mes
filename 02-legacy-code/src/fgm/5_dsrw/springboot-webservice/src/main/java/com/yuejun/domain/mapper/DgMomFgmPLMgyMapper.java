package com.yuejun.domain.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgy;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DgMomFgmPLMgyMapper extends BaseMapper<DgMomFgmPLMgy> {


    @Select(" SELECT DISTINCT " +
            "  GYK.ID  " +
            "FROM " +
            "  DGMOMPTMOMDGFGMPLMGYK GYK " +
            "  LEFT JOIN DGMOMPTMOMDGFGMPLMGY GY ON GYK.PARENTID = GY.ID  " +
            "WHERE " +
            "  GYK.MOMDATASTATE = '0'  " +
            "  AND GY.SSBJGUID = #{momssbjguid}  " +
            "  AND GY.PARTLISTID = #{gyljqdid} ")
    List<DgMomFgmPLMgy> findGyData(String gyljqdid, String momssbjguid);
}
