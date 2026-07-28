package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmFileSummary;
import com.yuejun.dgwebservice.bean.DgMomFgmFileSummaryTemp;
import com.yuejun.dgwebservice.bean.DgMomFgmProceFlowCardTemp;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessFlowCard;
import com.yuejun.domain.mapper.DgMomFgmProceFlowCardTempMapper;
import com.yuejun.domain.service.DgMomFgmProceFlowCardTempService;
import com.yuejun.domain.service.DgMomFgmProcessFlowCardService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import static com.yuejun.util.StringUtilPlus.trim;

/**
 * @author fgm
 * @create 2023-06-10 12:46
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmProceFlowCardTempServiceImpl extends ServiceImpl<DgMomFgmProceFlowCardTempMapper, DgMomFgmProceFlowCardTemp> implements DgMomFgmProceFlowCardTempService {

    @Autowired
    private DgMomFgmProceFlowCardTempMapper dgMomFgmProceFlowCardTempMapper;

    @Autowired
    private DgMomFgmProcessFlowCardService dgMomFgmProcessFlowCardService;


    /**
     * 工艺流程卡临时数据转正式表；
     */
    @Override
    public void tempRouteFlowToRouteFlow(String drawing) {

        //drawing = "201N2412MX";
        //sql.append(" and SSBJDH IN ( '197N2415MX/厂内生产', '185N2415MX/厂内生产' ) ");

        //查询未转化的工艺流程卡临时表；
        StringBuilder sql = new StringBuilder(" SELECT * FROM (   " +
                "   SELECT SSBJBB AS CAPPREVISION,SSBJGUID,SSLJGUID,LJBM,WJMC FROM DGMOMPTDGFGMPROCEFLOWCARDLS    " +
                "   WHERE ISZL = 1 " +
                "   AND ISDELETE = 0   ");
                if(drawing != null && !drawing.equals("")){
                    sql.append(" and SSBJDH IN ('"+drawing+"/厂内生产')");
                }
                sql.append(
                "   and SSBJGUID in ( " +
                " SELECT  " +
                "  SSBJGUID   " +
                " FROM  " +
                "  CAPP_COMPONENTS_LIST_IF_TEMP com   " +
                " WHERE  " +
                "  com.SEQ_NO = '0'   " +
                " ) "+
                "   GROUP BY SSBJBB,SSBJGUID,SSLJGUID,LJBM,WJMC    " +
                "   ) aa WHERE ROWNUM <= 5000 ");
        List<DgMomFgmProceFlowCardTemp> dgMomFgmProceFlowCardTempList = dgMomFgmProceFlowCardTempMapper.findProceFlowCardTempListWZL(sql.toString());
        if(!dgMomFgmProceFlowCardTempList.isEmpty()){
            List<DgMomFgmProcessFlowCard> dgMomFgmProcessFowCardList = new ArrayList<>();
            //0代表已整理数据
            int iszl = 0;
            List<String> ids_temp = new ArrayList<>();
            //一次处理一个文件号；
            for (DgMomFgmProceFlowCardTemp dgMomFgmProceFlowCardTemp : dgMomFgmProceFlowCardTempList) {
                //封装查询条件
                StringBuilder sql111 = new StringBuilder(" SELECT    " +
                        "  mm.*,NVL( xh, 0 ) as XH1,NVL( JLXH, 0 ) as JLXH1    " +
                        " FROM    " +
                        "    DGMOMPTDGFGMPROCEFLOWCARDLS  mm    " +
                        " WHERE    " +
                        "    SSBJGUID = '"+dgMomFgmProceFlowCardTemp.getSSBJGUID()+"'");

                        if(dgMomFgmProceFlowCardTemp.getSSLJGUID() != null){
                            sql111.append(" AND SSLJGUID = '"+dgMomFgmProceFlowCardTemp.getSSLJGUID()+"'");
                        }

                        sql111.append(" AND WJMC = '"+dgMomFgmProceFlowCardTemp.getWJMC()+"'     " +
                                "    AND ISZL = 1     " +
                                "    AND ISDELETE = 0     " +
                                " ORDER BY    " +
                                "    TO_NUMBER( NVL( JLXH, 0 ), '99999999' ),    " +
                                "    TO_NUMBER( NVL( XH, 0 ), '99999999' ) ");
                List<DgMomFgmProceFlowCardTemp> dgMomFgmProceFlowCardTemps = dgMomFgmProceFlowCardTempMapper.findProceFlowCardTempListWZL(sql111.toString());
                if(dgMomFgmProceFlowCardTemps == null || dgMomFgmProceFlowCardTemps.size() == 0){
                    continue;
                }
                for (int i = 0; i < dgMomFgmProceFlowCardTemps.size();i++) {
                    if(i==0){
                        //跳过
                        continue;
                    }else{
                        if(dgMomFgmProceFlowCardTemps.get(i).getXH1().equals("0")){
                            dgMomFgmProceFlowCardTemps.get(i).setXH1(dgMomFgmProceFlowCardTemps.get(i-1).getXH1());
                        }
                    }
                }
                //String gids = dgMomFgmProceFlowCardTemps.stream().map(DgMomFgmProceFlowCardTemp::getID).collect((Collectors.joining(",")));
                //数据更新；
                //更新数据整理状态；
                List<String> gids = dgMomFgmProceFlowCardTemps.stream().map(DgMomFgmProceFlowCardTemp::getID).collect(Collectors.toList());
                for (String gid : gids) {
                    ids_temp.add(gid);
                }

                if(!dgMomFgmProceFlowCardTemps.isEmpty()){
                    //工艺路线数据清洗；
                    //根据序号分组；
                    Map<String, List<DgMomFgmProceFlowCardTemp>> collect = dgMomFgmProceFlowCardTemps.stream().collect(Collectors.groupingBy(DgMomFgmProceFlowCardTemp::getXH1));
                    //循环Map
                    for (String s : collect.keySet()) {
                        List<DgMomFgmProceFlowCardTemp> dgMomFgmProceFlowCardTempsListXH = collect.get(s);
                        if(dgMomFgmProceFlowCardTempsListXH.size()==0){
                           //假如只有1条数据就不用处理
                            DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard = new DgMomFgmProcessFlowCard();
                            BeanUtils.copyProperties(dgMomFgmProceFlowCardTempsListXH.get(0),dgMomFgmProcessFlowCard);
                            dgMomFgmProcessFowCardList.add(dgMomFgmProcessFlowCard);
                        }else{
                            DgMomFgmProceFlowCardTemp dgMomFgmProceFlowCardTemp1 = dgMomFgmProceFlowCardTempsListXH.get(0);
                            String gxnr = "";
                            for (DgMomFgmProceFlowCardTemp momFgmProceFlowCardTemp : dgMomFgmProceFlowCardTempsListXH) {
                                if(momFgmProceFlowCardTemp.getGXNR()!= null && !momFgmProceFlowCardTemp.getGXNR().equals("")){
                                    gxnr+=momFgmProceFlowCardTemp.getGXNR()+"";
                                }
                            }
                            DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard = new DgMomFgmProcessFlowCard();
                            BeanUtils.copyProperties(dgMomFgmProceFlowCardTemp1,dgMomFgmProcessFlowCard);
                            dgMomFgmProcessFlowCard.setISACTIVE(0.0);
                            dgMomFgmProcessFlowCard.setISDELETE(0.0);

                            if(dgMomFgmProcessFlowCard.getGXNR() != null && !dgMomFgmProcessFlowCard.getGXNR().equals("")){
                                String gxnr1 = dgMomFgmProcessFlowCard.getGXNR();
                                if(gxnr1.replaceAll(" ","").length() > 3800){
                                    dgMomFgmProcessFlowCard.setGXNR(gxnr1.replaceAll(" ","").substring(0,3700));
                                }else{
                                    dgMomFgmProcessFlowCard.setGXNR(gxnr1.replaceAll(" ",""));
                                }
                            }
                            dgMomFgmProcessFowCardList.add(dgMomFgmProcessFlowCard);
                        }
                    }

                }
            }

            if(ids_temp != null && ids_temp.size() > 0){
                List<String> ids_temp_temp = new ArrayList<>();
                for (String s : ids_temp) {
                    ids_temp_temp.add(s);
                    if(ids_temp_temp.size() >= 1000){
                        dgMomFgmProceFlowCardTempMapper.batchUpdateZlStatue(iszl,
                                StringUtilPlus.conversionDataForIn(ids_temp_temp.stream().collect(Collectors.joining(","))));
                        ids_temp_temp = new ArrayList<>();
                    }

                }
                if(ids_temp_temp.size() >= 1){
                    dgMomFgmProceFlowCardTempMapper.batchUpdateZlStatue(iszl,
                            StringUtilPlus.conversionDataForIn(ids_temp_temp.stream().collect(Collectors.joining(","))));
                }
            }

            if(dgMomFgmProcessFowCardList != null && dgMomFgmProcessFowCardList.size() > 0){
                List<String> collect = dgMomFgmProcessFowCardList.stream().map(DgMomFgmProcessFlowCard::getID).collect(Collectors.toList());

                Set<String> seen = new HashSet<>();
                Set<String> duplicates = new HashSet<>();
                for (String str : collect) {
                    if (!seen.add(str)) {
                        duplicates.add(str);
                    }
                }
                System.out.println("重复的字符串: " + duplicates);


                dgMomFgmProcessFlowCardService.saveBatch(dgMomFgmProcessFowCardList);
            }
        }
    }
}
