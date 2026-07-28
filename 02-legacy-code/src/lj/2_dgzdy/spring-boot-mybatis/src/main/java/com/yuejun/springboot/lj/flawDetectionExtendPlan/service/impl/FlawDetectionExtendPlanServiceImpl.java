package com.yuejun.springboot.lj.flawDetectionExtendPlan.service.impl;

import cn.hutool.core.thread.ThreadException;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.PuMethod;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.entity.ExtensionData;
import com.yuejun.springboot.lj.flawDetectionExtendPlan.service.FlawDetectionExtendPlanService;
import com.yuejun.springboot.lj.flawDetectionExtendPlan.sql.FlawDetectionExtendPlanSql;
import com.yuejun.springboot.lj.machineWelding102.entity.Nos;
import com.yuejun.springboot.lj.machineWelding102.entity.Spelling;
import com.yuejun.springboot.lj.machineWelding102.sql.MachineWeldingSql;
import com.yuejun.springboot.lj.machineWelding102.vo.MachineWeldingVo;
import com.yuejun.springboot.lj.service.impl.ExtensionPlanServiceImpl;
import com.yuejun.springboot.lj.vo.SaveVo;
import com.yuejun.springboot.mapper.UserData;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @DESC
 * @date 2026/1/14$
 * @see
 */
@Service
@Slf4j
public class FlawDetectionExtendPlanServiceImpl implements FlawDetectionExtendPlanService {
    @Override
    public  JSONObject saveFlawDetectionExtendPlanData(MachineWeldingVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            //获取共用段
            List<Spelling> spellings = JDBCUtils.getForList(conn, Spelling.class, FlawDetectionExtendPlanSql.getGYD.getSqlValue(), vo.getPFID());
            Map<String, List<Spelling>> map = spellings.stream().collect(Collectors.groupingBy(Spelling::getID));
            Map<String, Map<String,String>> returnData = new HashMap<>();
            String detail = "";
            List<String> allNos = new ArrayList<>();
            String nos = "";
            String spellingDetail = "";
            String dNos = "";
            String lNos = "";
            for (int i = 0; i < vo.getSpellings().size(); i++) {
                if (vo.getSpellings().get(i).getNOS().contains("+")) {
                    nos += "(" + vo.getSpellings().get(i).getNOS() + ")+";
                    lNos += vo.getSpellings().get(i).getNOS() + ",";
                } else {
                    nos += vo.getSpellings().get(i).getNOS() + "+";
                    dNos += vo.getSpellings().get(i).getNOS() + ",";
                }
            }
            for (int i = 0; i < vo.getSpellings().size(); i++) {
                spellingDetail += vo.getSpellings().get(i).getSPELLINGFORM() + "+";
            }
            Spelling spelling1 = JDBCUtils.getInstance(conn, Spelling.class, FlawDetectionExtendPlanSql.getNos.getSqlValue(), vo.getPFID());

            nos = nos.substring(0, nos.length() - 1);
            String noNewt = nos;
            noNewt = noNewt.replace("(", "").replace(")", "");
            if (noNewt.equals(spelling1.getNOS())) {
                vo.setFullTurn("1");
            } else {
                vo.setFullTurn("0");
            }
            if (vo.getFullTurn().equals("0")) {
                for (Spelling sp : vo.getSpellings()) {
                    if (sp.getNOS().contains("+")) {
                        allNos.addAll(Arrays.stream(sp.getNOS().split("\\+")).collect(Collectors.toList()));
                        for (int i = 0; i < sp.getNOS().split("\\+").length; i++) {
                            Spelling spelling = JDBCUtils.getInstance(conn, Spelling.class, FlawDetectionExtendPlanSql.getGYDData.getSqlValue(), vo.getPFID(), sp.getNOS().split("\\+")[i]);
                            detail += spelling.getSPELLINGFORM();
                        }
                    } else {
                        detail += sp.getMATERIAL() + sp.getSPECIFICATIONS() + (sp.getMOMLEFTCHAMFER() == null ? "" : sp.getMOMLEFTCHAMFER()) + sp.getLENGTH() + (sp.getMOMRIGHTCHAMFER() == null ? "" : sp.getMOMRIGHTCHAMFER()) + (sp.getMOMLEFTWELD() == null ? "" : sp.getMOMLEFTWELD()) + (sp.getMOMRIGHTWELD() == null ? "" : sp.getMOMRIGHTWELD());
                        allNos.add(sp.getNOS());
                    }
                }
                String noNew = "";
                for (String s : allNos) {
                    noNew += s + "+";
                }
                for (Map.Entry<String, List<Spelling>> s : map.entrySet()) {
                    String sId=s.getKey();
                    List<Spelling> sp = s.getValue().stream().sorted(Comparator.comparingInt(t -> Integer.parseInt(t.getNO()))).collect(Collectors.toList());
                    Map<String,String> addNos = new HashMap<>();
                    for (int i = 0; i < sp.size(); i++) {
                        if (sp.size() >= allNos.size()) {
                            String spelling = "";
                            String no = sId+"/";
                            b:
                            for (int j = i; j < i + allNos.size(); j++) {
                                if (j > sp.size() - 1) {
                                    break b;
                                }
                                spelling += sp.get(j).getSPELLINGFORM();
                                no += sp.get(j).getNO() + "+";
                            }
                            if (detail.equals(spelling)) {
                                addNos.put(no,"0");
                            }
                        }
                        if (addNos != null && addNos.size() > 0) {
                            returnData.put(s.getKey(), addNos);
                        }
                    }
                    for (int i = sp.size() - 1; i >= 0; i--) {

                        if (sp.size() >= allNos.size()) {
                            String spelling = "";
                            String no = sId;
                            b:
                            for (int j = i; j > i - allNos.size(); j--) {
                                if (j < 0) {
                                    break b;
                                }
                                spelling += sp.get(j).getSPELLINGFORMR();
                                if(no.contains("/")){
                                    String[] nostr=no.split("/");
                                    no = nostr[0] + "/" + sp.get(j).getNO() + "+" + nostr[1];
                                }else
                                    no = no + "/" + sp.get(j).getNO()+"+";

                            }
                            if (detail.equals(spelling)) {
                                addNos.put(no,"1");
                            }
                        }
                        if (addNos != null && addNos.size() > 0) {
                            returnData.put(s.getKey(), addNos);
                        }
                    }
                }
                Spelling count = JDBCUtils.getInstance(conn, Spelling.class, FlawDetectionExtendPlanSql.selectGYD.getSqlValue(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));
                String pId = UUID.randomUUID().toString();
                if (count == null && returnData.size() > 0) {
                    Integer res1 = JDBCUtils.update(conn, FlawDetectionExtendPlanSql.insertGYD.getSqlValue(),
                            pId,
                            vo.getPFID(),
                            noNew.substring(0, noNew.length() - 1),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString());
                    if (res1 == 0)
                        throw new RuntimeException("新增共用段数据失败!");
                    for (Map.Entry<String, Map<String,String>> data : returnData.entrySet()) {
                        for (Map.Entry<String,String> data1 : data.getValue().entrySet()) {
                            Integer res = JDBCUtils.update(conn, FlawDetectionExtendPlanSql.insertGYDMX.getSqlValue(),
                                    UUID.randomUUID().toString(),
                                    data.getKey(),
                                    data1.getKey().split("/")[1].substring(0,data1.getKey().split("/")[1].length()-1),
                                    pId,
                                    new UserData().getUserData(),
                                    new UserData().getNowTime().toString(),
                                    vo.getDistributionQty().toString(),
                                    data1.getValue());
                            if (res == 0)
                                throw new RuntimeException("新增共用段数据失败!");
                        }
                    }
                }
                if (count != null && StringUtils.isNotEmpty(count.getID()) && returnData.size() > 0) {
                    Integer res = JDBCUtils.update(conn, FlawDetectionExtendPlanSql.updateGYDMX.getSqlValue(),
                            vo.getDistributionQty(),
                            count.getID());
                    if (res == 0)
                        throw new RuntimeException("修改共用段数据失败!");
                }
                BigDecimal totalNumber = JDBCUtils.getValue(conn, FlawDetectionExtendPlanSql.selectTotalNumber.getSqlValue(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                BigDecimal useNumber = JDBCUtils.getValue(conn, FlawDetectionExtendPlanSql.selectUseNumber.getSqlValue(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                if ((totalNumber.subtract((useNumber == null ? new BigDecimal("0") : useNumber))).compareTo(vo.getDistributionQty()) == -1)
                    throw new RuntimeException("请查看其他共用段是否超派!");
                List<Nos> nosList = JDBCUtils.getForList(conn, Nos.class, FlawDetectionExtendPlanSql.selectNos.getSqlValue(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                for (int j = 0; j < nosList.get(0).getMOMNOS().split("\\+").length; j++) {
                    BigDecimal useTotalNumberByNo = new BigDecimal("0");
                    for (int i = 0; i < nosList.size(); i++) {
                        List<Nos> nosList1 = JDBCUtils.getForList(conn,Nos.class, FlawDetectionExtendPlanSql.getDisQtyAndMomby9.getSqlValue(), nosList.get(i).getMOMSPELLINGID(), vo.getMOMMACHINEWELDTYPE(),nosList.get(i).getMOMNOS().split("\\+")[j]);
                        BigDecimal useNumberByNo = new BigDecimal("0");
                        if(nosList1!=null&&nosList1.size()>0)
                            for (Nos nos1 : nosList1) {

                                for (String s1 : nos1.getMOMNOS().split(",")) {
                                    if(dNos.contains(s1))
                                        if("0".equals(nos1.getMOMTYPE())){
                                            if (s1.equals(nosList.get(i).getMOMNOS().split("\\+")[j])) {
//                                    BigDecimal useNumberByNo=JDBCUtils.getValue(conn, FlawDetectionExtendPlanSql.selectUseNumberByNo.getSqlValue(),nosList.get(i).getMOMSPELLINGID(),nosList.get(i).getMOMNOS().split("\\+")[j]);
                                                useNumberByNo = useNumberByNo.add(nos1.getQTY());
                                            }}
                                        else{
                                            if (s1.equals(nosList.get(i).getMOMNOS().split("\\+")[nosList.get(0).getMOMNOS().split("\\+").length-1-j])) {
//                                    BigDecimal useNumberByNo=JDBCUtils.getValue(conn, FlawDetectionExtendPlanSql.selectUseNumberByNo.getSqlValue(),nosList.get(i).getMOMSPELLINGID(),nosList.get(i).getMOMNOS().split("\\+")[j]);
                                                useNumberByNo = useNumberByNo.add(nos1.getQTY());
                                            }
                                        }

                                }
                            }
                        useTotalNumberByNo = useTotalNumberByNo.add(useNumberByNo == null ? new BigDecimal("0") : useNumberByNo);
                    }
                    if ((totalNumber.subtract((useTotalNumberByNo == null ? new BigDecimal("0") : useTotalNumberByNo))).compareTo(vo.getDistributionQty()) == -1)
                        throw new RuntimeException("原始管段派工量超出可派发量!");
                }

            }
            if (vo != null && vo.getSpellings() != null && vo.getSpellings().size() > 0) {
                ExtensionData extensionData = new ExtensionData();
                extensionData.setMOMPRODUCTIONLINESID(vo.getLineId());
                extensionData.setMOMISFULLTURN(vo.getFullTurn());
                extensionData.setMOMPLANQUANTITY(vo.getDistributionQty().intValue());
                extensionData.setWORKSHOPLD(vo.getMOMWORKSHOPLD());
                extensionData.setMOMBY10(StringUtils.isNotEmpty(lNos) ? lNos.substring(0, lNos.length() - 1) : "");
                extensionData.setMOMBY9(StringUtils.isNotEmpty(dNos) ? dNos.substring(0, dNos.length() - 1) : "");
                extensionData.setMOMSPELLINGDETAIL(spellingDetail.substring(0, spellingDetail.length() - 1));
                extensionData.setNOS(nos);
                extensionData.setMOMSPELLINGID(vo.getPFID());
                extensionData.setMOMPRODUCTIONORDERID(vo.getLID());
                extensionData.setMOMPARTID(vo.getPID());
                extensionData.setMOMPLANSTARTTIME(new UserData().getNowTime().toString());
                extensionData.setMOMPLANENDTIME(new UserData().getNowTime().toString());
                extensionData.setMOMMACHINEWELDTYPE(vo.getMOMMACHINEWELDTYPE());
                extensionData.setMOMWELDTYPE(vo.getMOMWELDTYPE());
                extensionData.setYJTH(vo.getTUBECOILNO());
                extensionData.setMomRepairWeld(vo.getMomRepairWeld());
                List<ExtensionData> list = new ArrayList<>();
                list.add(extensionData);
                SaveVo saveVo = new SaveVo();
                saveVo.setExtensionDatas(list);

                JSONObject data = this.saveSelectionData102(conn, saveVo);
                Integer info = (Integer) data.get("status");
                if (info != 200) {
                    throw new RuntimeException("保存质检接长班计划失败!");
                }
            } else {
                throw new RuntimeException("请输入正确的数据!");
            }
            JS.put("info","保存探伤接长班计划数据成功!!!");
            return JS;
        });
    }
    public JSONObject saveSelectionData102(Connection conn, SaveVo saveVo) throws RuntimeException {

        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);

        List<String> ids = new ArrayList<>();
        for (ExtensionData extensionData : saveVo.getExtensionDatas()) {

            java.util.Date d = new java.util.Date(); //系统时间
            System.out.println(d.toString()); //Wed Dec 14 17:47:51 CST 2022 （CST表示北京时间）
            long time = d.getTime();
            System.out.println(time); //1671011534602;这其实是以毫秒为单位的
            Timestamp timestamp = new Timestamp(time);
//                if (extensionData.getMOMSCHEDULEPRODUCTION().compareTo(new BigDecimal("0")) == -1) {
//                    throw new RuntimeException("本次排产量不得大于待排产量!");
//                }


            StringBuilder selectFPSql = new StringBuilder("select bat.id from DGMOMPTCOMPONENTORDER er,DGMOMPTCOMPONENTBATCHORDER bat where bat.COMPONENTORDERID= er.id and er.id=?");
            ExtensionData data = JDBCUtils.getInstance(conn, ExtensionData.class, selectFPSql.toString(), extensionData.getMOMPRODUCTIONORDERID());
            if (data != null && data.getID() != null) {

                String planId = UUID.randomUUID().toString();
                    if (extensionData.getMOMPLANSTARTTIME() == null || extensionData.getMOMPLANSTARTTIME().equals("")) {
                        extensionData.setMOMPLANSTARTTIME(new UserData().getNowTime().toString());
                    }
                    StringBuilder insertSql = new StringBuilder("INSERT INTO DGMOMPTDGMOMGLLJSCZXJCBJH ( " +
                            " id, " +
                            " MomStatus, " +
                            " MomBlankingListId, " +
                            " MomProjectId, " +
                            " MomPartId, " +
                            " MomSpellingId, " +
                            " MomCompulsoryCheckSpelling, " +
                            " MomPlanQuantity," +
                            " MomCompleteQuantity, " +
                            " MomProductionLinesId, " +
                            " MomPlanStartTime, " +
                            " MomPlanEndTime, " +
                            " MomUnitId, " +
                            " MomIsFullTurn, " +
                            " MOMCREATEEDIT_CREATEDBY, " +
                            " MOMCREATEEDIT_CREATEDON, " +
                            "  MomDataState," +
                            " MomSpellingDetail," +
                            "MOMDISPATCHLISTDETAILID," +
                            "MomDispatchingDetailOrderId," +
                            "MomProductionOrderId," +
                            "MomPlanId," +
                            "MOMBATCHPRODUCTIONORDERID," +
                            "MOMLENGTH," +
                            "MOMATYPEOFSTEEL," +
                            "MOMFLAWDETECTIONVERIFICATION," +
                            "MOMDISCHARGELENGTH," +
                            "MOMCLASSESID," +
                            "momnos," +
                            "WORKSHOPLD," +
                            "MomMachineWeldType," +
                            "MomWeldType," +
                            "MOMONEWELDJUNCTION," +
                            "MOMBY10," +
                            "momby9," +
                            "MomRepairWeld) " +
                            "VALUES(?,?,?,?,?,?,?," + extensionData.getMOMPLANQUANTITY() + ",0,?,TO_TIMESTAMP('" + extensionData.getMOMPLANSTARTTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP('" + extensionData.getMOMPLANENDTIME() + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?," + extensionData.getMOMLENGTH() + ",?,'0',?,?,?,?,?,?,?,?,?,?)");
                    String JCBJHId = UUID.randomUUID().toString();
                    ids.add(JCBJHId);
                    Integer count = 0;
                    if (StringUtils.isNotEmpty(extensionData.getNOS())) {
                        String no = extensionData.getNOS();
                        if (no.contains("(")) {
                            String[] nos = StringUtils.substringsBetween(no, "(", ")");

                            for (String s : nos) {
                                no = no.replace(s, "");
                            }
                            count = no.split("\\+").length - 1;
                        } else {
                            count = extensionData.getNOS().split("\\+").length - 1;
                        }
                    }
                    Integer result2 = JDBCUtils.update(conn, insertSql.toString(),
                            JCBJHId,
                            "0",
                            extensionData.getMOMBLANKINGLISTID(),
                            extensionData.getMOMPROJECTID(),
                            extensionData.getMOMPARTID(),
                            extensionData.getMOMSPELLINGID(),
                            0,
                            extensionData.getMOMPRODUCTIONLINESID(),
                            extensionData.getMOMUNITID(),
                            extensionData.getMOMISFULLTURN(),
                            new UserData().getUserData(),
                            "0",
                            extensionData.getMOMSPELLINGDETAIL(),
                            "",
                            "",
                            extensionData.getMOMPRODUCTIONORDERID(),
                            planId,
                            data.getID(),
                            extensionData.getMOMATYPEOFSTEEL(),
                            extensionData.getMOMDISCHARGELENGTH(),
                            extensionData.getMOMCLASSESID(),
                            extensionData.getNOS(),
                            extensionData.getWORKSHOPLD(),
                            extensionData.getMOMMACHINEWELDTYPE(),
                            extensionData.getMOMWELDTYPE(),
                            count,
                            extensionData.getMOMBY10(),
                            extensionData.getMOMBY9(),
                            extensionData.getMomRepairWeld()
                    );//添加接长计划数据
                    if (result2 == 0 ) {
                        throw new RuntimeException("保存数据失败！");
                    }

                //拼法表添加零件订单id
                StringBuilder updatePFSql = new StringBuilder("update DGMOMPTDGMOMGLLXWLGLLJPFB set MOMPRODUCTIONORDERID=? where id=?");
                Integer result5 = JDBCUtils.update(conn, updatePFSql.toString(), extensionData.getMOMPRODUCTIONORDERID(), extensionData.getMOMSPELLINGID());
                String updateSql = "";
                if (extensionData.getMOMISFULLTURN().equals("1")) {
                    BigDecimal planQty = JDBCUtils.getValue(conn, "select momrootnumber from DGMOMPTDGMOMGLLXWLGLLJPFB where id=?", extensionData.getMOMSPELLINGID());
                    BigDecimal compQty = JDBCUtils.getValue(conn, "select nvl(MomMachineWeldingOutput,0) from DGMOMPTDGMOMGLLXWLGLLJPFB where id=?", extensionData.getMOMSPELLINGID());
                    if (planQty.subtract(compQty).intValue() < (extensionData.getMOMPLANQUANTITY()))
                        throw new RuntimeException("整圈排产排产数量大于可派发数量!");
                    updateSql = "update DGMOMPTDGMOMGLLXWLGLLJPFB set MomMachineWeldingOutput=nvl(MomMachineWeldingOutput,0)+" + extensionData.getMOMPLANQUANTITY() + " where id='" + extensionData.getMOMSPELLINGID() + "'";
                } else
                    updateSql = "update DGMOMPTDGMOMGLLXWLGLLJPFB set momPublicScheduledproduction=nvl(momPublicScheduledproduction,0)+" + extensionData.getMOMPLANQUANTITY() + " where id='" + extensionData.getMOMSPELLINGID() + "'";

                Integer result4 = JDBCUtils.update(conn, updateSql);//修改零件拼法已排产量字段
                JDBCUtils.update(conn, "update DGMOMPTDGMOMGLLXWLGLLJPFB set momPublicScheduledproduction=MOMROOTNUMBER where momPublicScheduledproduction>=momrootnumber");
                if (result4 == 0 || result5 == 0) {
                    throw new RuntimeException("保存数据失败！");
                }
            } else {
                throw new RuntimeException("保存数据失败！");
            }

        }
        JS.put("data", ids);
        return JS;
    }
}
