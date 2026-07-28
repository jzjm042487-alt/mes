package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessFlowCard;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRouteMx;
import com.yuejun.domain.mapper.DgMomFgmProcessRouteMxMapper;
import com.yuejun.domain.service.DgMomFgmProcessRouteMxService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-24 11:22
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmProcessRouteMxServiceImpl extends ServiceImpl<DgMomFgmProcessRouteMxMapper, DgMomFgmProcessRouteMx> implements DgMomFgmProcessRouteMxService {

    @Autowired
   private DgMomFgmProcessRouteMxMapper dgMomFgmProcessRouteMxMapper;
    @Override
    public List<DgMomFgmProcessRouteMx> findProcessRouteMxList(List cardID) {
        String cardIDS = cardID.stream().collect(Collectors.joining(",")).toString();
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  card.ID, " +
                "  card.HJGS, " +
                "  card.DJGS, " +
                "  card.ZJGS, " +
                "  card.LSHJGS, " +
                "  card.LSDJGS, " +
                "  card.LSZJGS,  " +
                "  card.SL  " +
                " FROM " +
                "  DGMOMPTDGFGMPROCESSCARD card  " +
                " WHERE " +
                "  card.LSHJGS IS  NULL  " +
                "  AND card.LSDJGS IS  NULL  " +
                "  AND card.LSZJGS IS  NULL  " +
                "  AND card.ID IN ("+ StringUtilPlus.conversionDataForIn(cardIDS) +") ");
        return dgMomFgmProcessRouteMxMapper.findProcessRouteMxList(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessRouteMx> findProcessRouteMxList222(List cardID) {
        if(cardID.size() > 1000){
            cardID = cardID.subList(0,1000);
        }
        String cardIDS = cardID.stream().collect(Collectors.joining(",")).toString();
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  card.ID, " +
                "  card.HJGS, " +
                "  card.DJGS, " +
                "  card.ZJGS, " +
                "  card.LSHJGS, " +
                "  card.LSDJGS, " +
                "  card.LSZJGS,  " +
                "  card.SL  " +
                " FROM " +
                "  DGMOMPTDGFGMPROCESSCARD card  " +
                " WHERE " +
                "  card.LSHJGS IS NOT NULL  " +
                "  AND card.LSDJGS IS NOT NULL  " +
                "  AND card.LSZJGS IS NOT NULL  " +
                "  AND card.ID IN ("+ StringUtilPlus.conversionDataForIn(cardIDS) +") ");
        return dgMomFgmProcessRouteMxMapper.findProcessRouteMxList(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessRouteMx> findProcessRouteCardPTList(String processIDs) {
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
                "  card.ID IN ("+StringUtilPlus.conversionDataForIn(processIDs)+") ");
        return dgMomFgmProcessRouteMxMapper.findProcessRouteMxList(sql.toString());
    }


    public void updateProcessRouteMxGs(DgMomFgmProcessRouteMx dgmomfgmprocessroutemx) {
        String momdjmanhour = dgmomfgmprocessroutemx.getMOMDJMANHOUR();
        String momhjmanhour = dgmomfgmprocessroutemx.getMOMHJMANHOUR();
        String momzjmanhour = dgmomfgmprocessroutemx.getMOMZJMANHOUR();
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMPROCESSROUTEMX  SET ");
        if(StringUtilPlus.isEmpty(momdjmanhour)){
            sql.append(" MOMDJMANHOUR = null ");
        }else{
            sql.append(" MOMDJMANHOUR = '"+momdjmanhour+"' ");
        }
        if(StringUtilPlus.isEmpty(momhjmanhour)){
            sql.append(" ,MOMHJMANHOUR = null ");
        }else{
            sql.append(" ,MOMHJMANHOUR = '"+momhjmanhour+"' ");
        }
        if(StringUtilPlus.isEmpty(momzjmanhour)){
            sql.append(" ,MOMZJMANHOUR = null ");
        }else{
            sql.append(" ,MOMZJMANHOUR = '"+momzjmanhour+"' ");
        }
        sql.append(" WHERE ");
        sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
        dgMomFgmProcessRouteMxMapper.updateProcessRouteMxGs(sql.toString());
    }


    public void updateProcessRouteMxGs1(StringBuilder sql) {
        dgMomFgmProcessRouteMxMapper.updateProcessRouteMxGs(sql.toString());
    }

    public void updateProcessRouteMxZJD(String sql) {
        dgMomFgmProcessRouteMxMapper.updateProcessRouteMxGs(sql);
    }
}
