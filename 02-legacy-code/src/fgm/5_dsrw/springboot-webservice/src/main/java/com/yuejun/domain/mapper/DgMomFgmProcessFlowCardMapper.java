package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmProceFlowCardTemp;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessFlowCard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-13 9:57
 */
@Mapper
public interface DgMomFgmProcessFlowCardMapper extends BaseMapper<DgMomFgmProcessFlowCard> {


    //@Select("SELECT * FROM DGMOMPTDGFGMPROCESSFLOWCARD card WHERE card.SSBJGUID = #{momssbjguid} AND card.WJMC = #{wjh} ORDER BY TO_NUMBER( XH, '9999' )")
    @Select("SELECT  " +
            "  *   " +
            "FROM  " +
            "  DGMOMPTDGFGMPROCESSCARD card   " +
            "WHERE  " +
            "  card.SSBJGUID = #{momssbjguid}   " +
            "  AND card.WJMC = #{wjh}   " +
            "ORDER BY  " +
            "  TO_NUMBER( jlxh, '99999999' )")
    List<DgMomFgmProcessFlowCard> findProcessFlowCardList(@Param("wjh") String wjh, @Param("momssbjguid") String momssbjguid);


    @Select("${sql}")
    List<DgMomFgmProcessFlowCard> findProcessFlowCardListByWjh(String sql);


    @Select("${sql}")
    List<DgMomFgmProcessFlowCard> findProcessRouteCardPTList(String sql);
}
