package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomPtFgmJcsjwlxh;
import com.yuejun.domain.mapper.DgMomPtFgmJcsjwlxhMapper;
import com.yuejun.domain.service.DgMomPtFgmJcsjwlxhService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomPtFgmJcsjwlxhServiceImpl extends ServiceImpl<DgMomPtFgmJcsjwlxhMapper, DgMomPtFgmJcsjwlxh> implements DgMomPtFgmJcsjwlxhService {

    @Autowired
    private DgMomPtFgmJcsjwlxhMapper dgMomPtFgmJcsjwlxhMapper;

    private static final Logger log = LoggerFactory.getLogger(DgMomPtFgmJcsjwlxhServiceImpl.class);

    /**
     * 工序物料消耗解析。针对 102 管屏工艺路线明细（工序 S811151300），查该管屏下管圈并生成工序物料消耗记录，同时标记明细已解析。
     * 简单优化：每条明细的「已解析」标记只更新一次（原为内层循环多次更新同一条）。
     */
    @Override
    public void jxwlxh() {
        long start = System.currentTimeMillis();
        // 查询102的工艺路线明细【管屏】
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  gylxmx.ID,  " +
                "  gylxmx.MOMPROCEDURECODE,  " +
                "  gylxmx.MOMPROCEDURECONTENT,  " +
                "  bom.MOMSSBJGUID,  " +
                "  gylx.MOMCOMPONENTGID,bom.MOMLEVELCODE   " +
                " FROM  " +
                "  DGMOMPTDGFGMPROCESSROUTEMX gylxmx  " +
                "  LEFT JOIN DGMOMPTDGFGMPROCESSROUTE gylx ON gylx.ID = gylxmx.PARENTID  " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT comp ON comp.id = gylx.MOMCOMPONENTGID  " +
                "  LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = gylx.MOMBY10   " +
                " WHERE  " +
                "  gylxmx.MOMDATASTATE = 0 " +
                "  and gylxmx.momby1 is null   " +
                "  AND gylx.MOMDATASTATE = 0   " +
                "  AND bom.MOMDATASTATE = 0   " +
                "  AND comp.LJLB = '管屏'   " +
                "  AND bom.MOMSSBJGUID IN ( SELECT SSBJGUID FROM CAPP_COMPONENTS_LIST_IF_TEMP WHERE SEQ_NO = '0' AND SUBSTR( FARM, 1, 3 ) = '102' )   " +
                "  AND gylxmx.MOMPROCEDURECODE = 'S811151300'   ");
        List<DgMomPtFgmJcsjwlxh> dgMomPtFgmJcsjwlxhList = dgMomPtFgmJcsjwlxhMapper.findGyLxMx(sql.toString());
        if (dgMomPtFgmJcsjwlxhList == null || dgMomPtFgmJcsjwlxhList.isEmpty()) {
            log.info("【工序物料消耗解析】无待处理工艺路线明细");
            return;
        }
        log.info("【工序物料消耗解析】待处理工艺路线明细数={}", dgMomPtFgmJcsjwlxhList.size());

        int routeCount = 0;
        int consumeCount = 0;
        for (DgMomPtFgmJcsjwlxh dgMomPtFgmJcsjwlxh : dgMomPtFgmJcsjwlxhList) {
                List<DgMomPtFgmJcsjwlxh> dgMomPtFgmJcsjwlxhTempList = new ArrayList<>();
                String id = dgMomPtFgmJcsjwlxh.getID();
                String momssbjguid = dgMomPtFgmJcsjwlxh.getMOMSSBJGUID();
                String momlevelcode = dgMomPtFgmJcsjwlxh.getMOMLEVELCODE();
                // 查询该管屏下的管圈
                StringBuilder gqSql = new StringBuilder(" SELECT   " +
                        "   com.ID,   " +
                        "   com.COMPCODE,   " +
                        "   com.COMPNAME,   " +
                        "   com.SSBJDH,com.DRAWING,bom.MOMCOMPONENTID     " +
                        " FROM   " +
                        "   DGMOMPTDGFGMBOM bom   " +
                        "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.ID    " +
                        " WHERE   " +
                        "   bom.MOMSSBJGUID = '" + momssbjguid + "'    " +
                        "   AND bom.MOMLEVELCODE LIKE '" + momlevelcode + "____'    " +
                        "   AND com.LJLB = '管圈'  ");
                List<DgMomPtFgmJcsjwlxh> dgMomPtFgmJcsjwlxhList111 = dgMomPtFgmJcsjwlxhMapper.findComList(gqSql.toString());
                if (dgMomPtFgmJcsjwlxhList111 != null && dgMomPtFgmJcsjwlxhList111.size() > 0) {
                    for (DgMomPtFgmJcsjwlxh momPtFgmJcsjwlxh : dgMomPtFgmJcsjwlxhList111) {
                        // 封装物料消耗
                        DgMomPtFgmJcsjwlxh dgMomPtFgmJcsjwlxh_temp = new DgMomPtFgmJcsjwlxh();
                        dgMomPtFgmJcsjwlxh_temp.setID(UUID.randomUUID().toString());
                        dgMomPtFgmJcsjwlxh_temp.setMOMPROCESSROUTEDETAILID(dgMomPtFgmJcsjwlxh.getID());
                        dgMomPtFgmJcsjwlxh_temp.setMOMSINGLENUMBER("1");
                        dgMomPtFgmJcsjwlxh_temp.setMOMTOTALNUMBER(dgMomPtFgmJcsjwlxhList111.size() + "");
                        dgMomPtFgmJcsjwlxh_temp.setMOMCODE(momPtFgmJcsjwlxh.getCOMPCODE());
                        dgMomPtFgmJcsjwlxh_temp.setMOMCOMPONENTDRAWINGNO(momPtFgmJcsjwlxh.getDRAWING());
                        dgMomPtFgmJcsjwlxh_temp.setMOMPARTSDRAWINGNUMBER(momPtFgmJcsjwlxh.getSSBJDH() != null ? momPtFgmJcsjwlxh.getSSBJDH().replace("/厂内生产", "") : null);
                        dgMomPtFgmJcsjwlxh_temp.setMOMDATASTATE("0");
                        dgMomPtFgmJcsjwlxh_temp.setMOMCOMPONENTID(momPtFgmJcsjwlxh.getMOMCOMPONENTID());
                        dgMomPtFgmJcsjwlxhTempList.add(dgMomPtFgmJcsjwlxh_temp);
                    }
                    saveOrUpdateBatch(dgMomPtFgmJcsjwlxhTempList);
                    consumeCount += dgMomPtFgmJcsjwlxhTempList.size();
                    // 本条明细已解析，只更新一次（原在内层循环多次更新同一条）
                    String momby1 = "工艺路线已解析出物料消耗关系";
                    StringBuilder gySql = new StringBuilder(" UPDATE DGMOMPTDGFGMPROCESSROUTEMX " +
                            " SET MOMBY1 = '" + momby1 + "' " +
                            " WHERE ID = '" + id + "'   ");
                    dgMomPtFgmJcsjwlxhMapper.updateProcessRouteMxById(gySql.toString());
                    routeCount++;
                }
            }
        log.info("【工序物料消耗解析】完成: 更新工艺路线明细数={}, 写入物料消耗记录数={}, 耗时={}ms", routeCount, consumeCount, System.currentTimeMillis() - start);
        }



}
