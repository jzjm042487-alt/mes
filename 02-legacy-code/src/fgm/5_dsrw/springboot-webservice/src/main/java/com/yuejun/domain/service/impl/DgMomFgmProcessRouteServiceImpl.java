package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.mapper.DgMomFgmProcessFlowCardMapper;
import com.yuejun.domain.mapper.DgMomFgmProcessRouteMapper;
import com.yuejun.domain.service.*;
import com.yuejun.util.StringUtilPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author fgm
 * @create 2023-06-19 10:47
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmProcessRouteServiceImpl  extends ServiceImpl<DgMomFgmProcessRouteMapper, DgMomFgmProcessRoute> implements DgMomFgmProcessRouteService {

    @Autowired
    private DgMomFgmBomService dgMomFgmBomService;

    @Autowired
    private DgMomFgmProcessRouteMapper dgMomFgmProcessRouteMapper;

    @Autowired
    private DgMomFgmProcessRouteMxService dgMomFgmProcessRouteMxService;

    @Autowired
    private DgMomFgmProcessFlowCardService dgMomFgmProcessFlowCardService;

    @Autowired
    private DgMomFgmPLMgyService dgMomFgmPLMgyService;

    @Autowired
    private DgMomPipeProcessCardService dgMomPipeProcessCardService;

    @Autowired
    private DgMomFgmProcessRouteMxServiceImpl dgMomFgmProcessRouteMxServiceImpl;

    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;



    /**
     * 根据Bom,生成工艺路线主表
     */
    @Override
    public void toGenerateProcessRoute(String cj,String drawing) {
        //查询未转化的Bom,一次处理100个；
        int bomcount = 200;
        List<DgMomFgmBom> momBomList = dgMomFgmBomService.findBomList(bomcount,cj,drawing);
        if(momBomList != null && momBomList.size() > 0){
            List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = new ArrayList<>();
            for (DgMomFgmBom dgMomFgmBom : momBomList) {
                 toConversionColumn(dgMomFgmProcessRouteList,dgMomFgmBom);
            }
            if(dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0){
                //批量新增工艺路线主表
                saveBatch(dgMomFgmProcessRouteList);
                //批量编辑Bom状态；
                //String bomids = momBomList.stream().map(DgMomFgmBom::getMOMBOMID).collect(Collectors.joining(","));
                String momby10 = "已转化工艺路线主表";
                for (DgMomFgmBom dgMomFgmBom : momBomList) {
                    dgMomFgmBomService.updateBomState(momby10, dgMomFgmBom.getMOMBOMID());
                }
            }
        }
    }

    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers(String drawing111) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   COM.SSBJGUID,  " +
                "   PROR.ID,  " +
                "   BOM.MOMBOMID,  " +
                "   COM.ID AS GID,  " +
                "   COM.DRAWING,  " +
                "   COM.SEQNO,  " +
                "   FIL.FILENAME || '@' || fil.FARM AS FILENAME   " +
                " FROM  " +
                "   DGMOMPTDGFGMPROCESSROUTE pror  " +
                "   LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = pror.MOMBY10  " +
                "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.id  " +
                "   LEFT JOIN DGMOMPTDGFGMFILESUMMARY fil ON ( fil.SSBJGUID = com.SSBJGUID AND fil.SSBJBB = com.SSBJBB AND com.UDA2C = fil.PIECENUMBER )   " +
                " WHERE  " +
                "   pror.MOMDATASTATE = 0   " +
                "   AND bom.MOMDATASTATE = 0 " +
                "   and bom.MOMBY5 IS NULL  " +
                "   AND com.ISDELETE = 0   " +
                "   AND fil.ISDELETE = 0   " +
                "   AND pror.MOMFILENUMBERS IS NULL   " +
                "   AND bom.MOMBY9 = '0'   " +
                "   AND instr(fil.FILETYPE,'工艺流转卡') > 0 " +
                "   AND fil.PIECENUMBER IS NOT NULL   " +
                "   AND fil.FILENAME IS NOT NULL   ");
        if(!StringUtilPlus.isEmpty(drawing111)){
            sql.append("  AND com.SSBJDH = '"+drawing111+"/厂内生产' ");
        }
        sql.append(
                "   ORDER BY  " +
                "   com.SSBJGUID,  " +
                "   pror.ID,  " +
                "   bom.MOMBOMID,  " +
                "   com.id,  " +
                "   com.DRAWING,  " +
                "   com.SEQNO ");
        return dgMomFgmProcessRouteMapper.findProcessRouteNotFileNumbers(sql.toString());
    }

    @Override
    public void addFileNumberToProcessRoute(String id, String filenames) {
        dgMomFgmProcessRouteMapper.addFileNumberToProcessRoute(id,filenames);
    }


    @Override
    public void addFileNumberToProcessRoute111(String id, String filenames) {
        dgMomFgmProcessRouteMapper.addFileNumberToProcessRoute111(id,filenames);
    }
    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers1(String drawing111) {
        StringBuilder sql = new StringBuilder("  SELECT    " +
                "    PROR.ID,    " +
                "    COM.GYBZ     " +
                " FROM    " +
                "    DGMOMPTDGFGMPROCESSROUTE pror    " +
                "    LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = pror.MOMBY10    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.id     " +
                " WHERE    " +
                "    pror.MOMDATASTATE = 0     " +
                "    AND bom.MOMDATASTATE = 0     " +
                "    AND com.ISDELETE = 0     " +
                "    AND pror.MOMFILENUMBERS IS NULL     " +
                "    and bom.MOMBY5 IS NULL  " +
                "    AND bom.MOMBY9 = '2'     " +
                "    AND com.gybz LIKE '%MOM:%'  ");
         if(!StringUtilPlus.isEmpty(drawing111)){
             sql.append(" and com.SSBJDH = '"+drawing111+"/厂内生产'");
         }
        return dgMomFgmProcessRouteMapper.findProcessRouteNotFileNumbers(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers2() {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    PROR.ID,    " +
                "    BOM.MOMLEVELCODE,BOM.MOMVERSIONNUMBER     " +
                " FROM    " +
                "    DGMOMPTDGFGMPROCESSROUTE pror    " +
                "    LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = pror.MOMBY10    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.id     " +
                " WHERE    " +
                "    pror.MOMDATASTATE = 0     " +
                "    AND bom.MOMDATASTATE = 0     " +
                "    and bom.MOMBY5 IS NULL  " +
                "    AND com.ISDELETE = 0     " +
                "    AND pror.MOMFILENUMBERS IS NULL     " +
                "    AND bom.MOMBY9 = '1'     " +
                "    AND com.DRAWING = '无图' ");
//        sql.append(" and com.SSBJDH IN ('47S1411MX/厂内生产' )  ");
        return dgMomFgmProcessRouteMapper.findProcessRouteNotFileNumbers(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers3(String drawing111) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    PROR.ID,    " +
                "    COM.DRAWING,BOM.MOMLEVELCODE,BOM.MOMVERSIONNUMBER      " +
                " FROM    " +
                "    DGMOMPTDGFGMPROCESSROUTE pror    " +
                "    LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = pror.MOMBY10    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.id     " +
                " WHERE    " +
                "    pror.MOMDATASTATE = 0     " +
                "    AND bom.MOMDATASTATE = 0     " +
                "   and bom.MOMBY5 IS NULL  " +
                "    AND com.ISDELETE = 0     " +
                "    AND pror.MOMFILENUMBERS IS NULL     " +
                "    AND bom.MOMBY9 = '1'     " +
                "    AND com.DRAWING != '无图' ");
        sql.append(" AND com.SSBJDH IN (SELECT DISTINCT MOMPARTSDRAWINGNUMBER || '/厂内生产' AS MOMPARTSDRAWINGNUMBER FROM DGMOMPTDGMOMGLCLFSCGL) ");
        if(!StringUtilPlus.isEmpty(drawing111)){
            sql.append(" and com.SSBJDH = '"+drawing111+"/厂内生产'  ");
        }
        return dgMomFgmProcessRouteMapper.findProcessRouteNotFileNumbers(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers4() {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   PROR.ID,  " +
                "   str.AWJH101 AS WJH101,  " +
                "   str.WJH102,  " +
                "   str.WJH103,  " +
                "   str.WJH104,  " +
                "   str.WJH106,  " +
                "   str.WJH201   " +
                " FROM  " +
                "   DGMOMPTDGFGMPROCESSROUTE pror  " +
                "   LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = pror.MOMBY10  " +
                "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.id  " +
                "   LEFT JOIN DGMOMPTDGYJYSTANDARD str ON str.COMPCODE = com.COMPCODE   " +
                " WHERE  " +
                "   pror.MOMDATASTATE = 0   " +
                "   AND bom.MOMDATASTATE = 0   " +
                "   and bom.MOMBY5 IS NULL  " +
                "   AND com.ISDELETE = 0   " +
                "   AND pror.MOMFILENUMBERS IS NULL   " +
                "   AND bom.MOMBY9 = '2'   " +
                "   AND str.COMPCODE IS NOT NULL  ");
        sql.append(" and com.SSBJDH IN ('47S1411MX/厂内生产' )  ");
        return dgMomFgmProcessRouteMapper.findProcessRouteNotFileNumbers(sql.toString());
    }


    /**
     * 生成工艺路线明细；
     */
    @Override
    public void toGenerateProcessRouteMX(String ssbjguid,String drawing) {

        //一体化平台逻辑；
        StringBuilder sql_new = new StringBuilder(" SELECT   " +
                "   pror.ID,   " +
                "   pror.MOMVERSIONNUMBER,   " +
                "   pror.MOMFILENUMBERS,   " +
                "   pror.MOMCOMPONENTGID,   " +
                "   pror.MOMCOMPONENTID,   " +
                "   pror.MOMWORKSHOP,bom.MOMSSBJGUID,bom.MOMBY9    " +
                " FROM   " +
                "   DGMOMPTDGFGMPROCESSROUTE pror   " +
                "   LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX prormx ON (pror.ID = prormx.PARENTID  AND prormx.MOMDATASTATE = 0)   " +
                "   LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = pror.MOMBY10  "+
                " WHERE   " +
                "   pror.MOMDATASTATE = 0  " +
                "   AND bom.MOMDATASTATE = 0 " +
                "   AND pror.MOMFILENUMBERS IS NOT NULL    " +
                "   AND prormx.ID IS NULL " +
//              "   and bom.MOMSSBJGUID like '%1525270G31MX%'  " +
                "  ");
        if(!StringUtilPlus.isEmpty(drawing)){
            sql_new.append(" AND bom.MOMSSBJGUID IN ( " +
                    " SELECT SSBJGUID FROM CAPP_COMPONENTS_LIST_IF_TEMP com " +
                    " WHERE com.SEQ_NO = '0' AND com.DRAWING = '"+drawing+"' " +
                    " )  ");
        }
        if(ssbjguid != null && !ssbjguid.equals("")){
            sql_new.append(" and bom.MOMSSBJGUID = '"+ssbjguid+"' ");
        }

        //查询未生成工艺路线明细的工艺路线主表；
        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList_new = dgMomFgmProcessRouteMapper.findProcessRouteNotProcessRouteMX(sql_new.toString());
        if(dgMomFgmProcessRouteList_new != null && dgMomFgmProcessRouteList_new.size() > 0){
            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList_new) {
                List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = new ArrayList<>();
                //查询工艺流转卡信息；
                String momfilenumbers = dgMomFgmProcessRoute.getMOMFILENUMBERS();
                String[] split = momfilenumbers.split(",");
                for (String s : split) {
                    String wjh = s.split("@")[0];
                    List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCardList = new ArrayList<>();
                        /**
                         *  零件类型
                         *  0:自制件
                         *  1:借用件
                         *  2:标准件
                         */
                         //自制件件的处理逻辑;
                         dgMomFgmProcessFlowCardList =  dgMomFgmProcessFlowCardService.findProcessFlowCardList(wjh,dgMomFgmProcessRoute.getMOMSSBJGUID());

                    if(dgMomFgmProcessFlowCardList != null && dgMomFgmProcessFlowCardList.size() > 0){
                        for (DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard : dgMomFgmProcessFlowCardList) {
                            //封装工艺路线明细；
                            DgMomFgmProcessRouteMx dgMomFgmProcessRouteMx = new DgMomFgmProcessRouteMx();
                            dgMomFgmProcessRouteMx.setID(UUID.randomUUID().toString());
                            dgMomFgmProcessRouteMx.setPARENTID(dgMomFgmProcessRoute.getID());              //工艺路线主表ID
                            dgMomFgmProcessRouteMx.setMOMPROCEDURELD(dgMomFgmProcessFlowCard.getID());     //工艺流程卡ID（视图表ID）
                            dgMomFgmProcessRouteMx.setMOMPROCEDURENUMBER(Integer.parseInt(dgMomFgmProcessFlowCard.getXH()==null?"0":dgMomFgmProcessFlowCard.getXH()));  //工序序号
                            dgMomFgmProcessRouteMx.setMOMPROCEDURECODE(dgMomFgmProcessFlowCard.getGXBM()); //工序编码
                            dgMomFgmProcessRouteMx.setMOMPROCEDURENAME(dgMomFgmProcessFlowCard.getGXMC()); //工序名称
                            dgMomFgmProcessRouteMx.setMOMPROCEDURECONTENT(dgMomFgmProcessFlowCard.getGXNR()); //工序内容
                            dgMomFgmProcessRouteMx.setMOMZJMANHOUR(dgMomFgmProcessFlowCard.getZJGS());        //准结工时
                            dgMomFgmProcessRouteMx.setMOMHJMANHOUR(dgMomFgmProcessFlowCard.getHJGS());        //合计工时
                            dgMomFgmProcessRouteMx.setMOMVERSIONNUMBER(dgMomFgmProcessRoute.getMOMVERSIONNUMBER());
                            dgMomFgmProcessRouteMx.setMOMDATASTATE("0");
                            dgMomFgmProcessRouteMx.setMOMCOMPONENTID(dgMomFgmProcessRoute.getMOMCOMPONENTID());
                            dgMomFgmProcessRouteMx.setMOMCOMPONENTGID(dgMomFgmProcessRoute.getMOMCOMPONENTGID());
                            dgMomFgmProcessRouteMx.setMOMFILENUMBERS(wjh);                                  //文件号
                            dgMomFgmProcessRouteMx.setMOMQUALITYPOINT(dgMomFgmProcessFlowCard.getKZD());    //控制点
                            dgMomFgmProcessRouteMx.setMOMPROCEDWORKSHOP(dgMomFgmProcessFlowCard.getCJ());

                            dgMomFgmProcessRouteMx.setMOMDJMANHOUR(dgMomFgmProcessFlowCard.getDJGS());      //单件工时
                            dgMomFgmProcessRouteMx.setMOMGZ(dgMomFgmProcessFlowCard.getGZ());               //工种
                            dgMomFgmProcessRouteMx.setMOMGZTH(dgMomFgmProcessFlowCard.getGZTH());           //工装图号
                            dgMomFgmProcessRouteMx.setMOMSB(dgMomFgmProcessFlowCard.getSB());               //设备
                            dgMomFgmProcessRouteMx.setMOMZCWJANDHC(dgMomFgmProcessFlowCard.getZCMJ());      //支撑文件及焊材

                            dgMomFgmProcessRouteMx.setCLGG(dgMomFgmProcessFlowCard.getCLGG());     //材料规格
                            dgMomFgmProcessRouteMx.setCLPH(dgMomFgmProcessFlowCard.getCLPH());     //材料牌号
                            dgMomFgmProcessRouteMx.setCPGZH(dgMomFgmProcessFlowCard.getCPGZH());   //产品工作号
                            dgMomFgmProcessRouteMx.setCPMC(dgMomFgmProcessFlowCard.getCPMC());     //产品名称
                            dgMomFgmProcessRouteMx.setJH(dgMomFgmProcessFlowCard.getJH());         //件号
                            dgMomFgmProcessRouteMx.setXLCC(dgMomFgmProcessFlowCard.getXLCC());     //下料尺寸
                            dgMomFgmProcessRouteMx.setXDH(dgMomFgmProcessFlowCard.getXDH());       //修订号


                            dgMomFgmProcessRouteMx.setSDDJ(dgMomFgmProcessFlowCard.getSDDJ());
                            dgMomFgmProcessRouteMx.setSDHJ(dgMomFgmProcessFlowCard.getSDHJ());
                            dgMomFgmProcessRouteMx.setSDZJ(dgMomFgmProcessFlowCard.getSDZJ());


                            dgMomFgmProcessRouteMx.setCONTROLQAQC(dgMomFgmProcessFlowCard.getCONTROLQAQC());
                            dgMomFgmProcessRouteMx.setYTHGXXH(dgMomFgmProcessFlowCard.getYTHGXXH());
                            dgMomFgmProcessRouteMx.setCARDNAME(dgMomFgmProcessFlowCard.getCARDNAME());


                            dgMomFgmProcessRouteMxList.add(dgMomFgmProcessRouteMx);
                        }
                    }
                }
                if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                    //批量保存工艺路线明细
                    dgMomFgmProcessRouteMxService.saveBatch(dgMomFgmProcessRouteMxList);
                }
            }
        }


        //======================================================================================================================
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   pror.ID,   " +
                "   pror.MOMVERSIONNUMBER,   " +
                "   pror.MOMFILENUMBERS,   " +
                "   pror.MOMCOMPONENTGID,   " +
                "   pror.MOMCOMPONENTID,   " +
                "   pror.MOMWORKSHOP,bom.MOMSSBJGUID,bom.MOMBY9    " +
                " FROM   " +
                "   DGMOMPTDGFGMPROCESSROUTE pror   " +
                "   LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX prormx ON (pror.ID = prormx.PARENTID  AND prormx.MOMDATASTATE = 0 )   " +
                "   LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = pror.MOMBY10  "+
                " WHERE   " +
                "   pror.MOMDATASTATE = 0  " +
                "   AND bom.MOMDATASTATE = 0     " +
                "   AND pror.MOMFILENUMBERS IS NOT NULL    " +
                "   AND prormx.ID IS NULL  " +
                "  ");
        if(!StringUtilPlus.isEmpty(drawing)){
            sql.append(" AND bom.MOMSSBJGUID IN ( " +
                    " SELECT SSBJGUID FROM CAPP_COMPONENTS_LIST_IF_TEMP com " +
                    " WHERE com.SEQ_NO = '0' AND com.DRAWING = '"+drawing+"' " +
                    " )  ");
        }
        if(ssbjguid != null && !ssbjguid.equals("")){
            sql.append(" and bom.MOMSSBJGUID = '"+ssbjguid+"' ");
        }
        //查询未生成工艺路线明细的工艺路线主表；
        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = dgMomFgmProcessRouteMapper.findProcessRouteNotProcessRouteMX(sql.toString());
        if(dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0){
            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = new ArrayList<>();
                 //查询工艺流转卡信息；
                String momfilenumbers = dgMomFgmProcessRoute.getMOMFILENUMBERS();
                String[] split = momfilenumbers.split(",");
                for (String s : split) {
                    String wjh = s.split("@")[0];
                    List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCardList = new ArrayList<>();
                    if(wjh.contains("TGP") || wjh.contains("NC")){
                        //标件，查询最大版本的工艺流程卡，和所属部件ID无关;
                        dgMomFgmProcessFlowCardList =  dgMomFgmProcessFlowCardService.findProcessFlowCardListByWjh(wjh);
                    }else{
                        /**
                         *  零件类型
                         *  0:自制件
                         *  1:借用件
                         *  2:标准件
                         */
                        if(dgMomFgmProcessRoute.getMOMBY9() != null
                                && !dgMomFgmProcessRoute.getMOMBY9().equals("")
                                && dgMomFgmProcessRoute.getMOMBY9().equals("1")){
                                //借用件，由于借用件不知道借用部件的版本，所以在此取最大版本对应的工艺路线；
                                dgMomFgmProcessFlowCardList =  dgMomFgmProcessFlowCardService.findProcessFlowCardListByWjh(wjh);
                        }else{
                            //自制件件的处理逻辑;
                            dgMomFgmProcessFlowCardList =  dgMomFgmProcessFlowCardService.findProcessFlowCardList(wjh,dgMomFgmProcessRoute.getMOMSSBJGUID());
                        }
                    }
                    if(dgMomFgmProcessFlowCardList != null && dgMomFgmProcessFlowCardList.size() > 0){
                        for (DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard : dgMomFgmProcessFlowCardList) {
                             //封装工艺路线明细；
                            DgMomFgmProcessRouteMx dgMomFgmProcessRouteMx = new DgMomFgmProcessRouteMx();
                            dgMomFgmProcessRouteMx.setID(UUID.randomUUID().toString());
                            dgMomFgmProcessRouteMx.setPARENTID(dgMomFgmProcessRoute.getID());             //工艺路线主表ID
                            dgMomFgmProcessRouteMx.setMOMPROCEDURELD(dgMomFgmProcessFlowCard.getID());    //工艺流程卡ID（视图表ID）
                            dgMomFgmProcessRouteMx.setMOMPROCEDURENUMBER(Integer.parseInt(dgMomFgmProcessFlowCard.getXH()==null?"0":dgMomFgmProcessFlowCard.getXH()));  //工序序号
                            dgMomFgmProcessRouteMx.setMOMPROCEDURECODE(dgMomFgmProcessFlowCard.getGXBM()); //工序编码
                            dgMomFgmProcessRouteMx.setMOMPROCEDURENAME(dgMomFgmProcessFlowCard.getGXMC()); //工序名称
                            dgMomFgmProcessRouteMx.setMOMPROCEDURECONTENT(dgMomFgmProcessFlowCard.getGXNR()); //工序内容
                            dgMomFgmProcessRouteMx.setMOMZJMANHOUR(dgMomFgmProcessFlowCard.getZJGS());        //准结工时
                            dgMomFgmProcessRouteMx.setMOMHJMANHOUR(dgMomFgmProcessFlowCard.getHJGS());        //合计工时
                            dgMomFgmProcessRouteMx.setMOMVERSIONNUMBER(dgMomFgmProcessRoute.getMOMVERSIONNUMBER());
                            dgMomFgmProcessRouteMx.setMOMDATASTATE("0");
                            dgMomFgmProcessRouteMx.setMOMCOMPONENTID(dgMomFgmProcessRoute.getMOMCOMPONENTID());
                            dgMomFgmProcessRouteMx.setMOMCOMPONENTGID(dgMomFgmProcessRoute.getMOMCOMPONENTGID());
                            dgMomFgmProcessRouteMx.setMOMFILENUMBERS(wjh);                                   //文件号
                            dgMomFgmProcessRouteMx.setMOMQUALITYPOINT(dgMomFgmProcessFlowCard.getKZD());    //控制点
                            dgMomFgmProcessRouteMx.setMOMPROCEDWORKSHOP(dgMomFgmProcessFlowCard.getCJ());
                            dgMomFgmProcessRouteMxList.add(dgMomFgmProcessRouteMx);
                        }
                    }
                }
                if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                    //批量保存工艺路线明细
                    dgMomFgmProcessRouteMxService.saveBatch(dgMomFgmProcessRouteMxList);
                }
            }
        }
    }



    /**
     * 生成工艺路线明细
     * 103,管屏的工艺流程卡借用；
     */
    @Override
    public void toGenerateProcessRouteMX103(String ssbjguid,String drawing) {

        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   proce.ID,  " +
                "   proce.MOMCOMPONENTGID,  " +
                "   proce.MOMFILENUMBERS,'1' AS MOMBY9    " +
                "FROM  " +
                "   DGMOMPTDGFGMPROCESSROUTE proce  " +
                "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.ID = proce.MOMCOMPONENTGID  " +
                "   LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX mx ON (mx.PARENTID = proce.ID AND mx.MOMDATASTATE = '0')   " +
                "WHERE  " +
                "   proce.MOMFILENUMBERS IS NOT NULL   " +
                "   AND mx.ID IS NULL   " +
                "   AND proce.MOMFILENUMBERS LIKE '%MG%'   " +
                "   AND proce.MOMFILENUMBERS LIKE '%@103'   " +
                "   AND com.COMPNAME LIKE '%管屏%'   " +
                "   AND com.ISDELETE = '0'   " +
                "   AND SUBSTR( com.SSBJDH, 1, INSTR( com.SSBJDH, '/' ) - 3 ) " +
                "   != SUBSTR( proce.MOMFILENUMBERS, 1, INSTR( proce.MOMFILENUMBERS, 'MG' ) - 1 )  ");

        if(ssbjguid != null && !ssbjguid.equals("")){
            sql.append(" and com.SSBJGUID = '"+ssbjguid+"' ");
        }
        if(!StringUtilPlus.isEmpty(drawing)){
            sql.append(" and com.SSBJDH = '"+drawing+"/厂内生产' ");
        }
        //查询未生成工艺路线明细的工艺路线主表；
        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = dgMomFgmProcessRouteMapper.findProcessRouteNotProcessRouteMX(sql.toString());
        if(dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0){
            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = new ArrayList<>();
                //查询工艺流转卡信息；
                String momfilenumbers = dgMomFgmProcessRoute.getMOMFILENUMBERS();
                String[] split = momfilenumbers.split(",");
                for (String s : split) {
                    String wjh = s.split("@")[0];
                    List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCardList = new ArrayList<>();
                    if(wjh.contains("TGP") || wjh.contains("NC")){
                        //标件，查询最大版本的工艺流程卡，和所属部件ID无关;
                        dgMomFgmProcessFlowCardList =  dgMomFgmProcessFlowCardService.findProcessFlowCardListByWjh(wjh);
                    }else{
                        /**
                         *  零件类型
                         *  0:自制件
                         *  1:借用件
                         *  2:标准件
                         */
                        if(dgMomFgmProcessRoute.getMOMBY9() != null
                                && !dgMomFgmProcessRoute.getMOMBY9().equals("")
                                && dgMomFgmProcessRoute.getMOMBY9().equals("1")){
                            //借用件，由于借用件不知道借用部件的版本，所以在此取最大版本对应的工艺路线；
                            dgMomFgmProcessFlowCardList =  dgMomFgmProcessFlowCardService.findProcessFlowCardListByWjh(wjh);

                        }else{
                            //自制件件的处理逻辑;
                            dgMomFgmProcessFlowCardList =  dgMomFgmProcessFlowCardService.findProcessFlowCardList(wjh,dgMomFgmProcessRoute.getMOMSSBJGUID());
                        }
                    }
                    if(dgMomFgmProcessFlowCardList != null && dgMomFgmProcessFlowCardList.size() > 0){
                        for (DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard : dgMomFgmProcessFlowCardList) {
                            //封装工艺路线明细；
                            DgMomFgmProcessRouteMx dgMomFgmProcessRouteMx = new DgMomFgmProcessRouteMx();
                            dgMomFgmProcessRouteMx.setID(UUID.randomUUID().toString());
                            dgMomFgmProcessRouteMx.setPARENTID(dgMomFgmProcessRoute.getID());             //工艺路线主表ID
                            dgMomFgmProcessRouteMx.setMOMPROCEDURELD(dgMomFgmProcessFlowCard.getID());    //工艺流程卡ID（视图表ID）
                            dgMomFgmProcessRouteMx.setMOMPROCEDURENUMBER(Integer.parseInt(dgMomFgmProcessFlowCard.getXH()==null?"0":dgMomFgmProcessFlowCard.getXH()));  //工序序号
                            dgMomFgmProcessRouteMx.setMOMPROCEDURECODE(dgMomFgmProcessFlowCard.getGXBM()); //工序编码
                            dgMomFgmProcessRouteMx.setMOMPROCEDURENAME(dgMomFgmProcessFlowCard.getGXMC()); //工序名称
                            dgMomFgmProcessRouteMx.setMOMPROCEDURECONTENT(dgMomFgmProcessFlowCard.getGXNR()); //工序内容
                            dgMomFgmProcessRouteMx.setMOMZJMANHOUR(dgMomFgmProcessFlowCard.getZJGS());        //准结工时
                            dgMomFgmProcessRouteMx.setMOMHJMANHOUR(dgMomFgmProcessFlowCard.getHJGS());        //合计工时
                            dgMomFgmProcessRouteMx.setMOMVERSIONNUMBER(dgMomFgmProcessRoute.getMOMVERSIONNUMBER());
                            dgMomFgmProcessRouteMx.setMOMDATASTATE("0");
                            dgMomFgmProcessRouteMx.setMOMCOMPONENTID(dgMomFgmProcessRoute.getMOMCOMPONENTID());
                            dgMomFgmProcessRouteMx.setMOMCOMPONENTGID(dgMomFgmProcessRoute.getMOMCOMPONENTGID());
                            dgMomFgmProcessRouteMx.setMOMFILENUMBERS(wjh);                                   //文件号
                            dgMomFgmProcessRouteMx.setMOMQUALITYPOINT(dgMomFgmProcessFlowCard.getKZD());    //控制点
                            dgMomFgmProcessRouteMx.setMOMPROCEDWORKSHOP(dgMomFgmProcessFlowCard.getCJ());

                            dgMomFgmProcessRouteMx.setMOMDJMANHOUR(dgMomFgmProcessFlowCard.getDJGS());      //单件工时
                            dgMomFgmProcessRouteMx.setMOMGZ(dgMomFgmProcessFlowCard.getGZ());               //工种
                            dgMomFgmProcessRouteMx.setMOMGZTH(dgMomFgmProcessFlowCard.getGZTH());           //工装图号
                            dgMomFgmProcessRouteMx.setMOMSB(dgMomFgmProcessFlowCard.getSB());               //设备
                            dgMomFgmProcessRouteMx.setMOMZCWJANDHC(dgMomFgmProcessFlowCard.getZCMJ());      //支撑文件及焊材


                            dgMomFgmProcessRouteMx.setCLGG(dgMomFgmProcessFlowCard.getCLGG());     //材料规格
                            dgMomFgmProcessRouteMx.setCLPH(dgMomFgmProcessFlowCard.getCLPH());     //材料牌号
                            dgMomFgmProcessRouteMx.setCPGZH(dgMomFgmProcessFlowCard.getCPGZH());   //产品工作号
                            dgMomFgmProcessRouteMx.setCPMC(dgMomFgmProcessFlowCard.getCPMC());     //产品名称
                            dgMomFgmProcessRouteMx.setJH(dgMomFgmProcessFlowCard.getJH());         //件号
                            dgMomFgmProcessRouteMx.setXLCC(dgMomFgmProcessFlowCard.getXLCC());     //下料尺寸
                            dgMomFgmProcessRouteMx.setXDH(dgMomFgmProcessFlowCard.getXDH());       //修订号


                            dgMomFgmProcessRouteMx.setSDDJ(dgMomFgmProcessFlowCard.getSDDJ());
                            dgMomFgmProcessRouteMx.setSDHJ(dgMomFgmProcessFlowCard.getSDHJ());
                            dgMomFgmProcessRouteMx.setSDZJ(dgMomFgmProcessFlowCard.getSDZJ());


                            dgMomFgmProcessRouteMx.setCONTROLQAQC(dgMomFgmProcessFlowCard.getCONTROLQAQC());
                            dgMomFgmProcessRouteMx.setYTHGXXH(dgMomFgmProcessFlowCard.getYTHGXXH());
                            dgMomFgmProcessRouteMx.setCARDNAME(dgMomFgmProcessFlowCard.getCARDNAME());

                            dgMomFgmProcessRouteMxList.add(dgMomFgmProcessRouteMx);
                        }
                    }
                }
                if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                    //批量保存工艺路线明细
                    dgMomFgmProcessRouteMxService.saveBatch(dgMomFgmProcessRouteMxList);
                }
            }
        }
    }

    /**
     * 工时处理开始
     * @param cj
     */
    @Override
    public void clGs1(String cj,String drawing) {
        //drawing = "203N2417MX";
        //查询指定零件的工艺路线;调整工时信息；
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT  " +
                "  aaa.MOMPROCEDURELD as id,aaa.SSBJGUID   " +
                "FROM  " +
                "  (  " +
                "  SELECT  " +
                "    gylx.ID,  " +
                "    com.SSBJGUID,  " +
                "    mx.MOMPROCEDURELD   " +
                "  FROM  " +
                "    DGMOMPTDGFGMPROCESSROUTE gylx  " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON gylx.MOMCOMPONENTGID = com.ID  " +
                "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX mx ON mx.PARENTID = gylx.id   " +
                "  WHERE  " +
                "    gylx.MOMDATASTATE = '0'   " +
                "    AND com.ISDELETE = '0'   " +
                "    AND mx.MOMPROCEDURELD IS NOT NULL   " +
                "    AND (  " +
                "      (  " +
                "        ( com.COMPNAME LIKE '%减温器%' OR com.COMPNAME LIKE '%管件%' OR com.COMPNAME LIKE '%安全阀%' OR com.COMPNAME LIKE '%集箱%' )   " +
                "        AND com.MRL LIKE '%装配件%'   " +
                "      )   " +
                "      OR com.COMPNAME LIKE '%筒身%'   " +
                "      OR com.LJLB LIKE '%筒身%'   " +
                "    )   " +
                "  ) aaa   " +
                " WHERE  " +
                "  aaa.SSBJGUID IN ( ");
        if(StringUtilPlus.isEmpty(drawing)){
            sql.append("  SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE SEQNO = '0' " +
                    "     AND SUBSTR( FARM, 1, 3 ) = '101' ");
        }else{
            sql.append(" SELECT  SSBJGUID FROM DGMOMPTDGFGMCOMPONENT      " +
                    "    WHERE SEQNO = '0' AND SUBSTR( FARM, 1, 3 ) = '101'      " +
                    "    AND DRAWING LIKE '"+drawing+"%'  ");
        }
        sql.append( "   " +
                " AND UDA3N IS NULL and SSBJGUID NOT LIKE '%MX%'   and ROWNUM <= 300 ) ");
        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = dgMomFgmProcessRouteMapper.findProcessRouteNotProcessRouteMX(sql.toString());
        if(dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0){
            List cardID = new ArrayList();
            List ssbjguID = new ArrayList();
            //每次处理1000;
            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                cardID.add(dgMomFgmProcessRoute.getID());
                ssbjguID.add(dgMomFgmProcessRoute.getSSBJGUID());
                if(cardID.size() > 0 && cardID.size() == 1000){
                    //处理工时逻辑
                    //查询视图表，获取工时；
                    List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = dgMomFgmProcessRouteMxService.findProcessRouteMxList(cardID);
                    if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                        //更新数据;
                        String processIDs = dgMomFgmProcessRouteMxList.stream().map(DgMomFgmProcessRouteMx::getID).collect(Collectors.joining(","));
                        //查询普通工艺卡
                        List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCard111 = dgMomFgmProcessFlowCardService.findProcessRouteCardPTList(processIDs);
                        if(dgMomFgmProcessFlowCard111!=null && dgMomFgmProcessFlowCard111.size() > 0){
                            //更新操作；
                            dgMomFgmProcessFlowCardService.saveOrUpdateBatch(dgMomFgmProcessFlowCard111);
                            //更新工艺路线明细;
                            updateProcessRouteMxGs(dgMomFgmProcessFlowCard111);
                            //更新零件清单，标记工时已处理
                            //updateLjQd(processIDs);
                            //更新等层零件清单标注已处理工时；
                            dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                        }
                        //查询管子工艺卡
                        List<DgMomPipeProcessCard> dgMomPipeProcessCard111 = dgMomPipeProcessCardService.findProcessRouteCardGzList(processIDs);
                        if(dgMomPipeProcessCard111!=null && dgMomPipeProcessCard111.size() > 0){
                            //更新操作；
                            dgMomPipeProcessCardService.saveOrUpdateBatch(dgMomPipeProcessCard111);
                            //更新工艺路线明细;
                            updateProcessRouteMxGs(dgMomFgmProcessFlowCard111);
                            //更新零件清单，标记工时已处理
                            //updateLjQd(processIDs);
                            //更新等层零件清单标注已处理工时；
                            dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                        }
                    }
                    cardID.clear();
                    ssbjguID.clear();
                }
            }
            if(cardID != null && cardID.size() > 0){
                //处理工时逻辑
                //查询视图表，获取工时；
                List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = dgMomFgmProcessRouteMxService.findProcessRouteMxList(cardID);
                if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                    //更新数据;
                    String processIDs = dgMomFgmProcessRouteMxList.stream().map(DgMomFgmProcessRouteMx::getID).collect(Collectors.joining(","));
                    //查询普通工艺卡
                    List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCard111 = dgMomFgmProcessFlowCardService.findProcessRouteCardPTList(processIDs);
                    if(dgMomFgmProcessFlowCard111!=null && dgMomFgmProcessFlowCard111.size() > 0){
                        //更新操作；
                        dgMomFgmProcessFlowCardService.saveOrUpdateBatch(dgMomFgmProcessFlowCard111);
                        //更新工艺路线明细;
                        updateProcessRouteMxGs(dgMomFgmProcessFlowCard111);
                        //更新零件清单，标记工时已处理
                        //updateLjQd(processIDs);
                        //更新等层零件清单标注已处理工时；
                        dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                    }
                    //查询管子工艺卡
                    List<DgMomPipeProcessCard> dgMomPipeProcessCard111 = dgMomPipeProcessCardService.findProcessRouteCardGzList(processIDs);
                    if(dgMomPipeProcessCard111!=null && dgMomPipeProcessCard111.size() > 0){
                        //更新操作；
                        dgMomPipeProcessCardService.saveOrUpdateBatch(dgMomPipeProcessCard111);
                        //更新工艺路线明细;
                        updateProcessRouteMxGs(dgMomFgmProcessFlowCard111);
                        //更新零件清单，标记工时已处理
                        //updateLjQd(processIDs);
                        //更新等层零件清单标注已处理工时；
                        dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                    }
                }
            }
        }


        if(StringUtilPlus.isNotEmpty(drawing)){
            if(dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0){
                List cardID = new ArrayList();
                List ssbjguID = new ArrayList();
                for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                    cardID.add(dgMomFgmProcessRoute.getID());
                    ssbjguID.add(dgMomFgmProcessRoute.getSSBJGUID());
                }
                //根据工艺卡ID，查询工艺卡信息；判断工时是否处理；
                //查询视图表，获取工时；
                List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = dgMomFgmProcessRouteMxService.findProcessRouteMxList222(cardID);
                if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                    //工时已处理；
                    //更新零件清单标注已处理工时；
                    dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                }
            }
        }


    }

    private void updateLjQd(String processIDs) {
        //查询这些工艺卡涉及到哪些零件清单；
        List<DgMomPipeProcessCard> processCardList = dgMomPipeProcessCardService.findProcessRouteCardSbList(processIDs);
        //更新等层零件清单标注已处理工时；
        dgMomFgmComponentService.batchUpdateComponentListGSBZ(processCardList.stream().map(DgMomPipeProcessCard::getSSBJGUID).collect(Collectors.joining(",")));
    }

    private void updateProcessRouteMxGs(List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCard111) {

        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMPROCESSROUTEMX  ");
        sql.append(" SET momby2 = '工时已处理',   ");
        sql.append(" MOMDJMANHOUR = CASE ");
        for (DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard : dgMomFgmProcessFlowCard111) {
            DgMomFgmProcessRouteMx dgmomfgmprocessroutemx = new DgMomFgmProcessRouteMx();
            dgmomfgmprocessroutemx.setMOMHJMANHOUR(dgMomFgmProcessFlowCard.getHJGS());
            dgmomfgmprocessroutemx.setMOMDJMANHOUR(dgMomFgmProcessFlowCard.getDJGS());
            dgmomfgmprocessroutemx.setMOMPROCEDURELD(dgMomFgmProcessFlowCard.getID());
            String momdjmanhour = dgmomfgmprocessroutemx.getMOMDJMANHOUR();
            if(StringUtilPlus.isEmpty(momdjmanhour)){
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN null ");
            }else{
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN '"+momdjmanhour+"' ");
            }
        }
        sql.append("  END, ");



        sql.append(" MOMZJMANHOUR = CASE ");
        for (DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard : dgMomFgmProcessFlowCard111) {
            DgMomFgmProcessRouteMx dgmomfgmprocessroutemx = new DgMomFgmProcessRouteMx();
            dgmomfgmprocessroutemx.setMOMHJMANHOUR(dgMomFgmProcessFlowCard.getHJGS());
            dgmomfgmprocessroutemx.setMOMDJMANHOUR(dgMomFgmProcessFlowCard.getDJGS());
            dgmomfgmprocessroutemx.setMOMPROCEDURELD(dgMomFgmProcessFlowCard.getID());
            String momzjmanhour = dgmomfgmprocessroutemx.getMOMZJMANHOUR();
            if(StringUtilPlus.isEmpty(momzjmanhour)){
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN null ");
            }else{
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN '"+momzjmanhour+"' ");
            }
        }
        sql.append("  END, ");

        sql.append(" MOMHJMANHOUR = CASE ");
        for (DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard : dgMomFgmProcessFlowCard111) {
            DgMomFgmProcessRouteMx dgmomfgmprocessroutemx = new DgMomFgmProcessRouteMx();
            dgmomfgmprocessroutemx.setMOMHJMANHOUR(dgMomFgmProcessFlowCard.getHJGS());
            dgmomfgmprocessroutemx.setMOMDJMANHOUR(dgMomFgmProcessFlowCard.getDJGS());
            dgmomfgmprocessroutemx.setMOMPROCEDURELD(dgMomFgmProcessFlowCard.getID());
            String momhjmanhour = dgmomfgmprocessroutemx.getMOMHJMANHOUR();
            if(StringUtilPlus.isEmpty(momhjmanhour)){
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN null ");
            }else{
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN '"+momhjmanhour+"' ");
            }
        }
        sql.append("  END ");
        sql.append(" WHERE MOMPROCEDURELD IN ("+StringUtilPlus.conversionDataForIn(
                dgMomFgmProcessFlowCard111.stream().map(DgMomFgmProcessFlowCard::getID).collect(Collectors.joining(","))
        )+") ");


        //批量更新工艺路线明细;
        dgMomFgmProcessRouteMxServiceImpl.updateProcessRouteMxGs1(sql);

    }

    /**
     * 工时处理开始
     * @param cj
     */
    @Override
    public void clGs2(String cj,String drawing) {
        //drawing = "59S7111MX";
        //查询指定零件的工艺路线;调整工时信息；
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT  " +
                "  aaa.MOMPROCEDURELD as id,aaa.SSBJGUID   " +
                "FROM  " +
                "  (  " +
                "  SELECT  " +
                "    gylx.ID,  " +
                "    com.SSBJGUID,  " +
                "    mx.MOMPROCEDURELD   " +
                "  FROM  " +
                "    DGMOMPTDGFGMPROCESSROUTE gylx  " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON gylx.MOMCOMPONENTGID = com.ID  " +
                "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX mx ON mx.PARENTID = gylx.id   " +
                "  WHERE  " +
                "    gylx.MOMDATASTATE = '0'   " +
                "    AND com.ISDELETE = '0'   " +
                "    AND mx.MOMPROCEDURELD IS NOT NULL   " +
                "    AND (  " +
                "      (  " +
                "        ( com.COMPNAME LIKE '%减温器%' OR com.COMPNAME LIKE '%管件%' OR com.COMPNAME LIKE '%安全阀%' OR com.COMPNAME LIKE '%集箱%' )   " +
                "        AND com.MRL LIKE '%装配件%'   " +
                "      )   " +
                "      OR com.COMPNAME LIKE '%筒身%'   " +
                "      OR com.LJLB LIKE '%筒身%'   " +
                "    )   " +
                "  ) aaa   " +
                " WHERE  " +
                "  aaa.SSBJGUID IN ( ");
               if(StringUtilPlus.isEmpty(drawing)){
                   sql.append("  SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE SEQNO = '0' " +
                              "  AND SUBSTR( FARM, 1, 3 ) = '101' ");
               }else{
                   sql.append(" SELECT  SSBJGUID FROM DGMOMPTDGFGMCOMPONENT      " +
                           " WHERE SEQNO = '0' AND SUBSTR( FARM, 1, 3 ) = '101'      " +
                           "     AND SSBJGUID LIKE '"+drawing+"%'  ");
               }
               sql.append( "   " +
                        " AND UDA3N IS NULL and SSBJGUID LIKE '%MX%'   and ROWNUM <= 300 ) ");
        List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList = dgMomFgmProcessRouteMapper.findProcessRouteNotProcessRouteMX(sql.toString());
        if(dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0){

            List cardID = new ArrayList();
            List ssbjguID = new ArrayList();
            //每次处理1000;
            for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                cardID.add(dgMomFgmProcessRoute.getID());
                ssbjguID.add(dgMomFgmProcessRoute.getSSBJGUID());
                if(cardID.size() > 0 && cardID.size() == 1000){
                    //处理工时逻辑
                    //查询视图表，获取工时；
                    List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = dgMomFgmProcessRouteMxService.findProcessRouteMxList(cardID);
                    if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                        //更新数据;
                        String processIDs = dgMomFgmProcessRouteMxList.stream().map(DgMomFgmProcessRouteMx::getID).collect(Collectors.joining(","));
                        //查询普通工艺卡
                        List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCard111 = dgMomFgmProcessFlowCardService.findProcessRouteCardPTList111(processIDs);
                        if(dgMomFgmProcessFlowCard111!=null && dgMomFgmProcessFlowCard111.size() > 0){
                            //更新操作；
                            dgMomFgmProcessFlowCardService.saveOrUpdateBatch(dgMomFgmProcessFlowCard111);
                            //更新工艺路线明细;
                            updateProcessRouteMxGs1(dgMomFgmProcessFlowCard111);
                            //更新零件清单，标记工时已处理
                            //updateLjQd(processIDs);
                            //更新等层零件清单标注已处理工时；
                            dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                        }
                        //查询管子工艺卡
                        List<DgMomPipeProcessCard> dgMomPipeProcessCard111 = dgMomPipeProcessCardService.findProcessRouteCardGzList222(processIDs);
                        if(dgMomPipeProcessCard111!=null && dgMomPipeProcessCard111.size() > 0){
                            //更新操作；
                            dgMomPipeProcessCardService.saveOrUpdateBatch(dgMomPipeProcessCard111);
                            //更新工艺路线明细;
                            updateProcessRouteMxGs1(dgMomFgmProcessFlowCard111);
                            //更新零件清单，标记工时已处理
                            //updateLjQd(processIDs);
                            //更新等层零件清单标注已处理工时；
                            dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                        }
                    }
                    cardID.clear();
                    ssbjguID.clear();
                }
            }
            if(cardID != null && cardID.size() > 0){
                //处理工时逻辑
                //查询视图表，获取工时；
                List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = dgMomFgmProcessRouteMxService.findProcessRouteMxList(cardID);
                if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                    //更新数据;
                    String processIDs = dgMomFgmProcessRouteMxList.stream().map(DgMomFgmProcessRouteMx::getID).collect(Collectors.joining(","));
                    //查询普通工艺卡
                    List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCard111 = dgMomFgmProcessFlowCardService.findProcessRouteCardPTList111(processIDs);
                    if(dgMomFgmProcessFlowCard111!=null && dgMomFgmProcessFlowCard111.size() > 0){
                        //更新操作；
                        dgMomFgmProcessFlowCardService.saveOrUpdateBatch(dgMomFgmProcessFlowCard111);
                        //更新工艺路线明细;
                        updateProcessRouteMxGs1(dgMomFgmProcessFlowCard111);
                        //更新零件清单，标记工时已处理
                        //updateLjQd(processIDs);
                        //更新等层零件清单标注已处理工时；
                        dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                    }
                    //查询管子工艺卡
                    List<DgMomPipeProcessCard> dgMomPipeProcessCard111 = dgMomPipeProcessCardService.findProcessRouteCardGzList222(processIDs);
                    if(dgMomPipeProcessCard111!=null && dgMomPipeProcessCard111.size() > 0){
                        //更新操作；
                        dgMomPipeProcessCardService.saveOrUpdateBatch(dgMomPipeProcessCard111);
                        //更新工艺路线明细;
                        updateProcessRouteMxGs1(dgMomFgmProcessFlowCard111);
                        //更新零件清单，标记工时已处理
                        //updateLjQd(processIDs);
                        //更新等层零件清单标注已处理工时；
                        dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                    }
                }
            }
        }


        if(StringUtilPlus.isNotEmpty(drawing)){
            if(dgMomFgmProcessRouteList != null && dgMomFgmProcessRouteList.size() > 0){
                List cardID = new ArrayList();
                List ssbjguID = new ArrayList();
                for (DgMomFgmProcessRoute dgMomFgmProcessRoute : dgMomFgmProcessRouteList) {
                    cardID.add(dgMomFgmProcessRoute.getID());
                    ssbjguID.add(dgMomFgmProcessRoute.getSSBJGUID());
                }
                //根据工艺卡ID，查询工艺卡信息；判断工时是否处理；
                //查询视图表，获取工时；
                List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = dgMomFgmProcessRouteMxService.findProcessRouteMxList222(cardID);
                if(dgMomFgmProcessRouteMxList!=null && dgMomFgmProcessRouteMxList.size() > 0){
                    //工时已处理；
                    //更新零件清单标注已处理工时；
                    dgMomFgmComponentService.batchUpdateComponentListGSBZ(ssbjguID.stream().collect(Collectors.joining(",")).toString());
                }
            }
        }



    }

    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers37(String drawing111) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    PROR.ID,    " +
                "    COM.DRAWING,BOM.MOMLEVELCODE,BOM.MOMVERSIONNUMBER      " +
                " FROM    " +
                "    DGMOMPTDGFGMPROCESSROUTE pror    " +
                "    LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMBOMID = pror.MOMBY10    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bom.MOMCOMPONENTGID = com.id     " +
                " WHERE    " +
                "    pror.MOMDATASTATE = 0     " +
                "    AND bom.MOMDATASTATE = 0     " +
                "   and bom.MOMBY5 IS NULL  " +
                "    AND com.ISDELETE = 0     " +
                "    AND pror.MOMFILENUMBERS IS NULL     " +
                "    AND bom.MOMBY9 = '1'     " +
                "    AND com.DRAWING != '无图'  " +
                "    and com.DRAWING like '%.0%' " +
                "    and com.DRAWING like '%-0%' " +
                "    and com.compcode like '%MX%' " +
                "    AND SUBSTR( FARM, 1, 3 ) = '104'    ");
        if(!StringUtilPlus.isEmpty(drawing111)){
            sql.append(" and com.SSBJDH = '"+drawing111+"/厂内生产'  ");
        }
        return dgMomFgmProcessRouteMapper.findProcessRouteNotFileNumbers(sql.toString());
    }

    @Override
    public void clLsGs(String cj, String o) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   gymx.id,  " +
                "   card.djgs MOMDJMANHOUR,  " +
                "   card.HJGS MOMHJMANHOUR,  " +
                "   card.ZJGS MOMZJMANHOUR   " +
                " FROM  " +
                "   DGMOMPTDGFGMPROCESSROUTEMX gymx  " +
                "   LEFT JOIN DGMOMPTDGFGMPROCESSCARD card ON card.id = gymx.MOMPROCEDURELD   " +
                " WHERE  " +
                "   card.SSBJGUID IN ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE SEQNO = '0' AND SUBSTR( FARM, 1, 3 ) = '101' ) ");
        //and DRAWING = '55S2417MX'
        //查询要处理的工时；
        List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList = dgMomFgmProcessRouteMapper.findGyLxMxList(sql.toString());
        if(dgMomFgmProcessRouteMxList != null && dgMomFgmProcessRouteMxList.size() > 0){
            List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList_temp = new ArrayList<>();
            for (DgMomFgmProcessRouteMx dgMomFgmProcessRouteMx : dgMomFgmProcessRouteMxList) {
                dgMomFgmProcessRouteMxList_temp.add(dgMomFgmProcessRouteMx);
                if(dgMomFgmProcessRouteMxList_temp.size() >= 1000){
                    //批量更新工艺路线明细信息;
                    batchUpdateGyLxMxList(dgMomFgmProcessRouteMxList_temp);
                    dgMomFgmProcessRouteMxList_temp.clear();
                }
            }
            if(dgMomFgmProcessRouteMxList_temp.size() >= 0){
                //批量更新工艺路线明细信息;
                batchUpdateGyLxMxList(dgMomFgmProcessRouteMxList_temp);
            }
        }
    }

    @Override
    public void updateMomqualitypoint() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMPROCESSROUTEMX   " +
                " SET MOMQUALITYPOINT = UPPER( MOMQUALITYPOINT )   " +
                " WHERE  " +
                "   MOMQUALITYPOINT IS NOT NULL   " +
                "   AND LENGTH( MOMQUALITYPOINT ) = 1   " +
                "   AND REGEXP_LIKE ( MOMQUALITYPOINT, '[a-z]' ) ");
        dgMomFgmProcessRouteMxServiceImpl.updateProcessRouteMxZJD(sql.toString());
    }

    private void batchUpdateGyLxMxList(List<DgMomFgmProcessRouteMx> dgMomFgmProcessRouteMxList) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMPROCESSROUTEMX  ");
        sql.append(" SET ");
        sql.append(" MOMDJMANHOUR = CASE ");
        for (DgMomFgmProcessRouteMx dgmomfgmprocessroutemx : dgMomFgmProcessRouteMxList) {
            String momdjmanhour = dgmomfgmprocessroutemx.getMOMDJMANHOUR();
            if(StringUtilPlus.isEmpty(momdjmanhour)){
                sql.append(" WHEN ");
                sql.append(" id = '"+dgmomfgmprocessroutemx.getID()+"' ");
                sql.append(" THEN null ");
            }else{
                sql.append(" WHEN ");
                sql.append(" id = '"+dgmomfgmprocessroutemx.getID()+"' ");
                sql.append(" THEN '"+momdjmanhour+"' ");
            }
        }
        sql.append("  END, ");
        //==============================================================================================================
        sql.append(" MOMZJMANHOUR = CASE ");
        for (DgMomFgmProcessRouteMx dgmomfgmprocessroutemx : dgMomFgmProcessRouteMxList) {
            String momzjmanhour = dgmomfgmprocessroutemx.getMOMZJMANHOUR();
            if(StringUtilPlus.isEmpty(momzjmanhour)){
                sql.append(" WHEN ");
                sql.append(" id = '"+dgmomfgmprocessroutemx.getID()+"' ");
                sql.append(" THEN null ");
            }else{
                sql.append(" WHEN ");
                sql.append(" id = '"+dgmomfgmprocessroutemx.getID()+"' ");
                sql.append(" THEN '"+momzjmanhour+"' ");
            }
        }
        sql.append("  END, ");
        //==============================================================================================================
        sql.append(" MOMHJMANHOUR = CASE ");
        for (DgMomFgmProcessRouteMx dgmomfgmprocessroutemx : dgMomFgmProcessRouteMxList) {
            String momhjmanhour = dgmomfgmprocessroutemx.getMOMHJMANHOUR();
            if(StringUtilPlus.isEmpty(momhjmanhour)){
                sql.append(" WHEN ");
                sql.append(" id = '"+dgmomfgmprocessroutemx.getID()+"' ");
                sql.append(" THEN null ");
            }else{
                sql.append(" WHEN ");
                sql.append(" id = '"+dgmomfgmprocessroutemx.getID()+"' ");
                sql.append(" THEN '"+momhjmanhour+"' ");
            }
        }
        sql.append("  END ");
        sql.append(" WHERE id IN ("+StringUtilPlus.conversionDataForIn(
                dgMomFgmProcessRouteMxList.stream().map(DgMomFgmProcessRouteMx::getID).collect(Collectors.joining(","))
        )+") ");

        //批量更新工艺路线明细;
        dgMomFgmProcessRouteMxServiceImpl.updateProcessRouteMxGs1(sql);




    }

    private void updateProcessRouteMxGs1(List<DgMomFgmProcessFlowCard> dgMomFgmProcessFlowCard111) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMPROCESSROUTEMX  ");
        sql.append(" SET momby2 = '工时已处理', ");
        sql.append(" MOMDJMANHOUR = CASE ");
        for (DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard : dgMomFgmProcessFlowCard111) {
            DgMomFgmProcessRouteMx dgmomfgmprocessroutemx = new DgMomFgmProcessRouteMx();
            dgmomfgmprocessroutemx.setMOMHJMANHOUR(dgMomFgmProcessFlowCard.getHJGS());
            dgmomfgmprocessroutemx.setMOMDJMANHOUR(dgMomFgmProcessFlowCard.getDJGS());
            dgmomfgmprocessroutemx.setMOMPROCEDURELD(dgMomFgmProcessFlowCard.getID());
            String momdjmanhour = dgmomfgmprocessroutemx.getMOMDJMANHOUR();
            if(StringUtilPlus.isEmpty(momdjmanhour)){
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN null ");
            }else{
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN '"+momdjmanhour+"' ");
            }
        }
        sql.append("  END, ");
        sql.append(" MOMHJMANHOUR = CASE ");
        for (DgMomFgmProcessFlowCard dgMomFgmProcessFlowCard : dgMomFgmProcessFlowCard111) {
            DgMomFgmProcessRouteMx dgmomfgmprocessroutemx = new DgMomFgmProcessRouteMx();
            dgmomfgmprocessroutemx.setMOMHJMANHOUR(dgMomFgmProcessFlowCard.getHJGS());
            dgmomfgmprocessroutemx.setMOMDJMANHOUR(dgMomFgmProcessFlowCard.getDJGS());
            dgmomfgmprocessroutemx.setMOMPROCEDURELD(dgMomFgmProcessFlowCard.getID());
            String momhjmanhour = dgmomfgmprocessroutemx.getMOMHJMANHOUR();
            if(StringUtilPlus.isEmpty(momhjmanhour)){
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN null ");
            }else{
                sql.append(" WHEN ");
                sql.append(" MOMPROCEDURELD = '"+dgmomfgmprocessroutemx.getMOMPROCEDURELD()+"' ");
                sql.append(" THEN '"+momhjmanhour+"' ");
            }
        }
        sql.append("  END ");
        sql.append(" WHERE MOMPROCEDURELD IN ("+StringUtilPlus.conversionDataForIn(
                dgMomFgmProcessFlowCard111.stream().map(DgMomFgmProcessFlowCard::getID).collect(Collectors.joining(","))
        )+") ");
        //批量更新工艺路线明细;
        dgMomFgmProcessRouteMxServiceImpl.updateProcessRouteMxGs1(sql);
    }

    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteInfo(String sql) {
        return dgMomFgmProcessRouteMapper.findProcessRouteNotProcessRouteMX(sql) ;
    }


    @Override
    public void updateFileNumbers(DgMomFgmProcessRoute dgMomFgmProcessRoute) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGFGMPROCESSROUTE set " +
                " MOMFILENUMBERS = '"+dgMomFgmProcessRoute.getMOMFILENUMBERS()+"' " +
                " where id = '"+dgMomFgmProcessRoute.getID()+"'   ");
        dgMomFgmProcessRouteMapper.updateFileNumbers(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers5(String ssbjguid) {
//      StringBuilder sql = new StringBuilder(" SELECT DISTINCT  " +
//              " aa.*, " +
//              " bb.MOMFILENUMBERS  " +
//              " FROM " +
//              " ( " +
//              " SELECT " +
//              "  ID, " +
//              "  MOMCOMPONENTID  " +
//              " FROM " +
//              "  DGMOMPTDGFGMPROCESSROUTE  " +
//              " WHERE " +
//              "  MOMFILENUMBERS IS NULL  " +
//              "  AND MOMDATASTATE = 0  " +
//              "  AND MOMCOMPONENTID IN ( SELECT MOMCOMPONENTID FROM DGMOMPTDGFGMPROCESSROUTE WHERE MOMFILENUMBERS IS NOT NULL AND MOMDATASTATE = 0 )  " +
//              " ) aa " +
//              " LEFT JOIN ( SELECT MOMFILENUMBERS, MOMCOMPONENTID FROM DGMOMPTDGFGMPROCESSROUTE WHERE MOMFILENUMBERS IS NOT NULL AND MOMDATASTATE = 0 ) bb ON bb.MOMCOMPONENTID = aa.MOMCOMPONENTID ");

        StringBuilder sql = new StringBuilder(" SELECT DISTINCT    " +
               "    aa.*,    " +
               "    bb.MOMFILENUMBERS     " +
               " FROM    " +
               "    (    " +
               "    SELECT    " +
               "        ID,    " +
               "        MOMCOMPONENTID     " +
               "    FROM    " +
               "        DGMOMPTDGFGMPROCESSROUTE     " +
               "    WHERE    " +
               "        MOMFILENUMBERS IS NULL     " +
               "        AND MOMDATASTATE = 0     " +
               "        AND MOMCOMPONENTID IN (    " +
               "        SELECT    " +
               "            rout.MOMCOMPONENTID     " +
               "        FROM    " +
               "            DGMOMPTDGFGMPROCESSROUTE rout    " +
               "            LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.ID = rout.MOMCOMPONENTGID     " +
               "        WHERE    " +
               "            com.SSBJGUID = '"+ssbjguid+"'     " +
               "            AND MOMFILENUMBERS IS NOT NULL     " +
               "            AND MOMDATASTATE = 0     " +
               "        )     " +
               "        AND MOMCOMPONENTGID IN (    " +
               "        SELECT    " +
               "            rout.MOMCOMPONENTGID     " +
               "        FROM    " +
               "            DGMOMPTDGFGMPROCESSROUTE rout    " +
               "            LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.ID = rout.MOMCOMPONENTGID     " +
               "        WHERE    " +
               "            com.SSBJGUID = '"+ssbjguid+"'     " +
               "            AND MOMDATASTATE = 0     " +
               "        )     " +
               "    ) aa    " +
               "    LEFT JOIN (    " +
               "    SELECT    " +
               "        rout.MOMCOMPONENTID,    " +
               "        rout.MOMFILENUMBERS     " +
               "    FROM    " +
               "        DGMOMPTDGFGMPROCESSROUTE rout    " +
               "        LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.ID = rout.MOMCOMPONENTGID     " +
               "    WHERE    " +
               "        com.SSBJGUID = '"+ssbjguid+"'     " +
               "        AND MOMFILENUMBERS IS NOT NULL     " +
               "    AND MOMDATASTATE = 0     " +
               "    ) bb ON bb.MOMCOMPONENTID = aa.MOMCOMPONENTID ");
        return  dgMomFgmProcessRouteMapper.findProcessRouteNotFileNumbers(sql.toString());
    }



    //该零件的工艺路线没有工艺路线明细;
    //SSBJGUID+SSBJBB+DRAWING
    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers103(DgMomFgmComponent momFgmComponent) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT   " +
                "   card.WJMC as FILENAME,   " +
                "   card.CJ  as FARM  " +
                " FROM   " +
                "   DGMOMPTDGFGMPROCESSFLOWCARD card    " +
                " WHERE   " +
                "   card.ISDELETE = 0    " +
                "   AND card.SSBJGUID = '"+momFgmComponent.getSSBJGUID()+"'    " +
                "   AND card.SSBJBB = '"+momFgmComponent.getSSBJBB()+"'    " +
                "   AND card.LJTH = '"+momFgmComponent.getDRAWING()+"' ");
        return dgMomFgmProcessRouteMapper.findProcessRouteNotProcessRouteMX(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessRoute> findZdyGyLck(String ssbjguid, String drawing) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT " +
                "  '103' AS FARM, " +
                "  gzgyk.MOMFILENNMBER AS FILENAME  " +
                " FROM " +
                "   DGMOMPTDGMOMGLLXGYKBD gzgyk  " +
                " WHERE " +
                "  gzgyk.MOMDATASTATE = 0  " +
                "  AND gzgyk.SSBJID = '"+ssbjguid+"'  " +
                "  AND gzgyk.MOMCOMPONENTDRAWINGNO = '"+drawing+"' ");
        return dgMomFgmProcessRouteMapper.findProcessRouteNotProcessRouteMX(sql.toString());
    }

    @Override
    public List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers222(String sql) {
        return dgMomFgmProcessRouteMapper.findProcessRouteNotFileNumbers(sql);
    }


    private void toConversionColumn(List<DgMomFgmProcessRoute> dgMomFgmProcessRouteList, DgMomFgmBom dgMomFgmBom) {
        DgMomFgmProcessRoute dgMomFgmProcessRoute = new DgMomFgmProcessRoute();
        dgMomFgmProcessRoute.setID(UUID.randomUUID().toString());
        dgMomFgmProcessRoute.setMOMCOMPONENTGID(dgMomFgmBom.getMOMCOMPONENTGID());
        dgMomFgmProcessRoute.setMOMVERSIONNUMBER(dgMomFgmBom.getMOMVERSIONNUMBER());
        dgMomFgmProcessRoute.setMOMDATASTATE("0");
        dgMomFgmProcessRoute.setMOMCOMPONENTID(dgMomFgmBom.getMOMCOMPONENTID());
        dgMomFgmProcessRoute.setVERSION(new Date());
        dgMomFgmProcessRoute.setMOMCREATEEDIT_CREATEDBY("admin");
        dgMomFgmProcessRoute.setMOMBY10(dgMomFgmBom.getMOMBOMID());
        if(dgMomFgmBom.getMOMSSBJGUID().contains("MX-")){
            //新部件；
            String gyljqdid = dgMomFgmBom.getGYLJQDID();
            String momssbjguid = dgMomFgmBom.getMOMSSBJGUID();
            //查询工艺路线信息
            List<DgMomFgmPLMgy> dgMomFgmPLMgyList = dgMomFgmPLMgyService.findGyData(gyljqdid,momssbjguid);
            if(dgMomFgmPLMgyList != null && dgMomFgmPLMgyList.size() > 0){
                String collect = dgMomFgmPLMgyList.stream().map(DgMomFgmPLMgy::getID).collect(Collectors.joining(","));
                dgMomFgmProcessRoute.setMOMFILENUMBERS(collect);
                System.out.println("==============匹配了文件号============");
            }
        }
        dgMomFgmProcessRouteList.add(dgMomFgmProcessRoute);
    }



}
