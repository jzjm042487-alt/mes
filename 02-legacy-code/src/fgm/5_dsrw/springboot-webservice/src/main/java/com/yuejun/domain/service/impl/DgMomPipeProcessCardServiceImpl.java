package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.yuejun.dgwebservice.bean.DgMomFgmProcessRoute;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessCard;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessData;
import com.yuejun.domain.mapper.DgMomPipeProcessCardMapper;
import com.yuejun.domain.service.DgMomFgmPLMljqdService;
import com.yuejun.domain.service.DgMomFgmProcessRouteService;
import com.yuejun.domain.service.DgMomPipeProcessCardService;
import com.yuejun.domain.service.DgMomPipeProcessDataService;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomPipeProcessCardServiceImpl extends ServiceImpl<DgMomPipeProcessCardMapper, DgMomPipeProcessCard> implements DgMomPipeProcessCardService {
    @Autowired
    private DgMomPipeProcessCardMapper dgMomPipeProcessCardMapper;

    @Autowired
    private DgMomFgmProcessRouteService dgMomFgmProcessRouteService;

    @Autowired
    private DgMomPipeProcessDataService dgMomPipeProcessDataService;


    @Autowired
    private DgMomFgmPLMljqdService dgMomFgmPLMljqdService;

    /**
     * 获取管子工艺文件号；
     */
    @Override
    public void getPipeProcessWjh() {
        //查询管子工艺数据;
        //一次处理100个部件;
        int count = 100;
        StringBuilder sql1 = new StringBuilder(" SELECT " +
                "  *  " +
                " FROM " +
                "  ( SELECT prc.SSBJGUID FROM DGMOMPTDGMOMPIPEPROCESSDATA prc WHERE prc.UDA1 IS NULL AND prc.ISDELETE = 0 " +
//                "  AND prc.SSBJGUID IN ( " +
//                "  '{0A48721B-8CCE-4E32-88A1-107365F5391B}'" +
//                " " +
//                " SELECT   " +
//                "   SSBJGUID    " +
//                " FROM   " +
//                "   CAPP_COMPONENTS_LIST_IF_TEMP com    " +
//                " WHERE   " +
//                "   com.SEQ_NO = '0'    " +
//                "   AND com.DRAWING IN (   " +
//                "      '274M2417MX',   " +
//                "      '274M2418MX',   " +
//                "      '45S2423MX',   " +
//                "      '45S2433MX',   " +
//                "      '46S2423MX',   " +
//                "      '47S1411MX',   " +
//                "      '47S1413MX',   " +
//                "      '47S1431MX',   " +
//                "      '47S1432MX',   " +
//                "      '47S1433MX',   " +
//                "      '47S1434MX',   " +
//                "      '47S146MX',   " +
//                "      '47S149MX',   " +
//                "      '47S2412MX',   " +
//                "      '47S2414MX',   " +
//                "      '47S2421MX',   " +
//                "      '47S342MX',   " +
//                "      '190N211MX',   " +
//                "      '46S215MX',   " +
//                "      '44S2122MX',   " +
//                "      '197N2415MX',   " +
//                "      '185N2415MX'    " +
//                "   )" +
//                ") " +
                "  GROUP BY prc.SSBJGUID ) a  " +
                " WHERE " +
                "  ROWNUM <= "+count+" ");
        List<DgMomPipeProcessData> dgMomPipeProcessDataList = dgMomPipeProcessDataService.findPipeProcessDate(sql1.toString());
        if(dgMomPipeProcessDataList != null && dgMomPipeProcessDataList.size() > 0){
            for (DgMomPipeProcessData dgMomPipeProcessData : dgMomPipeProcessDataList) {
                String ssbjguid = dgMomPipeProcessData.getSSBJGUID();
                //String ssbjguid = "{F38EBD36-82C4-4802-9B64-ADA77EFE2B87}";
                //查询工艺路线主表并且包含零件信息;
                StringBuilder sql = new StringBuilder(" SELECT  comp.COMPCODE,comp.COMPNAME,comp.DRAWING,comp.GYBZ,pro.ID    " +
                        " FROM   " +
                        "   DGMOMPTDGFGMPROCESSROUTE pro   " +
                        "   LEFT JOIN DGMOMPTDGFGMCOMPONENT comp ON pro.MOMCOMPONENTGID = comp.ID    " +
                        " WHERE   " +
                        "   pro.MOMDATASTATE = 0  AND comp.ISDELETE = 0    " +
                        "   AND comp.SSBJGUID = '"+ssbjguid+"'    " +
                        "   AND pro.MOMFILENUMBERS IS NULL AND comp.DRAWING IS NOT NULL    ");
                List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = dgMomFgmProcessRouteService.findProcessRouteInfo(sql.toString());

                if(dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0){
                    boolean flag = true;
                    for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                        String compcode = dgMomFgmProcessRoute.getCOMPCODE();
                        String drawing = dgMomFgmProcessRoute.getDRAWING();
                        String compname = dgMomFgmProcessRoute.getCOMPNAME();
                        String gybz = dgMomFgmProcessRoute.getGYBZ();
                        List<DgMomPipeProcessData> dgMomPipeProcessDataList111 = new ArrayList<>();
                        if(gybz != null && !gybz.equals("") && gybz.contains("按图加工坡口") ){
                            //JF2代表油包管,查询管子工艺数据
                            dgMomPipeProcessDataList111 =  dgMomPipeProcessDataService.findPipeProcessData(compcode,drawing,compname,"F2",ssbjguid);
                        }else{
                            dgMomPipeProcessDataList111 =  dgMomPipeProcessDataService.findPipeProcessData(compcode,drawing,compname,"F1",ssbjguid);
                        }
                        if(dgMomPipeProcessDataList111 != null && dgMomPipeProcessDataList111.size() > 0){
                            flag = false;
                            String wjh = "";
                            for (DgMomPipeProcessData dgMomPipeProcessData111 : dgMomPipeProcessDataList111) {
                                String dxgybm = dgMomPipeProcessData111.getDXGYBM();
                                wjh += dxgybm.split("-")[0]+"-"+dxgybm.split("-")[1]+"@"+dgMomPipeProcessData111.getCJ()+",";
                            }
                            wjh = wjh.substring(0,wjh.length()-1);
                            dgMomFgmProcessRoute.setMOMFILENUMBERS(wjh);
                            //修改数据；
                            dgMomFgmProcessRouteService.updateFileNumbers(dgMomFgmProcessRoute);
                        }
                    }
                    //如果匹配到了，数据不再二次匹配;
                    //更新部件信息；
                    if(!flag){
                        String UDA1 = "文件号已同步！！！";
                        dgMomPipeProcessDataService.updatePipeProcessData(UDA1,ssbjguid);
                    }
                }
            }
        }
    }

    @Override
    public List<DgMomPipeProcessCard> findProcessRouteCardGzList(String processIDs) {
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
                "  DGMOMPTDGMOMPIPEPROCESSCARD card   " +
                "WHERE  " +
                "  card.ID IN ("+ StringUtilPlus.conversionDataForIn(processIDs)+") ");
        return dgMomPipeProcessCardMapper.findProcessRouteCardGzList(sql.toString());
    }

    @Override
    public List<DgMomPipeProcessCard> findProcessRouteCardGzList222(String processIDs) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    card.ID,    " +
                "    card.DJGS,    " +
                "    card.DJGS AS HJGS     " +
                " FROM    " +
                "    DGMOMPTDGMOMPIPEPROCESSCARD card     " +
                " WHERE    " +
                "    card.ID IN ("+ StringUtilPlus.conversionDataForIn(processIDs)+") AND card.DJGS is not null ");
        return dgMomPipeProcessCardMapper.findProcessRouteCardGzList(sql.toString());
    }

    @Override
    public List<DgMomPipeProcessCard> findProcessRouteCardSbList(String processIDs) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  DISTINCT  " +
                "   SSBJGUID   " +
                " FROM  " +
                "   DGMOMPTDGFGMPROCESSCARD   " +
                " WHERE  " +
                "   ID IN ("+StringUtilPlus.conversionDataForIn(processIDs)+") ");
        return dgMomPipeProcessCardMapper.findProcessRouteCardGzList(sql.toString());
    }

    @Override
    public void ythGzGs() {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ccc.SSBJGUID,    " +
                "    ccc.PROCESSNAME GXMC,    " +
                "    MAX( ccc.PROCESSNUMBER ) AS GXBM,    " +
                "    sum( ccc.WORKLOAD ) AS GZL,    " +
                "    sum( ccc.hjgs ) AS hjgs,    " +
                "    CEIL( sum( ccc.hjgs ) / sum( ccc.WORKLOAD ) ) AS djgs     " +
                " FROM    " +
                "    (    " +
                "    SELECT    " +
                "        bbb.SSBJGUID,    " +
                "        bbb.PROCESSNAME,    " +
                "        MAX( PROCESSNUMBER ) AS PROCESSNUMBER,    " +
                "        sum( bbb.WORKLOAD ) AS WORKLOAD,    " +
                "        ( bbb.djgs * sum( bbb.WORKLOAD ) ) AS hjgs     " +
                "    FROM    " +
                "        (    " +
                "        SELECT    " +
                "            *     " +
                "        FROM    " +
                "            (    " +
                "            SELECT DISTINCT    " +
                "                GYK.ID GYKID,    " +
                "                gx.ID,    " +
                "                GY.SSBJGUID,    " +
                "                gx.PROCESSNAME,    " +
                "                gx.PROCESSNUMBER,    " +
                "                gx.SERIALNUMBER,    " +
                "                TO_NUMBER(    " +
                "                    (    " +
                "                        substr( nvl( gx.djgs, '00:00' ), 0, instr( nvl( gx.djgs, '00:00' ), ':' ) - 1 ) * 60     " +
                "                    ),    " +
                "                    9999     " +
                "                    ) + TO_NUMBER(    " +
                "                    (    " +
                "                        substr( nvl( gx.djgs, '00:00' ), instr( nvl( gx.djgs, '00:00' ), ':' ) + 1, 2 )     " +
                "                    ),    " +
                "                    9999     " +
                "                ) AS djgs,    " +
                "                gx.WORKLOAD    " +
                "            FROM    " +
                "                DGMOMPTMOMDGFGMPLMGY GY    " +
                "                LEFT JOIN DGMOMPTMOMDGFGMPLMGYK GYK ON GY.ID = GYK.PARENTID    " +
                "                LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX gx ON gx.PARENTID = GYK.id    " +
                "                LEFT JOIN DGMOMPTMOMDGFGMPLMLJQD ljqd ON ljqd.PROCESSPARTOID = GY.PARTLISTID     " +
                "            WHERE    " +
                "                GY.MOMDATASTATE = '0'     " +
                "                AND GYK.MOMDATASTATE = '0'     " +
                "                AND GY.SSBJGUID = '66S211MX-B'    " +
                "                AND gx.WORKLOAD != '0'     " +
//                "                AND ljqd.momby2 IS NULL     " +
                "            ) aaa     " +
                "        ORDER BY    " +
                "            aaa.GYKID,    " +
                "            TO_NUMBER( aaa.SERIALNUMBER, 9999 )     " +
                "        ) bbb     " +
                "    GROUP BY    " +
                "        bbb.SSBJGUID,    " +
                "        bbb.PROCESSNAME,    " +
                "        bbb.djgs     " +
                "    ) ccc     " +
                "GROUP BY    " +
                "    ccc.SSBJGUID,    " +
                "    ccc.PROCESSNAME  ");
        List<DgMomPipeProcessCard> pipeProcessDate = dgMomPipeProcessCardMapper.findPipeProcessDate(sql.toString());
        if(pipeProcessDate != null && pipeProcessDate.size() > 0){
            for (DgMomPipeProcessCard dgMomPipeProcessCard : pipeProcessDate) {
                dgMomPipeProcessCard.setID(UUID.randomUUID().toString());
                //把分钟转换成小时，分钟；
                if(dgMomPipeProcessCard.getDJGS().equals("0")){
                    dgMomPipeProcessCard.setDJGS("00:00");
                }else{
                    int xs = (int)Math.floor(Integer.parseInt(dgMomPipeProcessCard.getDJGS()) / 60);
                    int fz = Integer.parseInt(dgMomPipeProcessCard.getDJGS()) % 60;
                    dgMomPipeProcessCard.setDJGS(xs+":"+fz);
                }

                //把分钟转换成小时，分钟；
                if(dgMomPipeProcessCard.getHJGS().equals("0")){
                    dgMomPipeProcessCard.setHJGS("00:00");
                }else{
                    int xs = (int)Math.floor(Integer.parseInt(dgMomPipeProcessCard.getHJGS()) / 60);
                    int fz = Integer.parseInt(dgMomPipeProcessCard.getHJGS()) % 60;
                    dgMomPipeProcessCard.setHJGS(xs+":"+fz);
                }

            }
        }
        saveBatch(pipeProcessDate);
        //更新数据；
        dgMomFgmPLMljqdService.updateGsClStatue(pipeProcessDate.get(0).getSSBJGUID());
    }


}
