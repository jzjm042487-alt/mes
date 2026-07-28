package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.RouteFlowJKMapper;
import com.yuejun.domain.service.CraftFlowCartService;
import com.yuejun.domain.service.DgMomFgmProceFlowCardTempService;
import com.yuejun.domain.service.RouteFlowJKService;
import com.yuejun.util.PageSqlUtil;
import com.yuejun.util.PageUtil;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author fgm
 * @create 2023-06-10 11:17
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class RouteFlowJKServiceImpl extends ServiceImpl<RouteFlowJKMapper, RouteFlowJK> implements RouteFlowJKService {

    @Autowired
    private RouteFlowJKMapper routeFlowJKMapper;

    @Autowired
    private DgMomFgmProceFlowCardTempService dgMomFgmProceFlowCardTempService;


    @Autowired
    private CraftFlowCartService craftFlowCartService;


    /**
     * 抽取工艺流程卡数据
     */
    @Override
    public void extractRouteFlow(String drawing) {

        //每次抽取1000条数据；总数：10000000
        int limitCount = 900;
        //计划循环次数
        int cycleNumber = 200;
        // 分页参数
        for (int i = 1; i <= cycleNumber; i++) {
            int startPage = 1;
            // 分页类
            PageUtil page = new PageUtil();
            page.setCurrentPage(startPage);
            page.setPageSize(limitCount);
            StringBuilder sql = new StringBuilder(" SELECT " +
                    "  * " +
                    " FROM " +
                    " MOM_ROUTE_FLOW_IF_JK WHERE IS_ACTIVE  = 0   ");

            if(StringUtilPlus.isNotEmpty(drawing)){
                sql.append(" and ssbjdh like '"+drawing+"%' ");
            }


//            sql.append(" AND SSBJGUID IN (SELECT " +
//                "  SSBJGUID " +
//                " FROM " +
//                "  CAPP_COMPONENTS_LIST_IF_TEMP  " +
//                " WHERE " +
//                "  DRAWING IN ( " +
////                "    '279M1413MX', " +
////                "    '279M146MX', " +
////                "    '279M2412MX', " +
////                "    '244M2412MX', " +
////                "    '270M1412MX', " +
////                "    '197N2412MX', " +
////                "    '143N2412MX', " +
////                "    '46S2433MX', " +
////                "    '197N2415MX', " +
////                "    '185N2415MX', " +
////                "    'TGS14002MX', " +
////                "    '197N342MX', " +
////                "    '185N342MX', " +
////                "    '279M342MX', " +
////                "    '273M34MX',  " +
////                "    '279M341MX', "+
////                "    '243M341MX',"+
//                "    '99K166MX' "+
//                "  )  " +
//                "  AND SEQ_NO = '0')  ");
            sql.append(" ORDER BY CREATE_DATE DESC ");
            StringBuilder pageSqlByOracle = PageSqlUtil.getPageSqlByOracle(page, sql.toString());
            System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
            System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
            System.out.println("第"+i+"页SQL======="+pageSqlByOracle.toString());
            List<CraftFlowCart> routeFlowJKList = craftFlowCartService.findRouteFlowJKList(pageSqlByOracle.toString());
            if(routeFlowJKList!=null && routeFlowJKList.size()>0){
                List<DgMomFgmProceFlowCardTemp> dgMomFgmProceFlowCardTempList = new ArrayList<>();
                //字段转化
                ToColumn(routeFlowJKList,dgMomFgmProceFlowCardTempList);
                //批量插入数据库
                dgMomFgmProceFlowCardTempService.saveBatch(dgMomFgmProceFlowCardTempList);

                List<CraftFlowCart> routeFlowJKList111 = new ArrayList<>();
                for (CraftFlowCart craftFlowCart : routeFlowJKList) {
                    CraftFlowCart craftflowcart111 = new CraftFlowCart();
                    craftflowcart111.setISACTIVE(craftFlowCart.getISACTIVE());
                    craftflowcart111.setGID(craftFlowCart.getGID());
                    routeFlowJKList111.add(craftflowcart111);
                }

                craftFlowCartService.saveOrUpdateBatch(routeFlowJKList111);

            }else{
                break;
            }
        }


    }

    /**
     * 一体化平台工艺路线信息同步
     */
    @Override
    public void batchSaveYTHGyData(List<DgMomFgmPLMgykmx> dgMomFgmPLMgykmxList) {


        List<CraftFlowCart> craftFlowCartList = new ArrayList<>();
        for (DgMomFgmPLMgykmx dgMomFgmPLMgykmx : dgMomFgmPLMgykmxList) {
            CraftFlowCart craftFlowCart = new  CraftFlowCart();

            craftFlowCart.setGID(UUID.randomUUID().toString());
            //部件GUID
            craftFlowCart.setBJGUID(dgMomFgmPLMgykmx.getMOMBY2());

            //CAPP工艺文件GUID
            //craftFlowCart.setFILEGUID();
            //CAPP工艺文件ID
            //craftFlowCart.setFILEID();
            //CAPP工艺文件代号
            //craftFlowCart.setCODE();
            //CAPP工艺文件版本
            //craftFlowCart.setCAPPREVISION();
            //所属零件GUID
            //craftFlowCart.setSSLJGUID();
            //所属零件代号
            //craftFlowCart.setSSLJDH();
            //所属零件版本
            //craftFlowCart.setSSLJBB();

            //所属部件GUID
            craftFlowCart.setSSBJGUID(dgMomFgmPLMgykmx.getSSBJGUID());
            //所属部件代号
            craftFlowCart.setSSBJDH(dgMomFgmPLMgykmx.getSSBJDH()+"/厂内生产");
            //所属部件版本
            craftFlowCart.setSSBJBB(dgMomFgmPLMgykmx.getSSBJBB());
            //创建人
            craftFlowCart.setCREATE_ID("一体化平台");
            //创建时间
            craftFlowCart.setCREATE_DATE(new Date());
            //文件名称
            craftFlowCart.setWJMC(dgMomFgmPLMgykmx.getWJH());  //工艺卡ID
            //零件图号
            //craftFlowCart.setLJTH();
            //零件编码
            //craftFlowCart.setLJBM();
            //零件名称
            //craftFlowCart.setLJMC();
            //版本
            //craftFlowCart.setBB();
            //修订号
            //craftFlowCart.setXDH();
            //件号
            //craftFlowCart.setJH();
            String serialnumber = dgMomFgmPLMgykmx.getSERIALNUMBER();
            //System.out.println("==============="+serialnumber);
            if(serialnumber.contains(".")){
                //序号

                craftFlowCart.setXH(serialnumber.split("\\.")[0]);
            }else{
                //序号
                craftFlowCart.setXH(serialnumber);
            }

            //工序编码
            craftFlowCart.setGXBM(dgMomFgmPLMgykmx.getPROCESSNUMBER());

            //工序名称
            craftFlowCart.setGXMC(dgMomFgmPLMgykmx.getPROCESSNAME());

            //工序编码处理
            if(StringUtilPlus.isNotEmpty(dgMomFgmPLMgykmx.getPROCESSNUMBER())
                    && StringUtilPlus.isNotEmpty(dgMomFgmPLMgykmx.getPROCESSNAME())){
                if(dgMomFgmPLMgykmx.getPROCESSNAME().contains(dgMomFgmPLMgykmx.getPROCESSNUMBER())){
                    String replace = dgMomFgmPLMgykmx.getPROCESSNAME().replace(dgMomFgmPLMgykmx.getPROCESSNUMBER(), "");
                    String replace1 = replace.replace("[]", "");
                    craftFlowCart.setGXMC(replace1);
                }
            }

            //工序内容
            craftFlowCart.setGXNR(dgMomFgmPLMgykmx.getPROCESSCONTENT());
            //设备
            craftFlowCart.setSB(dgMomFgmPLMgykmx.getEQUIPMENT());
            //工种
            craftFlowCart.setGZ(dgMomFgmPLMgykmx.getWORKTYPE());
            //工装图号
            craftFlowCart.setGZTH(dgMomFgmPLMgykmx.getTOOLCADCODE());
            //控制点1
            craftFlowCart.setKZD1(dgMomFgmPLMgykmx.getCONTROLPOINT());
            //控制点2
            //craftFlowCart.setKZD2();
            //控制点3
            //craftFlowCart.setKZD3();
            //单件工时
            craftFlowCart.setDJGS(dgMomFgmPLMgykmx.getDJGS());
            //合计工时
            craftFlowCart.setHJGS(dgMomFgmPLMgykmx.getHJGS());
            //准结工时
            craftFlowCart.setZJGS(dgMomFgmPLMgykmx.getZJGS());
            //下料尺寸
            //craftFlowCart.setXLCC();
            //记录序号
            craftFlowCart.setJLXH("1");
            //车间
            craftFlowCart.setCJ(dgMomFgmPLMgykmx.getWORKSPACE());
            //数量
            //craftFlowCart.setSL();
            //材料牌号
            //craftFlowCart.setCLPH();
            //材料规格
            //craftFlowCart.setCLGG();
            //部件名称
            //craftFlowCart.setBJMC();
            //支撑文件及焊材
            craftFlowCart.setZCMJ(dgMomFgmPLMgykmx.getFILENO());
            craftFlowCart.setISACTIVE(0);

            craftFlowCart.setSDDJ(dgMomFgmPLMgykmx.getSDDJ());
            craftFlowCart.setSDHJ(dgMomFgmPLMgykmx.getSDHJ());
            craftFlowCart.setSDZJ(dgMomFgmPLMgykmx.getSDZJ());

            craftFlowCart.setCARDNAME(dgMomFgmPLMgykmx.getCARDNAME());
            craftFlowCart.setYTHGXXH(dgMomFgmPLMgykmx.getYTHGXXH());
            craftFlowCart.setCONTROLQAQC(dgMomFgmPLMgykmx.getCONTROLQAQC());

            craftFlowCartList.add(craftFlowCart);
        }
        //批量保存工艺流程卡信息；
        craftFlowCartService.saveBatch(craftFlowCartList);
    }

    private void ToColumn(List<CraftFlowCart> routeFlowJKList, List<DgMomFgmProceFlowCardTemp> dgMomFgmProceFlowCardTempList) {
        for (CraftFlowCart routeFlowJK : routeFlowJKList) {
            DgMomFgmProceFlowCardTemp dgMomFgmProceFlowCardTemp = new DgMomFgmProceFlowCardTemp();
            ////////////////////////////////////////////////////////////////////////////////////
            routeFlowJK.setISACTIVE(1);
            dgMomFgmProceFlowCardTemp.setBB(routeFlowJK.getBB());
            dgMomFgmProceFlowCardTemp.setMODIFYDATE(routeFlowJK.getMODIFY_DATE());
            //dgMomFgmProceFlowCardTemp.setUDA5N(routeFlowJK.getUDA5N());
            dgMomFgmProceFlowCardTemp.setSSBJGUID(routeFlowJK.getSSBJGUID());
            //dgMomFgmProceFlowCardTemp.setUDA1N(routeFlowJK.getUDA1N());
            //dgMomFgmProceFlowCardTemp.setUDA7(routeFlowJK.getUDA7());
            //dgMomFgmProceFlowCardTemp.setUDA3C(routeFlowJK.getUDA3C());
            dgMomFgmProceFlowCardTemp.setDJGS(routeFlowJK.getDJGS());
            dgMomFgmProceFlowCardTemp.setLJTH(routeFlowJK.getLJTH());
            dgMomFgmProceFlowCardTemp.setCLGG(routeFlowJK.getCLGG());
            dgMomFgmProceFlowCardTemp.setCREATEDATE(routeFlowJK.getCREATE_DATE());
            //dgMomFgmProceFlowCardTemp.setDATAROLE2(routeFlowJK.getDATA_ROLE2());
            dgMomFgmProceFlowCardTemp.setGXBM(routeFlowJK.getGXBM());
            dgMomFgmProceFlowCardTemp.setISACTIVE(1);
            dgMomFgmProceFlowCardTemp.setBJMC(routeFlowJK.getBJMC());
            dgMomFgmProceFlowCardTemp.setMOMCODE(routeFlowJK.getCODE());
            dgMomFgmProceFlowCardTemp.setGXNR(routeFlowJK.getGXNR());
            //dgMomFgmProceFlowCardTemp.setUDA4(routeFlowJK.getUDA4());
            dgMomFgmProceFlowCardTemp.setLJBM(routeFlowJK.getLJBM());
            //dgMomFgmProceFlowCardTemp.setUDA3(routeFlowJK.getUDA3());
            dgMomFgmProceFlowCardTemp.setSSLJBB(routeFlowJK.getSSLJBB());
            dgMomFgmProceFlowCardTemp.setLJMC(routeFlowJK.getLJMC());
            dgMomFgmProceFlowCardTemp.setXLCC(routeFlowJK.getXLCC());
            dgMomFgmProceFlowCardTemp.setMODIFYID(routeFlowJK.getMODIFY_ID());
            dgMomFgmProceFlowCardTemp.setCREATEID(routeFlowJK.getCREATE_ID());
            //dgMomFgmProceFlowCardTemp.setDATAROLE1(routeFlowJK.getDATA_ROLE1());
            dgMomFgmProceFlowCardTemp.setBJGUID(routeFlowJK.getBJGUID());
            dgMomFgmProceFlowCardTemp.setWJMC(routeFlowJK.getWJMC());
            //dgMomFgmProceFlowCardTemp.setCPGZH(routeFlowJK.getCPGZH());
            //dgMomFgmProceFlowCardTemp.setUDA1C(routeFlowJK.getUDA1C());
            //dgMomFgmProceFlowCardTemp.setUDA10(routeFlowJK.getUDA10());
            //dgMomFgmProceFlowCardTemp.setUDA2N(routeFlowJK.getUDA2N());
            //dgMomFgmProceFlowCardTemp.setUDA5C(routeFlowJK.getUDA5C());
            dgMomFgmProceFlowCardTemp.setZCMJ(routeFlowJK.getZCMJ());
            dgMomFgmProceFlowCardTemp.setCLPH(routeFlowJK.getCLPH());
            dgMomFgmProceFlowCardTemp.setSSBJBB(routeFlowJK.getSSBJBB());
            dgMomFgmProceFlowCardTemp.setISDELETE(0);
            //dgMomFgmProceFlowCardTemp.setUDA8(routeFlowJK.getUDA8());
            dgMomFgmProceFlowCardTemp.setID(routeFlowJK.getGID());
            dgMomFgmProceFlowCardTemp.setSL(routeFlowJK.getSL());
            dgMomFgmProceFlowCardTemp.setJLXH(routeFlowJK.getJLXH());
            //dgMomFgmProceFlowCardTemp.setCPMC(routeFlowJK.getCPMC());
            dgMomFgmProceFlowCardTemp.setFILEGUID(routeFlowJK.getFILEGUID());
            //dgMomFgmProceFlowCardTemp.setUDA3N(routeFlowJK.getUDA3N());
            dgMomFgmProceFlowCardTemp.setGZTH(routeFlowJK.getGZTH());
            dgMomFgmProceFlowCardTemp.setVERSION(new Date());
            dgMomFgmProceFlowCardTemp.setJH(routeFlowJK.getJH());
            //dgMomFgmProceFlowCardTemp.setDELETED(routeFlowJK.getDELETED());
            dgMomFgmProceFlowCardTemp.setSSLJGUID(routeFlowJK.getSSLJGUID());
            //dgMomFgmProceFlowCardTemp.setUDA4N(routeFlowJK.getUDA4N());
            dgMomFgmProceFlowCardTemp.setSB(routeFlowJK.getSB());
            dgMomFgmProceFlowCardTemp.setFILEID(routeFlowJK.getFILEID());
            dgMomFgmProceFlowCardTemp.setXH(routeFlowJK.getXH());
            dgMomFgmProceFlowCardTemp.setSSBJDH(routeFlowJK.getSSBJDH());
            dgMomFgmProceFlowCardTemp.setKZD2(routeFlowJK.getKZD2());
            dgMomFgmProceFlowCardTemp.setISZL(1);
            //dgMomFgmProceFlowCardTemp.setUDA5(routeFlowJK.getUDA5());
            dgMomFgmProceFlowCardTemp.setHJGS(routeFlowJK.getHJGS());
            dgMomFgmProceFlowCardTemp.setCJ(routeFlowJK.getCJ());
            //dgMomFgmProceFlowCardTemp.setUDA6(routeFlowJK.getUDA6());
            dgMomFgmProceFlowCardTemp.setXDH(routeFlowJK.getXDH());
            dgMomFgmProceFlowCardTemp.setCAPPREVISION(routeFlowJK.getCAPPREVISION());
            //dgMomFgmProceFlowCardTemp.setUDA2C(routeFlowJK.getUDA2C());
            dgMomFgmProceFlowCardTemp.setKZD1(routeFlowJK.getKZD1());
            dgMomFgmProceFlowCardTemp.setGXMC(routeFlowJK.getGXMC());
            //dgMomFgmProceFlowCardTemp.setDATAROLE(routeFlowJK.getDATA_ROLE());
            dgMomFgmProceFlowCardTemp.setGZ(routeFlowJK.getGZ());
            dgMomFgmProceFlowCardTemp.setSSLJDH(routeFlowJK.getSSLJDH());
            //dgMomFgmProceFlowCardTemp.setUDA2(routeFlowJK.getUDA2());
            //dgMomFgmProceFlowCardTemp.setUDA4C(routeFlowJK.getUDA4C());
            dgMomFgmProceFlowCardTemp.setKZD3(routeFlowJK.getKZD3());
            //dgMomFgmProceFlowCardTemp.setUDA9(routeFlowJK.getUDA9());
            //dgMomFgmProceFlowCardTemp.setUDA1(routeFlowJK.getUDA1());
            dgMomFgmProceFlowCardTemp.setZJGS(routeFlowJK.getZJGS());

            dgMomFgmProceFlowCardTemp.setSDDJ(routeFlowJK.getSDDJ());
            dgMomFgmProceFlowCardTemp.setSDHJ(routeFlowJK.getSDHJ());
            dgMomFgmProceFlowCardTemp.setSDZJ(routeFlowJK.getSDZJ());


            dgMomFgmProceFlowCardTemp.setCARDNAME(routeFlowJK.getCARDNAME());
            dgMomFgmProceFlowCardTemp.setYTHGXXH(routeFlowJK.getYTHGXXH());
            dgMomFgmProceFlowCardTemp.setCONTROLQAQC(routeFlowJK.getCONTROLQAQC());



            ////////////////////////////////////////////////////////////////////////////////////
            dgMomFgmProceFlowCardTempList.add(dgMomFgmProceFlowCardTemp);
        }

    }
}
