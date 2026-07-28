package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgykmx;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessFlowCard;
import com.yuejun.domain.mapper.DgMomFgmProcessFlowCardMapper;
import com.yuejun.domain.service.DgMomFgmPLMgykmxService;
import com.yuejun.domain.service.DgMomFgmProcessFlowCardService;
import com.yuejun.domain.service.RouteFlowJKService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-13 9:55
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmProcessFlowCardServiceImpl  extends ServiceImpl<DgMomFgmProcessFlowCardMapper, DgMomFgmProcessFlowCard> implements DgMomFgmProcessFlowCardService {



    @Autowired
    private DgMomFgmProcessFlowCardMapper dgMomFgmProcessFlowCardMapper;

    @Autowired
    private DgMomFgmPLMgykmxService dgMomFgmPLMgykmxService;

    @Autowired
    private RouteFlowJKService routeFlowJKService;



    @Override
    public List<DgMomFgmProcessFlowCard> findProcessFlowCardList(String wjh, String momssbjguid) {
        return dgMomFgmProcessFlowCardMapper.findProcessFlowCardList(wjh,momssbjguid);
    }

    @Override
    public List<DgMomFgmProcessFlowCard> findProcessFlowCardListByWjh(String wjh) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  *  " +
                " FROM " +
                "  DGMOMPTDGFGMPROCESSCARD  " +
                " WHERE " +
                "  SSBJBB = ( SELECT max( SSBJBB ) FROM DGMOMPTDGFGMPROCESSCARD WHERE WJMC = '"+wjh+"' AND ISDELETE = '0' )  " +
                "  AND WJMC = '"+wjh+"'  " +
                "  AND ISDELETE = 0  ORDER BY TO_NUMBER( jlxh, '99999999' ) ");
        return dgMomFgmProcessFlowCardMapper.findProcessFlowCardListByWjh(sql.toString());
    }

    /**
     * 一体化平台工艺路线信息同步
     */
    @Override
    public void PLMtoGenerateGYLX(String cj, String drawing) {

//        drawing = "63S2414MX";

        //查询未整理的工艺流程卡明细（工序）
        List<DgMomFgmPLMgykmx> dgMomFgmPLMgykmxList = dgMomFgmPLMgykmxService.findGylckMx(cj,drawing);
        if(dgMomFgmPLMgykmxList != null && dgMomFgmPLMgykmxList.size() > 0){
            //数据封装，把一体化平台同步的工序信息转化后保存到工艺流程卡临时表中；
            routeFlowJKService.batchSaveYTHGyData(dgMomFgmPLMgykmxList);
            //更新一体化平台的工艺数据；
            String ids = dgMomFgmPLMgykmxList.stream().map(DgMomFgmPLMgykmx::getID).collect(Collectors.joining(","));
            dgMomFgmPLMgykmxService.updateYclStaue(ids);
        }
    }

    @Override
    public List<DgMomFgmProcessFlowCard> findProcessRouteCardPTList(String processIDs) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  card.ID,  " +
                "  card.HJGS AS LSHJGS,  " +
                "  card.DJGS AS LSDJGS,  " +
                "  card.ZJGS AS LSZJGS,  " +
                "  TRUNC(  " +
                "    (  " +
                "      (  " +
                "        substr( nvl( card.HJGS, '00:00' ), 0, instr( nvl( card.HJGS, '00:00' ), ':' ) - 1 ) * 60   " +
                "        ) + (  " +
                "        substr( nvl( card.HJGS, '00:00' ), instr( nvl( card.HJGS, '00:00' ), ':' ) + 1, 20 )   " +
                "      )   " +
                "    ) / ( 60 * nvl( card.SL, 1 ) )   " +
                "    ) || ':' || TRIM(  " +
                "    TO_CHAR(  " +
                "      MOD(  " +
                "        (  " +
                "          (  " +
                "            substr( nvl( card.HJGS, '00:00' ), 0, instr( nvl( card.HJGS, '00:00' ), ':' ) - 1 ) * 60   " +
                "            ) + (  " +
                "            substr( nvl( card.HJGS, '00:00' ), instr( nvl( card.HJGS, '00:00' ), ':' ) + 1, 20 )   " +
                "          )   " +
                "        ) / nvl( card.SL, 1 ),  " +
                "        60   " +
                "      ),  " +
                "      '00'   " +
                "    )   " +
                "  ) AS HJGS,  " +
                "  TRUNC(  " +
                "    (  " +
                "      (  " +
                "        substr( nvl( card.DJGS, '00:00' ), 0, instr( nvl( card.DJGS, '00:00' ), ':' ) - 1 ) * 60   " +
                "        ) + (  " +
                "        substr( nvl( card.DJGS, '00:00' ), instr( nvl( card.DJGS, '00:00' ), ':' ) + 1, 20 )   " +
                "      )   " +
                "    ) / ( 60 * nvl( card.SL, 1 ) )   " +
                "    ) || ':' || TRIM(  " +
                "    TO_CHAR(  " +
                "      MOD(  " +
                "        (  " +
                "          (  " +
                "            substr( nvl( card.DJGS, '00:00' ), 0, instr( nvl( card.DJGS, '00:00' ), ':' ) - 1 ) * 60   " +
                "            ) + (  " +
                "            substr( nvl( card.DJGS, '00:00' ), instr( nvl( card.DJGS, '00:00' ), ':' ) + 1, 20 )   " +
                "          )   " +
                "        ) / nvl( card.SL, 1 ),  " +
                "        60   " +
                "      ),  " +
                "      '00'   " +
                "    )   " +
                "  ) AS DJGS,  " +
                "  TRUNC(  " +
                "    (  " +
                "      (  " +
                "        substr( nvl( card.ZJGS, '00:00' ), 0, instr( nvl( card.ZJGS, '00:00' ), ':' ) - 1 ) * 60   " +
                "        ) + (  " +
                "        substr( nvl( card.ZJGS, '00:00' ), instr( nvl( card.ZJGS, '00:00' ), ':' ) + 1, 20 )   " +
                "      )   " +
                "    ) / ( 60 * nvl( card.SL, 1 ) )   " +
                "    ) || ':' || TRIM(  " +
                "    TO_CHAR(  " +
                "      MOD(  " +
                "        (  " +
                "          (  " +
                "            substr( nvl( card.ZJGS, '00:00' ), 0, instr( nvl( card.ZJGS, '00:00' ), ':' ) - 1 ) * 60   " +
                "            ) + (  " +
                "            substr( nvl( card.ZJGS, '00:00' ), instr( nvl( card.ZJGS, '00:00' ), ':' ) + 1, 20 )   " +
                "          )   " +
                "        ) / nvl( card.SL, 1 ),  " +
                "        60   " +
                "      ),  " +
                "      '00'   " +
                "    )   " +
                "  ) AS ZJGS   " +
                "FROM  " +
                "  DGMOMPTDGFGMPROCESSFLOWCARD card   " +
                "WHERE  " +
                "  card.ID IN ("+ StringUtilPlus.conversionDataForIn(processIDs)+") ");
        return dgMomFgmProcessFlowCardMapper.findProcessRouteCardPTList(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessFlowCard> findProcessRouteCardPTList111(String processIDs) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   card.ID,  " +
                "   card.DJGS,  " +
                "   card.DJGS AS HJGS   " +
                " FROM  " +
                "   DGMOMPTDGFGMPROCESSFLOWCARD card   " +
                " WHERE  " +
                "   card.ID IN ("+ StringUtilPlus.conversionDataForIn(processIDs)+") AND card.DJGS is not null   ");
        return dgMomFgmProcessFlowCardMapper.findProcessRouteCardPTList(sql.toString());
    }


}
