package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomPipeProcessTempMapper;
import com.yuejun.domain.service.DgMomPipeProcessCardService;
import com.yuejun.domain.service.DgMomPipeProcessTempService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomPipeProcessTempServiceImpl extends ServiceImpl<DgMomPipeProcessTempMapper, DgMomPipeProcessTemp> implements DgMomPipeProcessTempService {

    @Autowired
    private DgMomPipeProcessTempMapper dgMomPipeProcessTempMapper;

    @Autowired
    private DgMomPipeProcessCardService dgMomPipeProcessCardService;


    /**
     * 管子工艺流程卡
     * 处理数据合并问题；
     */
    @Override
    public void toPipeProcessTempToPipeProcess(String drawing) {
        //查询未转化的管子工艺流程卡临时表；
        StringBuilder sql = new StringBuilder(" SELECT *  FROM " +
                "  ( SELECT CAPPREVISION, SSBJGUID, WJMC FROM DGMOMPTDGMOMPIPEPROCESSTEMP WHERE ISDELETE = 0 AND UDA10 IS NULL " +
                "  and SSBJGUID IN (" +
                " SELECT   " +
                "   SSBJGUID    " +
                " FROM   " +
                "   CAPP_COMPONENTS_LIST_IF_TEMP com    " +
                " WHERE   " +
                "   com.SEQ_NO = '0'    ");

        if(drawing != null && !drawing.equals("")){
            sql.append(" AND com.DRAWING IN ('"+drawing+"') ");
        }
        sql.append(")");
        sql.append("GROUP BY CAPPREVISION, SSBJGUID, WJMC ) aa  " +
                    "  WHERE ROWNUM <= 1000 ");
        List<DgMomPipeProcessTemp> pipeProcessTempTempList = dgMomPipeProcessTempMapper.findPipeProcessTempList(sql.toString());
        if(!pipeProcessTempTempList.isEmpty()){
            //一次处理一个文件号；
            for (DgMomPipeProcessTemp dgMomPipeProcessTemp : pipeProcessTempTempList) {
                //封装查询条件
                StringBuilder sql111 = new StringBuilder(" SELECT  " +
                        "   mm.*,  " +
                        "   NVL( xh, 0 ) AS XH1,  " +
                        "   NVL( JLXH, 0 ) AS JLXH1   " +
                        " FROM  " +
                        "   DGMOMPTDGMOMPIPEPROCESSTEMP mm   " +
                        " WHERE  " +
                        "   CAPPREVISION = '"+dgMomPipeProcessTemp.getCAPPREVISION()+"'   " +
                        "   AND SSBJGUID = '"+dgMomPipeProcessTemp.getSSBJGUID()+"'   " +
                        "   AND WJMC = '"+dgMomPipeProcessTemp.getWJMC()+"'   " +
                        "   AND ISDELETE = 0 "+
                        " ORDER BY  " +
                        "   TO_NUMBER( NVL( JLXH, 0 ), '9999' ),  " +
                        "   TO_NUMBER( NVL( XH, 0 ), '9999' ) ");
                List<DgMomPipeProcessTemp> pipeProcessTempTempLists = dgMomPipeProcessTempMapper.findPipeProcessTempList(sql111.toString());
                if(pipeProcessTempTempLists == null || pipeProcessTempTempLists.size() == 0){
                    continue;
                }
                for (int i = 0; i < pipeProcessTempTempLists.size();i++) {
                    if(i==0){
                        //跳过
                        continue;
                    }else{
                        if(pipeProcessTempTempLists.get(i).getXH1().equals("0")){
                            pipeProcessTempTempLists.get(i).setXH1(pipeProcessTempTempLists.get(i-1).getXH1());
                        }
                    }
                }
                String gids = pipeProcessTempTempLists.stream().map(DgMomPipeProcessTemp::getID).collect((Collectors.joining(",")));
                //数据更新；
                String uda10 = "数据已整理!!!";
                //更新数据整理状态；
                dgMomPipeProcessTempMapper.batchUpdateZlStatue(uda10, StringUtilPlus.conversionDataForIn(gids));
                List<DgMomPipeProcessCard> dgMomPipeProcessCardList = new ArrayList<>();
                if(!pipeProcessTempTempLists.isEmpty()){
                    //工艺路线数据清洗；
                    //根据序号分组；
                    Map<String, List<DgMomPipeProcessTemp>> collect = pipeProcessTempTempLists.stream().collect(Collectors.groupingBy(DgMomPipeProcessTemp::getXH1));
                    //循环Map
                    for (String s : collect.keySet()) {
                        List<DgMomPipeProcessTemp> dgMomPipeProcessTempListXH = collect.get(s);
                        if(dgMomPipeProcessTempListXH.size()==0){
                            //假如只有1条数据就不用处理
                            DgMomPipeProcessCard dgMomPipeProcessCard = new DgMomPipeProcessCard();

                            dgMomPipeProcessCard.setID(UUID.randomUUID().toString());

                            BeanUtils.copyProperties(dgMomPipeProcessTempListXH.get(0),dgMomPipeProcessCard);
                            dgMomPipeProcessCardList.add(dgMomPipeProcessCard);
                        }else{
                            DgMomPipeProcessTemp dgMomPipeProcessTemp1 = dgMomPipeProcessTempListXH.get(0);
                            String gxmc = "";
                            for (DgMomPipeProcessTemp dgmompipeprocesstemp : dgMomPipeProcessTempListXH) {
                                if(dgmompipeprocesstemp.getGXMC() != null && !dgmompipeprocesstemp.getGXMC().equals("")){
                                    gxmc += dgmompipeprocesstemp.getGXMC()+"\r ";
                                }

                            }
                            dgMomPipeProcessTemp1.setGXMC(gxmc);
                            DgMomPipeProcessCard dgMomPipeProcessCard = new DgMomPipeProcessCard();
                            BeanUtils.copyProperties(dgMomPipeProcessTemp1,dgMomPipeProcessCard);


                            dgMomPipeProcessCard.setID(UUID.randomUUID().toString());


                            dgMomPipeProcessCardList.add(dgMomPipeProcessCard);
                        }
                    }
                    dgMomPipeProcessCardService.saveBatch(dgMomPipeProcessCardList);
                }
            }
        }
    }

    @Override
    public void syncPipeCraftCard(List<DgMomPipeProcessTemp> allData) {
        List<DgMomPipeProcessTemp> pipeProcessDataList = new ArrayList<>();
        //判断管子工艺流程卡是否存在
        for (DgMomPipeProcessTemp pipeprocessdata : allData) {
            pipeprocessdata.setID(UUID.randomUUID().toString());
            pipeprocessdata.setCREATEDATE(new Date());
            pipeprocessdata.setCREATEID("CAPP");
            pipeprocessdata.setISDELETE(0);
            String ssbjguid = pipeprocessdata.getSSBJGUID();
            String capprevision = pipeprocessdata.getCAPPREVISION();
            Map<String, Object> column_map = new HashMap<>();
            column_map.put("SSBJGUID", ssbjguid);
            column_map.put("CAPPREVISION", capprevision);
            column_map.put("ISDELETE",0);
            List<DgMomPipeProcessTemp> pipeProcessData = dgMomPipeProcessTempMapper.selectByMap(column_map);
            if (pipeProcessData != null && pipeProcessData.size() > 0) {
                System.out.println(ssbjguid + "：部件下管子工艺流程卡已同步!");
            } else {
                pipeProcessDataList.add(pipeprocessdata);
            }
        }
        if(pipeProcessDataList.size()>0){
            //管子工艺流程卡批量保存;
            saveBatch(pipeProcessDataList);
        }
    }
}
