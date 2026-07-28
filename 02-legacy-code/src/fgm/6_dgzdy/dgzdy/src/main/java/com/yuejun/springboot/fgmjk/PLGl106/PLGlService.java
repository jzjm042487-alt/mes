package com.yuejun.springboot.fgmjk.PLGl106;


import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomScgl;
import com.yuejun.springboot.fgmjk.ConstantAllocation;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMomComponentOrderPlus;
import com.yuejun.springboot.fgmjk.util.*;
import okhttp3.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PLGlService {



    /**
     * 部件计划查询
     * 条件：
     * 1.做了备料计划的，2.含有数控工序的；
     */
    public AjaxResult queryPartList(PLGlBean pLGlBean, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = PLGlSql.queryPartListSql(pLGlBean);
            List<PLGlBean> forList = JDBCUtils.getForList(conn, PLGlBean.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                List<PLGlBean> forList1 = JDBCUtils.getForList(conn, PLGlBean.class, sql.toString());
                totality = forList1.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功！", forList, totality);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 生产订单查询
     * 条件：
     * 1.根据部件计划的ID查询，2.含有数控工序的零件
     */

    public AjaxResult queryScOrderList(DgMomComponentOrderPlus dgMomComponentOrderPlus) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = PLGlSql.queryScOrderList(dgMomComponentOrderPlus);
            List<DgMomComponentOrderPlus> forList = JDBCUtils.getForList(conn, DgMomComponentOrderPlus.class, sql.toString());
            conn.commit();
            return AjaxResult.success("查询成功！", forList, totality);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 排料记录保存
     */
    public AjaxResult savePlJlInfoList(List<Dgmomptdgmomglljjsczxblb106> dgmomptdgmomglljjsczxblb106ListL) {


        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            this.checkPlInfo(dgmomptdgmomglljjsczxblb106ListL);
            List<Dgmomptdgmomglfgmpljlzb> dgmomptdgmomglfgmpljlzbList = new ArrayList();
            List<Dgmomptdgmomglfgmpljlmxb> dgmomptdgmomglfgmpljlmxbList = new ArrayList();
            Iterator var5 = dgmomptdgmomglljjsczxblb106ListL.iterator();

            while(var5.hasNext()) {
                Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglfgmpljlmxb = (Dgmomptdgmomglljjsczxblb106)var5.next();
                dgmomptdgmomglfgmpljlmxb.setMOMDATASTATE("0");
                dgmomptdgmomglfgmpljlmxb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                dgmomptdgmomglfgmpljlmxb.setMOMCREATEEDIT_CREATEDON(new Date((new java.util.Date()).getTime()));
            }

            Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb1062 = dgmomptdgmomglljjsczxblb106ListL.get(0);
            Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb = new Dgmomptdgmomglfgmpljlb();
            BeanUtils.copyProperties(dgmomptdgmomglljjsczxblb1062, dgmomptdgmomglfgmpljlb);
            String plbid = UUID.randomUUID().toString();
            dgmomptdgmomglfgmpljlb.setID(plbid);
            StringBuilder plzbSql = PLGlSql.saveplbSql();
            int countPLB = JDBCUtils.update(conn, plzbSql.toString(), new Object[]{dgmomptdgmomglfgmpljlb.getID(), dgmomptdgmomglfgmpljlb.getMOMMATERIAL(), dgmomptdgmomglfgmpljlb.getMOMSPECIFICATION(), dgmomptdgmomglfgmpljlb.getMOMCREATEEDIT_CREATEDBY(), dgmomptdgmomglfgmpljlb.getMOMCREATEEDIT_CREATEDON(), dgmomptdgmomglfgmpljlb.getMOMDATASTATE(), dgmomptdgmomglfgmpljlb.getWJMC1(), dgmomptdgmomglfgmpljlb.getWJID1(), dgmomptdgmomglfgmpljlb.getWJMC2(), dgmomptdgmomglfgmpljlb.getWJID2(), dgmomptdgmomglfgmpljlb.getYCLXX(), dgmomptdgmomglfgmpljlb.getYCLBH(), dgmomptdgmomglfgmpljlb.getYCLSL(), "人工手动排料"});
            if (countPLB == 0) {
                this.throwException("新增排料表失败!!!", -1);
            }

            Map<String, List<Dgmomptdgmomglljjsczxblb106>> pljlList = (Map)dgmomptdgmomglljjsczxblb106ListL.stream().collect(Collectors.groupingBy(Dgmomptdgmomglljjsczxblb106::getID));
            Iterator var11 = pljlList.keySet().iterator();

            while(var11.hasNext()) {
                String s = (String)var11.next();
                List<Dgmomptdgmomglljjsczxblb106> dgmomptdgmomglljjsczxblb106List = (List)pljlList.get(s);
                Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106 = dgmomptdgmomglljjsczxblb106List.get(0);
                String id = dgmomptdgmomglljjsczxblb106.getID();
                String yclsl = dgmomptdgmomglljjsczxblb106.getMOMBY7();
                StringBuilder updateBljh = PLGlSql.updateBljhSql(yclsl, id);
                int countBL = JDBCUtils.update(conn, updateBljh.toString());
                if (countBL == 0) {
                    this.throwException("更新备料计划的排料数量失败!!!", -1);
                }

                Dgmomptdgmomglfgmpljlzb dgmomptdgmomglfgmpljlzb = new Dgmomptdgmomglfgmpljlzb();
                BeanUtils.copyProperties(dgmomptdgmomglljjsczxblb106, dgmomptdgmomglfgmpljlzb);
                dgmomptdgmomglfgmpljlzb.setID(dgmomptdgmomglljjsczxblb106.getPBJLBID());
                dgmomptdgmomglfgmpljlzb.setBLJHID(dgmomptdgmomglljjsczxblb106.getID());
                dgmomptdgmomglfgmpljlzb.setMOMBY1(plbid);
                dgmomptdgmomglfgmpljlzb.setPLBL(dgmomptdgmomglljjsczxblb106.getPLBL() + "");
                if (dgmomptdgmomglljjsczxblb106.getMOMWEIGHT() != null) {
                    dgmomptdgmomglfgmpljlzb.setMOMWEIGHT(dgmomptdgmomglljjsczxblb106.getMOMWEIGHT().toString());
                }

                if (dgmomptdgmomglljjsczxblb106.getMOMBLQTY() != null) {
                    dgmomptdgmomglfgmpljlzb.setMOMBLQTY(dgmomptdgmomglljjsczxblb106.getMOMBLQTY().toString());
                }

                if (dgmomptdgmomglljjsczxblb106.getMOMPLQTY() != null) {
                    dgmomptdgmomglfgmpljlzb.setMOMPLQTY(dgmomptdgmomglljjsczxblb106.getMOMPLQTY().toString());
                }

                dgmomptdgmomglfgmpljlzbList.add(dgmomptdgmomglfgmpljlzb);

                Dgmomptdgmomglfgmpljlmxb dgmomptdgmomglfgmpljlmxb;
                for(Iterator var20 = dgmomptdgmomglljjsczxblb106List.iterator(); var20.hasNext(); dgmomptdgmomglfgmpljlmxbList.add(dgmomptdgmomglfgmpljlmxb)) {
                    Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb1061 = (Dgmomptdgmomglljjsczxblb106)var20.next();
                    dgmomptdgmomglfgmpljlmxb = new Dgmomptdgmomglfgmpljlmxb();
                    BeanUtils.copyProperties(dgmomptdgmomglljjsczxblb1061, dgmomptdgmomglfgmpljlmxb);
                    dgmomptdgmomglfgmpljlmxb.setID(dgmomptdgmomglljjsczxblb1061.getPBJLBMXID());
                    dgmomptdgmomglfgmpljlmxb.setBLJHID(dgmomptdgmomglljjsczxblb1061.getID());
                    dgmomptdgmomglfgmpljlmxb.setPLJLZBID(dgmomptdgmomglljjsczxblb1061.getPBJLBID());
                    dgmomptdgmomglfgmpljlmxb.setYCLXX("0");
                    dgmomptdgmomglfgmpljlmxb.setPLBL(dgmomptdgmomglljjsczxblb1061.getPLBL() + "");
                    if (dgmomptdgmomglljjsczxblb1061.getMOMWEIGHT() != null) {
                        dgmomptdgmomglfgmpljlmxb.setMOMWEIGHT(dgmomptdgmomglljjsczxblb1061.getMOMWEIGHT().toString());
                    }

                    if (dgmomptdgmomglljjsczxblb1061.getMOMBLQTY() != null) {
                        dgmomptdgmomglfgmpljlmxb.setMOMBLQTY(dgmomptdgmomglljjsczxblb1061.getMOMBLQTY().toString());
                    }

                    if (dgmomptdgmomglljjsczxblb1061.getMOMPLQTY() != null) {
                        dgmomptdgmomglfgmpljlmxb.setMOMPLQTY(dgmomptdgmomglljjsczxblb1061.getMOMPLQTY().toString());
                    }

                    if (dgmomptdgmomglljjsczxblb1061.getMOMBCPLQTY() != null) {
                        dgmomptdgmomglfgmpljlmxb.setBCSJPLQTY(dgmomptdgmomglljjsczxblb1061.getMOMBCPLQTY().toString());
                    }
                }
            }

            var11 = dgmomptdgmomglfgmpljlzbList.iterator();

            StringBuilder savemxbSql;
            int update;
            while(var11.hasNext()) {
                Dgmomptdgmomglfgmpljlzb dgmomptdgmomglfgmpljlzb = (Dgmomptdgmomglfgmpljlzb)var11.next();
                savemxbSql = PLGlSql.saveZbSql();
                update = JDBCUtils.update(conn, savemxbSql.toString(), new Object[]{dgmomptdgmomglfgmpljlzb.getID(), dgmomptdgmomglfgmpljlzb.getBLJHID(), dgmomptdgmomglfgmpljlzb.getMOMJOBNUMBER(), dgmomptdgmomglfgmpljlzb.getMOMPROJECTNAME(), dgmomptdgmomglfgmpljlzb.getMOMCOMPDRAWNAME(), dgmomptdgmomglfgmpljlzb.getMOMCOMPDRAWNO(), dgmomptdgmomglfgmpljlzb.getMOMMATERIAL(), dgmomptdgmomglfgmpljlzb.getMOMSPECIFICATION(), dgmomptdgmomglfgmpljlzb.getMOMWEIGHT(), dgmomptdgmomglfgmpljlzb.getMOMBLQTY(), dgmomptdgmomglfgmpljlzb.getMOMPLQTY(), dgmomptdgmomglfgmpljlzb.getPLFS(), dgmomptdgmomglfgmpljlzb.getPLBL(), dgmomptdgmomglfgmpljlzb.getMOMCREATEEDIT_CREATEDBY(), dgmomptdgmomglfgmpljlzb.getMOMCREATEEDIT_CREATEDON(), dgmomptdgmomglfgmpljlzb.getMOMDATASTATE(), dgmomptdgmomglfgmpljlzb.getWJMC1(), dgmomptdgmomglfgmpljlzb.getWJID1(), dgmomptdgmomglfgmpljlzb.getWJMC2(), dgmomptdgmomglfgmpljlzb.getWJID2(), dgmomptdgmomglfgmpljlzb.getYCLXX(), dgmomptdgmomglfgmpljlzb.getYCLBH(), dgmomptdgmomglfgmpljlzb.getYCLSL(), dgmomptdgmomglfgmpljlzb.getMOMBY1(), "人工手动排料"});
                if (update == 0) {
                    this.throwException("保存排料主表失败!!!", -1);
                }
            }

            var11 = dgmomptdgmomglfgmpljlmxbList.iterator();

            while(var11.hasNext()) {
                Dgmomptdgmomglfgmpljlmxb dgmomptdgmomglfgmpljlmxb = (Dgmomptdgmomglfgmpljlmxb)var11.next();
                savemxbSql = PLGlSql.savemxbSql();
                update = JDBCUtils.update(conn, savemxbSql.toString(), new Object[]{dgmomptdgmomglfgmpljlmxb.getID(), dgmomptdgmomglfgmpljlmxb.getBLJHID(), dgmomptdgmomglfgmpljlmxb.getMOMJOBNUMBER(), dgmomptdgmomglfgmpljlmxb.getMOMPROJECTNAME(), dgmomptdgmomglfgmpljlmxb.getMOMCOMPDRAWNAME(), dgmomptdgmomglfgmpljlmxb.getMOMCOMPDRAWNO(), dgmomptdgmomglfgmpljlmxb.getMOMMATERIAL(), dgmomptdgmomglfgmpljlmxb.getMOMSPECIFICATION(), dgmomptdgmomglfgmpljlmxb.getMOMWEIGHT(), dgmomptdgmomglfgmpljlmxb.getMOMBLQTY(), dgmomptdgmomglfgmpljlmxb.getMOMPLQTY(), dgmomptdgmomglfgmpljlmxb.getPLFS(), dgmomptdgmomglfgmpljlmxb.getPLBL(), dgmomptdgmomglfgmpljlmxb.getMOMCREATEEDIT_CREATEDBY(), dgmomptdgmomglfgmpljlmxb.getMOMCREATEEDIT_CREATEDON(), dgmomptdgmomglfgmpljlmxb.getMOMDATASTATE(), dgmomptdgmomglfgmpljlmxb.getWJMC1(), dgmomptdgmomglfgmpljlmxb.getWJID1(), dgmomptdgmomglfgmpljlmxb.getWJMC2(), dgmomptdgmomglfgmpljlmxb.getWJID2(), dgmomptdgmomglfgmpljlmxb.getYCLXX(), dgmomptdgmomglfgmpljlmxb.getYCLBH(), dgmomptdgmomglfgmpljlmxb.getYCLSL(), dgmomptdgmomglfgmpljlmxb.getPLJLZBID(), dgmomptdgmomglfgmpljlmxb.getBCSJPLQTY(), dgmomptdgmomglfgmpljlmxb.getPLXH(), dgmomptdgmomglfgmpljlmxb.getMOMBY5(), "人工手动排料"});
                if (update == 0) {
                    this.throwException("保存排料明细表失败!!!", -1);
                }
            }

            if (dgmomptdgmomglfgmpljlmxbList.size() > 0) {
                String pljlzbids = (String)dgmomptdgmomglfgmpljlmxbList.stream().map(Dgmomptdgmomglfgmpljlmxb::getPLJLZBID).collect(Collectors.joining(","));
                StringBuilder sql2 = PLGlSql.updatePlJlMxSql2(StringUtils.conversionDataForIn(pljlzbids));
                int updateCount2 = JDBCUtils.update(conn, sql2.toString(), new Object[0]);
                if (updateCount2 == 0) {
                    this.throwException("更新排料零件明细的完成状态失败！！", -1);
                }

                String[] split = pljlzbids.split(",");
                String[] var42 = split;
                int var43 = split.length;

                for(int var44 = 0; var44 < var43; ++var44) {
                    String s = var42[var44];
                    StringBuilder sql3 = PLGlSql.findNotWCPlJlMxSql(s);
                    List<Dgmomptdgmomglfgmpljlmxb> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlmxb.class, sql3.toString(), new Object[0]);
                    if (forList == null || forList.size() == 0) {
                        StringBuilder sql4 = PLGlSql.updatePlJlZbSql2(s);
                        int updateCount4 = JDBCUtils.update(conn, sql4.toString(), new Object[0]);
                        if (updateCount4 == 0) {
                            this.throwException("更新排料零件的完成状态失败！！", -1);
                        }
                    }
                }
            }

            conn.commit();
            AjaxResult var34 = AjaxResult.success("保存成功！");
            return var34;
        } catch (BaseRuntimeException var27) {
            var27.printStackTrace();
            JDBCUtils.dataRollback(conn);
            var4 = AjaxResult.error(var27.getAlterErrMessage());
            return var4;
        } catch (Exception var28) {
            var28.printStackTrace();
            JDBCUtils.dataRollback(conn);
            var4 = AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

        return var4;


//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            //参数校验
//            checkPlInfo(dgmomptdgmomglljjsczxblb106ListL);
//            List<Dgmomptdgmomglfgmpljlzb> dgmomptdgmomglfgmpljlzbList = new ArrayList<>();
//            List<Dgmomptdgmomglfgmpljlmxb> dgmomptdgmomglfgmpljlmxbList = new ArrayList<>();
//
//            for (Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglfgmpljlmxb : dgmomptdgmomglljjsczxblb106ListL) {
//                dgmomptdgmomglfgmpljlmxb.setMOMDATASTATE("0");
//                dgmomptdgmomglfgmpljlmxb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
//                dgmomptdgmomglfgmpljlmxb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
//            }
//
//
//            Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb1062 = dgmomptdgmomglljjsczxblb106ListL.get(0);
//            Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb = new Dgmomptdgmomglfgmpljlb();
//            BeanUtils.copyProperties(dgmomptdgmomglljjsczxblb1062, dgmomptdgmomglfgmpljlb);
//            String plbid = UUID.randomUUID().toString();
//            dgmomptdgmomglfgmpljlb.setID(plbid);
//            StringBuilder plzbSql = PLGlSql.saveplbSql();
//
//            int countPLB = JDBCUtils.update(conn, plzbSql.toString(),
//                    dgmomptdgmomglfgmpljlb.getID(), dgmomptdgmomglfgmpljlb.getMOMMATERIAL(), dgmomptdgmomglfgmpljlb.getMOMSPECIFICATION(),
//                    dgmomptdgmomglfgmpljlb.getMOMCREATEEDIT_CREATEDBY(), dgmomptdgmomglfgmpljlb.getMOMCREATEEDIT_CREATEDON(), dgmomptdgmomglfgmpljlb.getMOMDATASTATE(),
//                    dgmomptdgmomglfgmpljlb.getWJMC1(), dgmomptdgmomglfgmpljlb.getWJID1(), dgmomptdgmomglfgmpljlb.getWJMC2(),
//                    dgmomptdgmomglfgmpljlb.getWJID2(), dgmomptdgmomglfgmpljlb.getYCLXX(), dgmomptdgmomglfgmpljlb.getYCLBH(),
//                    dgmomptdgmomglfgmpljlb.getYCLSL(),"人工手动排料");
//            if (countPLB == 0) {
//                throwException("新增排料表失败!!!", -1);
//            }
//            //封装排料记录主表和明细表；
//            //按照排料记录主表ID分组；
//            Map<String, List<Dgmomptdgmomglljjsczxblb106>> pljlList = dgmomptdgmomglljjsczxblb106ListL.stream().collect(Collectors.groupingBy(Dgmomptdgmomglljjsczxblb106::getID));
//            for (String s : pljlList.keySet()) {
//                List<Dgmomptdgmomglljjsczxblb106> dgmomptdgmomglljjsczxblb106List = pljlList.get(s);
//                Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106 = dgmomptdgmomglljjsczxblb106List.get(0);
//                //备料计划的ID
//                String id = dgmomptdgmomglljjsczxblb106.getID();
//
//                String yclsl = dgmomptdgmomglljjsczxblb106.getMOMBY7();
//
//                StringBuilder updateBljh = PLGlSql.updateBljhSql(yclsl, id);
//                int countBL = JDBCUtils.update(conn, updateBljh.toString());
//                if (countBL == 0) {
//                    throwException("更新备料计划的排料数量失败!!!", -1);
//                }
//                //封装主表
//                Dgmomptdgmomglfgmpljlzb dgmomptdgmomglfgmpljlzb = new Dgmomptdgmomglfgmpljlzb();
//                BeanUtils.copyProperties(dgmomptdgmomglljjsczxblb106, dgmomptdgmomglfgmpljlzb);
//                dgmomptdgmomglfgmpljlzb.setID(dgmomptdgmomglljjsczxblb106.getPBJLBID());
//                dgmomptdgmomglfgmpljlzb.setBLJHID(dgmomptdgmomglljjsczxblb106.getID());
//                dgmomptdgmomglfgmpljlzb.setMOMBY1(plbid);
//                dgmomptdgmomglfgmpljlzb.setPLBL(dgmomptdgmomglljjsczxblb106.getPLBL() + "");
//
//                if (dgmomptdgmomglljjsczxblb106.getMOMWEIGHT() != null) {
//                    dgmomptdgmomglfgmpljlzb.setMOMWEIGHT(dgmomptdgmomglljjsczxblb106.getMOMWEIGHT().toString());
//                }
//                if (dgmomptdgmomglljjsczxblb106.getMOMBLQTY() != null) {
//                    dgmomptdgmomglfgmpljlzb.setMOMBLQTY(dgmomptdgmomglljjsczxblb106.getMOMBLQTY().toString());
//                }
//                if (dgmomptdgmomglljjsczxblb106.getMOMPLQTY() != null) {
//                    dgmomptdgmomglfgmpljlzb.setMOMPLQTY(dgmomptdgmomglljjsczxblb106.getMOMPLQTY().toString());
//                }
//
//
//                dgmomptdgmomglfgmpljlzbList.add(dgmomptdgmomglfgmpljlzb);
//                //封装明细表；
//                for (Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb1061 : dgmomptdgmomglljjsczxblb106List) {
//                    Dgmomptdgmomglfgmpljlmxb dgmomptdgmomglfgmpljlmxb = new Dgmomptdgmomglfgmpljlmxb();
//                    BeanUtils.copyProperties(dgmomptdgmomglljjsczxblb1061, dgmomptdgmomglfgmpljlmxb);
//                    dgmomptdgmomglfgmpljlmxb.setID(dgmomptdgmomglljjsczxblb1061.getPBJLBMXID());
//                    dgmomptdgmomglfgmpljlmxb.setBLJHID(dgmomptdgmomglljjsczxblb1061.getID());
//                    dgmomptdgmomglfgmpljlmxb.setPLJLZBID(dgmomptdgmomglljjsczxblb1061.getPBJLBID());
//                    dgmomptdgmomglfgmpljlmxb.setYCLXX("0");
//                    dgmomptdgmomglfgmpljlmxb.setPLBL(dgmomptdgmomglljjsczxblb1061.getPLBL() + "");
//
//
//                    if (dgmomptdgmomglljjsczxblb1061.getMOMWEIGHT() != null) {
//                        dgmomptdgmomglfgmpljlmxb.setMOMWEIGHT(dgmomptdgmomglljjsczxblb1061.getMOMWEIGHT().toString());
//                    }
//                    if (dgmomptdgmomglljjsczxblb1061.getMOMBLQTY() != null) {
//                        dgmomptdgmomglfgmpljlmxb.setMOMBLQTY(dgmomptdgmomglljjsczxblb1061.getMOMBLQTY().toString());
//                    }
//                    if (dgmomptdgmomglljjsczxblb1061.getMOMPLQTY() != null) {
//                        dgmomptdgmomglfgmpljlmxb.setMOMPLQTY(dgmomptdgmomglljjsczxblb1061.getMOMPLQTY().toString());
//                    }
//
//                    if (dgmomptdgmomglljjsczxblb1061.getMOMBCPLQTY() != null) {
//                        dgmomptdgmomglfgmpljlmxb.setBCSJPLQTY(dgmomptdgmomglljjsczxblb1061.getMOMBCPLQTY().toString());
//                    }
//
//
//                    dgmomptdgmomglfgmpljlmxbList.add(dgmomptdgmomglfgmpljlmxb);
//                }
//            }
//            //保存排料主表
//            for (Dgmomptdgmomglfgmpljlzb dgmomptdgmomglfgmpljlzb : dgmomptdgmomglfgmpljlzbList) {
//                StringBuilder saveZbSql = PLGlSql.saveZbSql();
//                int update = JDBCUtils.update(conn, saveZbSql.toString(),
//                        dgmomptdgmomglfgmpljlzb.getID(), dgmomptdgmomglfgmpljlzb.getBLJHID(), dgmomptdgmomglfgmpljlzb.getMOMJOBNUMBER(),
//                        dgmomptdgmomglfgmpljlzb.getMOMPROJECTNAME(), dgmomptdgmomglfgmpljlzb.getMOMCOMPDRAWNAME(), dgmomptdgmomglfgmpljlzb.getMOMCOMPDRAWNO(),
//                        dgmomptdgmomglfgmpljlzb.getMOMMATERIAL(), dgmomptdgmomglfgmpljlzb.getMOMSPECIFICATION(), dgmomptdgmomglfgmpljlzb.getMOMWEIGHT(),
//                        dgmomptdgmomglfgmpljlzb.getMOMBLQTY(), dgmomptdgmomglfgmpljlzb.getMOMPLQTY(), dgmomptdgmomglfgmpljlzb.getPLFS(),
//                        dgmomptdgmomglfgmpljlzb.getPLBL(), dgmomptdgmomglfgmpljlzb.getMOMCREATEEDIT_CREATEDBY(), dgmomptdgmomglfgmpljlzb.getMOMCREATEEDIT_CREATEDON(),
//                        dgmomptdgmomglfgmpljlzb.getMOMDATASTATE(), dgmomptdgmomglfgmpljlzb.getWJMC1(), dgmomptdgmomglfgmpljlzb.getWJID1(),
//                        dgmomptdgmomglfgmpljlzb.getWJMC2(), dgmomptdgmomglfgmpljlzb.getWJID2(), dgmomptdgmomglfgmpljlzb.getYCLXX(),
//                        dgmomptdgmomglfgmpljlzb.getYCLBH(), dgmomptdgmomglfgmpljlzb.getYCLSL(), dgmomptdgmomglfgmpljlzb.getMOMBY1(),"人工手动排料");
//                if (update == 0) {
//                    throwException("保存排料主表失败!!!", -1);
//                }
//            }
//            //保存排料明细表
//            for (Dgmomptdgmomglfgmpljlmxb dgmomptdgmomglfgmpljlmxb : dgmomptdgmomglfgmpljlmxbList) {
//                StringBuilder savemxbSql = PLGlSql.savemxbSql();
//                int update = JDBCUtils.update(conn, savemxbSql.toString(),
//                        dgmomptdgmomglfgmpljlmxb.getID(), dgmomptdgmomglfgmpljlmxb.getBLJHID(), dgmomptdgmomglfgmpljlmxb.getMOMJOBNUMBER(),
//                        dgmomptdgmomglfgmpljlmxb.getMOMPROJECTNAME(), dgmomptdgmomglfgmpljlmxb.getMOMCOMPDRAWNAME(), dgmomptdgmomglfgmpljlmxb.getMOMCOMPDRAWNO(),
//                        dgmomptdgmomglfgmpljlmxb.getMOMMATERIAL(), dgmomptdgmomglfgmpljlmxb.getMOMSPECIFICATION(), dgmomptdgmomglfgmpljlmxb.getMOMWEIGHT(),
//                        dgmomptdgmomglfgmpljlmxb.getMOMBLQTY(), dgmomptdgmomglfgmpljlmxb.getMOMPLQTY(), dgmomptdgmomglfgmpljlmxb.getPLFS(),
//                        dgmomptdgmomglfgmpljlmxb.getPLBL(), dgmomptdgmomglfgmpljlmxb.getMOMCREATEEDIT_CREATEDBY(), dgmomptdgmomglfgmpljlmxb.getMOMCREATEEDIT_CREATEDON(),
//                        dgmomptdgmomglfgmpljlmxb.getMOMDATASTATE(), dgmomptdgmomglfgmpljlmxb.getWJMC1(), dgmomptdgmomglfgmpljlmxb.getWJID1(),
//                        dgmomptdgmomglfgmpljlmxb.getWJMC2(), dgmomptdgmomglfgmpljlmxb.getWJID2(), dgmomptdgmomglfgmpljlmxb.getYCLXX(), dgmomptdgmomglfgmpljlmxb.getYCLBH(),
//                        dgmomptdgmomglfgmpljlmxb.getYCLSL(), dgmomptdgmomglfgmpljlmxb.getPLJLZBID(), dgmomptdgmomglfgmpljlmxb.getBCSJPLQTY(), dgmomptdgmomglfgmpljlmxb.getPLXH(),
//                        dgmomptdgmomglfgmpljlmxb.getMOMBY5(),"人工手动排料");
//                if (update == 0) {
//                    throwException("保存排料明细表失败!!!", -1);
//                }
//            }
//
//            if (dgmomptdgmomglfgmpljlmxbList.size() > 0) {
//                //判断本次排料是否完成；
//                String pljlzbids = dgmomptdgmomglfgmpljlmxbList.stream().map(Dgmomptdgmomglfgmpljlmxb::getPLJLZBID).collect(Collectors.joining(","));
//                //更新排料进度；
//                //本次计划排料量和累计已排料数量相同，说明排料完成；
//                StringBuilder sql2 = PLGlSql.updatePlJlMxSql2(StringUtils.conversionDataForIn(pljlzbids));
//                int updateCount2 = JDBCUtils.update(conn, sql2.toString());
//                if (updateCount2 == 0) {
//                    throwException("更新排料零件明细的完成状态失败！！", -1);
//                }
//                //本次分体或者整体排料下的零件明细全部完成才算本次排料完成；
//                String[] split = pljlzbids.split(",");
//                for (String s : split) {
//                    StringBuilder sql3 = PLGlSql.findNotWCPlJlMxSql(s);
//                    List<Dgmomptdgmomglfgmpljlmxb> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlmxb.class, sql3.toString());
//                    if (forList == null || forList.size() == 0) {
//                        //已完成排料;
//                        StringBuilder sql4 = PLGlSql.updatePlJlZbSql2(s);
//                        int updateCount4 = JDBCUtils.update(conn, sql4.toString());
//                        if (updateCount4 == 0) {
//                            throwException("更新排料零件的完成状态失败！！", -1);
//                        }
//                    }
//                }
//            }
//            conn.commit();
//            return AjaxResult.success("保存成功！");
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
    }

    private void checkPlInfo(List<Dgmomptdgmomglljjsczxblb106> dgmomptdgmomglljjsczxblb106ListL) throws BaseException {
        if (dgmomptdgmomglljjsczxblb106ListL == null || dgmomptdgmomglljjsczxblb106ListL.size() == 0) {
            throwException("请求参数为空!!!", -1);
        }
    }


//    /**
//     * 排料记录保存
//     */
//    public AjaxResult savePlJlInfoList(List<PLGlJlInfo> plGlJlInfoList111,String yclxx,String yclbh,
//                                       String wjmc1,String wjid1,
//                                       String wjmc2,String wjid2,
//                                       String pbth,String yclplnumber) {
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            String pljl = UUID.randomUUID().toString();
//            //参数校验；
//            if(plGlJlInfoList111 == null || plGlJlInfoList111.size() == 0){
//                throwException("请求参数为空!!!", -1);
//            }
//            //分组；
//            Map<String, List<PLGlJlInfo>> collect = plGlJlInfoList111.stream().collect(Collectors.groupingBy(PLGlJlInfo::getCOMPONENTORDERBATCHID));
//            for (String s : collect.keySet()) {
//                List<PLGlJlInfo> plGlJlInfoList = collect.get(s);
//                Integer pbcs = plGlJlInfoList.get(0).getPBCS();
//                //是否为第一次排版;
//                if(pbcs == 0){
//                    //第一次排
//                    //不区分分体排版和整体排版，数据校验后直接保存；
//                    for (PLGlJlInfo plGlJlInfo : plGlJlInfoList) {
//                        BigDecimal bcqty = plGlJlInfo.getBCQTY();
//                        if(bcqty == null){
//                            bcqty = new BigDecimal("0");
//                        }
//                        plGlJlInfo.setBCQTY(bcqty);
//                        if(plGlJlInfo.getPLNUMBER() == null || plGlJlInfo.getPLNUMBER().equals("")){
//                            throwException("排料编号不能为空!!!", -1);
//                        }
//                    }
//                    //更新已排料数量；
//                    for (PLGlJlInfo plGlJlInfo : plGlJlInfoList) {
//
//                        plGlJlInfo.setYPQTY(plGlJlInfo.getBCQTY());
//                        plGlJlInfo.setID(UUID.randomUUID().toString());
//                        plGlJlInfo.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
//                        plGlJlInfo.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
//                        plGlJlInfo.setMOMDATASTATE("0");
//                    }
//                    //批量保存数据；
//                    for (PLGlJlInfo plGlJlInfo : plGlJlInfoList) {
//                        StringBuilder sql_update = PLGlSql.insertPLGlJlInfoSql();
//                        int updateNumber = JDBCUtils.update(conn, sql_update.toString(),
//                                plGlJlInfo.getID(),plGlJlInfo.getMOMCREATEEDIT_CREATEDBY(),plGlJlInfo.getMOMCREATEEDIT_CREATEDON(),
//                                plGlJlInfo.getMOMDATASTATE(),plGlJlInfo.getCOMPONENTORDERBATCHID(),plGlJlInfo.getCOMPONENTGID(),
//                                plGlJlInfo.getQTY(),plGlJlInfo.getYPQTY(),plGlJlInfo.getBCQTY(),plGlJlInfo.getPLNUMBER(),plGlJlInfo.getPBSTYLE(),
//                                plGlJlInfo.getPBBL(),plGlJlInfo.getBZ(),yclxx,yclbh,
//                                wjmc1,wjid1,wjmc2,wjid2,pbth,pljl,plGlJlInfo.getPARTORDERPLANID(),plGlJlInfo.getMRL(),yclplnumber);
//                        if (updateNumber == 0) {
//                            throwException("新增排料记录数据异常【sql】！", -1);
//                        }
//                    }
//                    //批量更新分批订单的排料方式和排料比例；
//                    StringBuilder sql_update_batch_order = PLGlSql.updateBatchNumber(plGlJlInfoList.get(0));
//                    int update_batch_order_number = JDBCUtils.update(conn, sql_update_batch_order.toString());
//                    if (update_batch_order_number == 0) {
//                        throwException("更新分批订单数据异常【sql】！", -1);
//                    }
//                    //更新排版数量；
//                    if(plGlJlInfoList.get(0).getPBSTYLE().equals("1")){
//                        //整体排版（1条数据）
//                        //更新数量;
//                        StringBuilder sql_update_batch_order111 = PLGlSql.updateBatchNumber111(plGlJlInfoList.get(0));
//                        int update_batch_order_number111 = JDBCUtils.update(conn, sql_update_batch_order111.toString());
//                        if (update_batch_order_number111 == 0) {
//                            throwException("更新分批订单数据异常【sql】！", -1);
//                        }
//                    }
//                    //更新排版数量；
//                    if(plGlJlInfoList.get(0).getPBSTYLE().equals("0")){
//                        //分体排版（多条数据）
//                        //更新数量;
//                        BigDecimal yplsl = new BigDecimal("0");
//                        for (PLGlJlInfo glJlInfo : plGlJlInfoList) {
//                            BigDecimal bcqty = glJlInfo.getBCQTY();
//                            yplsl = new BigDecimal(""+(yplsl.intValue() + bcqty.intValue()));
//                        }
//                        StringBuilder sql_update_batch_order222 = PLGlSql.updateBatchNumber222(plGlJlInfoList.get(0).getCOMPONENTORDERBATCHID(),yplsl);
//                        int update_batch_order_number222 = JDBCUtils.update(conn, sql_update_batch_order222.toString());
//                        if (update_batch_order_number222 == 0) {
//                            throwException("更新分批订单数据异常【sql】！", -1);
//                        }
//                    }
//
//                }else{
//                    //多次排料;
//                    //根据分批订单ID+编码查询历史排料数量+排料类型
//                    for (PLGlJlInfo plGlJlInfo : plGlJlInfoList) {
//                        String componentorderbatchid = plGlJlInfo.getCOMPONENTORDERBATCHID();
//                        String plnumber = plGlJlInfo.getPLNUMBER();
//                        String pbstyle = plGlJlInfo.getPBSTYLE();
//                        StringBuilder pljl_sql = PLGlSql.findPLGlJlInfoSql(componentorderbatchid,plnumber,pbstyle);
//                        List<PLGlJlInfo> forList = JDBCUtils.getForList(conn, PLGlJlInfo.class, pljl_sql.toString());
//                        BigDecimal yplsl = new BigDecimal("0");
//                        for (PLGlJlInfo glJlInfo : forList) {
//                            BigDecimal bcqty = glJlInfo.getBCQTY();
//                            yplsl = new BigDecimal(""+(yplsl.intValue() + bcqty.intValue()));
//                        }
//                        yplsl = new BigDecimal(""+(yplsl.intValue() + plGlJlInfo.getBCQTY().intValue()));
//                        plGlJlInfo.setYPQTY(yplsl);
//
//                        plGlJlInfo.setID(UUID.randomUUID().toString());
//                        plGlJlInfo.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
//                        plGlJlInfo.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
//                        plGlJlInfo.setMOMDATASTATE("0");
//                    }
//                    //批量更新分批订单的排料方式和排料比例；
//                    StringBuilder sql_update_batch_order = PLGlSql.updateBatchNumber(plGlJlInfoList.get(0));
//                    int update_batch_order_number = JDBCUtils.update(conn, sql_update_batch_order.toString());
//                    if (update_batch_order_number == 0) {
//                        throwException("更新分批订单数据异常【sql】！", -1);
//                    }
//                    //保存排料记录
//                    for (PLGlJlInfo plGlJlInfo : plGlJlInfoList) {
//                        StringBuilder sql_update = PLGlSql.insertPLGlJlInfoSql();
//                        int updateNumber = JDBCUtils.update(conn, sql_update.toString(),
//                                plGlJlInfo.getID(),plGlJlInfo.getMOMCREATEEDIT_CREATEDBY(),plGlJlInfo.getMOMCREATEEDIT_CREATEDON(),
//                                plGlJlInfo.getMOMDATASTATE(),plGlJlInfo.getCOMPONENTORDERBATCHID(),plGlJlInfo.getCOMPONENTGID(),
//                                plGlJlInfo.getQTY(),plGlJlInfo.getYPQTY(),plGlJlInfo.getBCQTY(),plGlJlInfo.getPLNUMBER(),plGlJlInfo.getPBSTYLE(),
//                                plGlJlInfo.getPBBL(),plGlJlInfo.getBZ(),yclxx,yclbh,
//                                wjmc1,wjid1,wjmc2,wjid2,pbth,pljl,plGlJlInfo.getPARTORDERPLANID(),plGlJlInfo.getMRL(),yclplnumber);
//                        if (updateNumber == 0) {
//                            throwException("新增排料记录数据异常【sql】！", -1);
//                        }
//                    }
//                    //更新排版数量；
//                    if(plGlJlInfoList.get(0).getPBSTYLE().equals("1")){
//                        plGlJlInfoList.get(0).setBCQTY(plGlJlInfoList.get(0).getYPQTY());
//                        //整体排版（1条数据）
//                        //更新数量;
//                        StringBuilder sql_update_batch_order111 = PLGlSql.updateBatchNumber111(plGlJlInfoList.get(0));
//                        int update_batch_order_number111 = JDBCUtils.update(conn, sql_update_batch_order111.toString());
//                        if (update_batch_order_number111 == 0) {
//                            throwException("更新分批订单数据异常【sql】！", -1);
//                        }
//                    }
//                    //更新排版数量；
//                    if(plGlJlInfoList.get(0).getPBSTYLE().equals("0")){
//                        //分体排版（多条数据）
//                        //更新数量;
//                        StringBuilder pljl_sql = PLGlSql.findPLGlJlInfoSql(plGlJlInfoList.get(0).getCOMPONENTORDERBATCHID(),null,null);
//                        List<PLGlJlInfo> forList = JDBCUtils.getForList(conn, PLGlJlInfo.class, pljl_sql.toString());
//                        BigDecimal yplsl = new BigDecimal("0");
//                        for (PLGlJlInfo glJlInfo : forList) {
//                            BigDecimal bcqty = glJlInfo.getBCQTY();
//                            yplsl = new BigDecimal(""+(yplsl.intValue() + bcqty.intValue()));
//                        }
//                        StringBuilder sql_update_batch_order222 = PLGlSql.updateBatchNumber222(plGlJlInfoList.get(0).getCOMPONENTORDERBATCHID(),yplsl);
//                        int update_batch_order_number222 = JDBCUtils.update(conn, sql_update_batch_order222.toString());
//                        if (update_batch_order_number222 == 0) {
//                            throwException("更新分批订单数据异常【sql】！", -1);
//                        }
//                    }
//                }
//
//                //更新部件订单的排料状态；
//                StringBuilder sql_update_bj_order444 = PLGlSql.updateBjOrderId(plGlJlInfoList.get(0).getPARTORDERPLANID());
//                int sql_update_bj_number444 = JDBCUtils.update(conn, sql_update_bj_order444.toString());
//                if (sql_update_bj_number444 == 0) {
//                    throwException("更新部件订单数据异常【sql】！", -1);
//                }
//
//            }
//            conn.commit();
//            return AjaxResult.success("保存成功！");
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
//    }


    /**
     *
     * 保存106排料结果（父子孙三层结构）
     * 父表：排料记录表(DGMOMPTDGMOMGLFGMPLJLB)
     * 子表：排料记录主表(DGMOMPTDGMOMGLFGMPLJLZB)
     * 孙表：排料记录明细表(DGMOMPTDGMOMGLFGMPLJLMXB)
     *
     */
    public AjaxResult savePlJlInfoNew(SavePlJlRequest request) {


        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (request == null || request.getPLJLBINFO() == null || request.getPLJLZBLIST() == null || request.getPLJLZBLIST().isEmpty()) {
                this.throwException("请求参数为空!!!", -1);
            }

            SavePlJlRequest.PlJlbInfo plJlbInfo = request.getPLJLBINFO();
            List<SavePlJlRequest.PlJlzbInfo> plJlzbList = request.getPLJLZBLIST();
            String plbId = UUID.randomUUID().toString();
            String currentUser = "下料软件";
            Timestamp currentDate = new Timestamp(System.currentTimeMillis());
            StringBuilder savePlbSql = PLGlSql.savePlJlbSqlNew();
            int countPLB = JDBCUtils.update(conn, savePlbSql.toString(), new Object[]{plbId, plJlbInfo.getMOMMATERIAL(), plJlbInfo.getMOMSPECIFICATION(), currentUser, currentDate, "0", plJlbInfo.getWJMC1(), plJlbInfo.getWJID1(), plJlbInfo.getWJMC2(), plJlbInfo.getWJID2(), plJlbInfo.getYCLXX(), plJlbInfo.getYCLBH(), plJlbInfo.getYCLSL(), "下料软件排料"});
            if (countPLB == 0) {
                this.throwException("新增排料表失败!!!", -1);
            }

            Iterator var10 = plJlzbList.iterator();

            while(var10.hasNext()) {
                SavePlJlRequest.PlJlzbInfo plJlzbInfo = (SavePlJlRequest.PlJlzbInfo)var10.next();
                if (StringUtils.isEmpty(plJlzbInfo.getBLJHID())) {
                    this.throwException("备料计划ID不能为空!!!", -1);
                }

                String zbId = UUID.randomUUID().toString();
                String bljhid = plJlzbInfo.getBLJHID();
                String plfs = plJlzbInfo.getPLFS();
                String plbl = plJlzbInfo.getPLBL();
                String momby6;
                if ("0".equals(plfs)) {
                    List<SavePlJlRequest.PlJlmxbInfo> plJlmxbList = plJlzbInfo.getPLJLMXBLIST();
                    if (plJlmxbList != null && !plJlmxbList.isEmpty()) {
                        momby6 = ((SavePlJlRequest.PlJlmxbInfo)plJlmxbList.get(0)).getBCSJPLQTY();
                        plJlzbInfo.setMOMPLQTY(momby6);
                        ((SavePlJlRequest.PlJlmxbInfo)plJlmxbList.get(0)).setMOMPLQTY(momby6);
                    }
                }

                if ("0".equals(plfs) && (plbl == null || !plbl.equals("1"))) {
                    this.throwException("整体排料时，排料比例必须为1!!!", -1);
                }

                boolean plModeExists = false;
                momby6 = "下料软件排料";
                StringBuilder saveZbSql;
                if (!"0".equals(plfs)) {
                    saveZbSql = PLGlSql.checkPlModeExistSql(bljhid, plfs, plbl);
                    List<Dgmomptdgmomglfgmpljlzb> existPlModeList = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlzb.class, saveZbSql.toString());
                    plModeExists = existPlModeList != null && !existPlModeList.isEmpty();
                }

                if ("0".equals(plfs) || !plModeExists) {
                    String momplqty = plJlzbInfo.getMOMPLQTY();
                    StringBuilder updateBljhSql = PLGlSql.updateBljhSql(momplqty, bljhid);
                    int countBL = JDBCUtils.update(conn, updateBljhSql.toString());
                    if (countBL == 0) {
                        this.throwException("更新备料计划的排料数量失败!!!", -1);
                    }
                }

                saveZbSql = PLGlSql.saveZbSqlNew();
                int countZB = JDBCUtils.update(conn, saveZbSql.toString(), new Object[]{zbId, plJlzbInfo.getBLJHID(), plJlzbInfo.getMOMJOBNUMBER(), plJlzbInfo.getMOMPROJECTNAME(), plJlzbInfo.getMOMCOMPDRAWNAME(), plJlzbInfo.getMOMCOMPDRAWNO(), plJlzbInfo.getMOMMATERIAL(), plJlzbInfo.getMOMSPECIFICATION(), plJlzbInfo.getMOMWEIGHT(), plJlzbInfo.getMOMBLQTY(), plJlzbInfo.getMOMPLQTY(), plJlzbInfo.getPLFS(), plJlzbInfo.getPLBL(), currentUser, currentDate, "0", plJlbInfo.getWJMC1(), plJlbInfo.getWJID1(), plJlbInfo.getWJMC2(), plJlbInfo.getWJID2(), plJlbInfo.getYCLXX(), plJlbInfo.getYCLBH(), plJlbInfo.getYCLSL(), plbId, momby6});
                if (countZB == 0) {
                    this.throwException("保存排料主表失败!!!", -1);
                }

                List<SavePlJlRequest.PlJlmxbInfo> plJlmxbList = plJlzbInfo.getPLJLMXBLIST();
                if (plJlmxbList == null || plJlmxbList.isEmpty()) {
                    this.throwException("排料明细表列表不能为空!!!", -1);
                }

                Iterator var21 = plJlmxbList.iterator();

                while(var21.hasNext()) {
                    SavePlJlRequest.PlJlmxbInfo plJlmxbInfo = (SavePlJlRequest.PlJlmxbInfo)var21.next();
                    int momplqty = Integer.parseInt(plJlmxbInfo.getMOMPLQTY());
                    Integer alreadySavedBcsjplqty = 0;
                    StringBuilder findPlModeMomplqtySql = PLGlSql.findPlModeMomplqtySql(bljhid, plfs, plbl, plJlmxbInfo.getPLXH());
                    List<SavePlJlRequest.PlJlmxbInfo> momplqtyList = JDBCUtils.getForList(conn, SavePlJlRequest.PlJlmxbInfo.class, findPlModeMomplqtySql.toString(), new Object[0]);
                    if (momplqtyList != null && !momplqtyList.isEmpty()) {
                        StringBuilder sumBcsjplqtySql = PLGlSql.sumBcsjplqtyByPlModeSql(bljhid, plfs, plbl, plJlmxbInfo.getPLXH());
                        alreadySavedBcsjplqty = Integer.parseInt(JDBCUtils.getValue(conn, sumBcsjplqtySql.toString(), new Object[0]).toString());
                    } else {
                        alreadySavedBcsjplqty = 0;
                    }

                    int currentRequestBcsjplqty = Integer.parseInt(plJlmxbInfo.getBCSJPLQTY());
                    int totalBcsjplqty;
                    if (plfs.equals("0")) {
                        totalBcsjplqty = alreadySavedBcsjplqty;
                        if (totalBcsjplqty > Integer.parseInt(plJlmxbInfo.getMOMBLQTY())) {
                            this.throwException("[整体排料和已占用的分体排料和（" + totalBcsjplqty + "）超过任务量（" + Integer.parseInt(plJlmxbInfo.getMOMBLQTY()) + "）！历史已保存：" + alreadySavedBcsjplqty + "，本次请求：" + currentRequestBcsjplqty + "]", -1);
                        }
                    } else {
                        totalBcsjplqty = alreadySavedBcsjplqty + currentRequestBcsjplqty;
                        if (totalBcsjplqty > momplqty) {
                            this.throwException("[该排料模式的实际排料数量总和（" + totalBcsjplqty + "）超过任务量（" + momplqty + "）！历史已保存：" + alreadySavedBcsjplqty + "，本次请求：" + currentRequestBcsjplqty + "]", -1);
                        }
                    }

                    if (StringUtils.isEmpty(plJlmxbInfo.getMOMBY5())) {
                        this.throwException("分拼号不能为空!!!", -1);
                    }

                    String mxbId = UUID.randomUUID().toString();
                    StringBuilder saveMxbSql = PLGlSql.saveMxbSqlNew();
                    int countMXB = JDBCUtils.update(conn, saveMxbSql.toString(), new Object[]{mxbId, plJlzbInfo.getBLJHID(), plJlmxbInfo.getMOMJOBNUMBER(), plJlmxbInfo.getMOMPROJECTNAME(), plJlmxbInfo.getMOMCOMPDRAWNAME(), plJlmxbInfo.getMOMCOMPDRAWNO(), plJlmxbInfo.getMOMMATERIAL(), plJlmxbInfo.getMOMSPECIFICATION(), plJlmxbInfo.getMOMWEIGHT(), plJlmxbInfo.getMOMBLQTY(), plJlmxbInfo.getMOMPLQTY(), plJlmxbInfo.getPLFS(), plJlmxbInfo.getPLBL(), currentUser, currentDate, "0", plJlbInfo.getWJMC1(), plJlbInfo.getWJID1(), plJlbInfo.getWJMC2(), plJlbInfo.getWJID2(), plJlbInfo.getYCLXX(), plJlbInfo.getYCLBH(), plJlbInfo.getYCLSL(), zbId, plJlmxbInfo.getBCSJPLQTY(), plJlmxbInfo.getPLXH(), plJlmxbInfo.getMOMBY5(), momby6});
                    if (countMXB == 0) {
                        this.throwException("保存排料明细表失败!!!", -1);
                    }
                }
            }


            this.throwException("=============================================!!!", -1);
            conn.commit();
            AjaxResult var39 = AjaxResult.success("保存成功！");
            return var39;
        } catch (BaseRuntimeException var35) {
            var35.printStackTrace();
            JDBCUtils.dataRollback(conn);
            var4 = AjaxResult.error(var35.getAlterErrMessage());
        } catch (Exception var36) {
            var36.printStackTrace();
            JDBCUtils.dataRollback(conn);
            var4 = AjaxResult.error("系统未知异常，联系管理员！！！");
            return var4;
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

        return var4;



//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            // 参数校验
//            if (request == null || request.getPLJLBINFO() == null ||
//                request.getPLJLZBLIST() == null || request.getPLJLZBLIST().isEmpty()) {
//                throwException("请求参数为空!!!", -1);
//            }
//            SavePlJlRequest.PlJlbInfo plJlbInfo = request.getPLJLBINFO();
//            List<SavePlJlRequest.PlJlzbInfo> plJlzbList = request.getPLJLZBLIST();
//            // 生成父表ID
//            String plbId = UUID.randomUUID().toString();
//            String currentUser = "下料软件";
//            java.sql.Date currentDate = new java.sql.Date(new Date().getTime());
//            // 注意：父表的momby6需要在所有子表处理完后再统一更新
//            // 这里先保存父表基础信息
//            // 1. 保存父表（排料记录表）
//            StringBuilder savePlbSql = PLGlSql.savePlJlbSqlNew();
//            int countPLB = JDBCUtils.update(conn, savePlbSql.toString(),
//                    plbId,
//                    plJlbInfo.getMOMMATERIAL(),
//                    plJlbInfo.getMOMSPECIFICATION(),
//                    currentUser,
//                    currentDate,
//                    "0", // MOMDATASTATE
//                    plJlbInfo.getWJMC1(),
//                    plJlbInfo.getWJID1(),
//                    plJlbInfo.getWJMC2(),
//                    plJlbInfo.getWJID2(),
//                    plJlbInfo.getYCLXX(),
//                    plJlbInfo.getYCLBH(),
//                    plJlbInfo.getYCLSL(),
//                    "下料软件排料"); // MOMBY6 - 初始为null，后续根据子表情况更新
//            if (countPLB == 0) {
//                throwException("新增排料表失败!!!", -1);
//            }
//            // 2. 遍历子表列表
//            for (SavePlJlRequest.PlJlzbInfo plJlzbInfo : plJlzbList) {
//                // 校验子表必填字段
//                if (StringUtils.isEmpty(plJlzbInfo.getBLJHID())) {
//                    throwException("备料计划ID不能为空!!!", -1);
//                }
//                // 生成子表ID
//                String zbId = UUID.randomUUID().toString();
//                // 获取排料参数
//                String bljhid = plJlzbInfo.getBLJHID();
//                String plfs = plJlzbInfo.getPLFS();
//                String plbl = plJlzbInfo.getPLBL();
//
//                // 2.3.1 如果是整体排料，将孙表的BCSJPLQTY作为子表的MOMPLQTY
//                if ("0".equals(plfs)) {
//                    List<SavePlJlRequest.PlJlmxbInfo> plJlmxbList = plJlzbInfo.getPLJLMXBLIST();
//                    if (plJlmxbList != null && !plJlmxbList.isEmpty()) {
//                        // 整体排料时，取第一个孙表的BCSJPLQTY作为子表的MOMPLQTY
//                        String bcsjplqty = plJlmxbList.get(0).getBCSJPLQTY();
//                        plJlzbInfo.setMOMPLQTY(bcsjplqty);
//                        plJlmxbList.get(0).setMOMPLQTY(bcsjplqty);
//                    }
//                }
//
//                // 2.1 整体排料校验：排料比例必须是1
//                if ("0".equals(plfs)) {
//                    if (plbl == null || !plbl.equals("1")) {
//                        throwException("整体排料时，排料比例必须为1!!!", -1);
//                    }
//                }
//
//                // 2.2 检查该排料模式是否已存在（根据bljhid、plfs、plbl查询）
//                // 注意：整体排料不检查模式是否存在，直接更新备料计划
//                boolean plModeExists = false;
//                String momby6 = "下料软件排料";
//                if (!"0".equals(plfs)) {
//                    // 只有分体排料才检查排料模式是否存在
//                    StringBuilder checkPlModeExistSql = PLGlSql.checkPlModeExistSql(bljhid, plfs, plbl);
//                    List<Dgmomptdgmomglfgmpljlzb> existPlModeList = JDBCUtils.getForList(conn,
//                            Dgmomptdgmomglfgmpljlzb.class, checkPlModeExistSql.toString());
//                    // 判断该排料模式是否已存在
//                    plModeExists = (existPlModeList != null && !existPlModeList.isEmpty());
//                }
//
//                // 2.3 更新备料计划的已排料数量
//                // 整体排料：任何情况下都更新
//                // 分体排料：仅当排料模式不存在时才更新
//                if ("0".equals(plfs) || !plModeExists) {
//                    String momplqty = plJlzbInfo.getMOMPLQTY();
//                    StringBuilder updateBljhSql = PLGlSql.updateBljhSql(momplqty, bljhid);
//                    int countBL = JDBCUtils.update(conn, updateBljhSql.toString());
//                    if (countBL == 0) {
//                        throwException("更新备料计划的排料数量失败!!!", -1);
//                    }
//                }
//
//
//
//                // 2.4 保存子表（排料记录主表）
//                StringBuilder saveZbSql = PLGlSql.saveZbSqlNew();
//                int countZB = JDBCUtils.update(conn, saveZbSql.toString(),
//                        zbId,
//                        plJlzbInfo.getBLJHID(),
//                        plJlzbInfo.getMOMJOBNUMBER(),
//                        plJlzbInfo.getMOMPROJECTNAME(),
//                        plJlzbInfo.getMOMCOMPDRAWNAME(),
//                        plJlzbInfo.getMOMCOMPDRAWNO(),
//                        plJlzbInfo.getMOMMATERIAL(),
//                        plJlzbInfo.getMOMSPECIFICATION(),
//                        plJlzbInfo.getMOMWEIGHT(),
//                        plJlzbInfo.getMOMBLQTY(),
//                        plJlzbInfo.getMOMPLQTY(),
//                        plJlzbInfo.getPLFS(),
//                        plJlzbInfo.getPLBL(),
//                        currentUser,
//                        currentDate,
//                        "0", // MOMDATASTATE
//                        plJlbInfo.getWJMC1(),
//                        plJlbInfo.getWJID1(),
//                        plJlbInfo.getWJMC2(),
//                        plJlbInfo.getWJID2(),
//                        plJlbInfo.getYCLXX(),
//                        plJlbInfo.getYCLBH(),
//                        plJlbInfo.getYCLSL(),
//                        plbId, // MOMBY1 - 关联父表ID
//                        momby6); // MOMBY6 - 下料软件排料标识
//
//                if (countZB == 0) {
//                    throwException("保存排料主表失败!!!", -1);
//                }
//
//                // 2.5 遍历孙表列表
//                List<SavePlJlRequest.PlJlmxbInfo> plJlmxbList = plJlzbInfo.getPLJLMXBLIST();
//                if (plJlmxbList == null || plJlmxbList.isEmpty()) {
//                    throwException("排料明细表列表不能为空!!!", -1);
//                }
//
//
//
//                // 2.5.2 保存孙表
//                for (SavePlJlRequest.PlJlmxbInfo plJlmxbInfo : plJlmxbList) {
//
//
//                    // 2.5.1 校验该模式的BCSJPLQTY总和不能超过MOMPLQTY
//                    // 获取该模式的任务量（MOMPLQTY）
//                    int momplqty = Integer.parseInt(plJlmxbInfo.getMOMPLQTY());
//                    //历史排料量
//                    Integer alreadySavedBcsjplqty = 0;
//                    //查询该模式下的数据
//                    StringBuilder findPlModeMomplqtySql = PLGlSql.findPlModeMomplqtySql(bljhid, plfs, plbl,plJlmxbInfo.getPLXH());
//                    List<SavePlJlRequest.PlJlmxbInfo> momplqtyList = JDBCUtils.getForList(conn, SavePlJlRequest.PlJlmxbInfo.class, findPlModeMomplqtySql.toString());
//                    if (momplqtyList == null || momplqtyList.isEmpty()) {
//                        //第一次保存
//                        alreadySavedBcsjplqty = 0;
//                    }else{
//                        // 查询该模式已保存的BCSJPLQTY总和
//                        StringBuilder sumBcsjplqtySql = PLGlSql.sumBcsjplqtyByPlModeSql(bljhid, plfs, plbl,plJlmxbInfo.getPLXH());
//                        //历史排料量
//                        alreadySavedBcsjplqty = Integer.parseInt(JDBCUtils.getValue(conn, sumBcsjplqtySql.toString()).toString());
//                    }
//                    // 计算本次请求中所有孙表的BCSJPLQTY总和
//                    int currentRequestBcsjplqty = Integer.parseInt(plJlmxbInfo.getBCSJPLQTY());
//
//                    // 校验：已保存的 + 本次请求的 <= MOMPLQTY
//                    int totalBcsjplqty = alreadySavedBcsjplqty + currentRequestBcsjplqty;
//                    if (totalBcsjplqty > momplqty) {
//                        throwException("[该排料模式的实际排料数量总和（" + totalBcsjplqty +
//                                "）超过任务量（" + momplqty + "）！历史已保存：" + alreadySavedBcsjplqty +
//                                "，本次请求：" + currentRequestBcsjplqty + "]", -1);
//                    }
//
//                    // 校验孙表必填字段
//                    if (StringUtils.isEmpty(plJlmxbInfo.getMOMBY5())) {
//                        throwException("分拼号不能为空!!!", -1);
//                    }
//                    // 生成孙表ID
//                    String mxbId = UUID.randomUUID().toString();
//
//                    // 保存孙表（排料记录明细表）
//                    StringBuilder saveMxbSql = PLGlSql.saveMxbSqlNew();
//                    int countMXB = JDBCUtils.update(conn, saveMxbSql.toString(),
//                            mxbId,
//                            plJlzbInfo.getBLJHID(),
//                            plJlmxbInfo.getMOMJOBNUMBER(),
//                            plJlmxbInfo.getMOMPROJECTNAME(),
//                            plJlmxbInfo.getMOMCOMPDRAWNAME(),
//                            plJlmxbInfo.getMOMCOMPDRAWNO(),
//                            plJlmxbInfo.getMOMMATERIAL(),
//                            plJlmxbInfo.getMOMSPECIFICATION(),
//                            plJlmxbInfo.getMOMWEIGHT(),
//                            plJlmxbInfo.getMOMBLQTY(),
//                            plJlmxbInfo.getMOMPLQTY(),
//                            plJlmxbInfo.getPLFS(),
//                            plJlmxbInfo.getPLBL(),
//                            currentUser,
//                            currentDate,
//                            "0", // MOMDATASTATE
//                            plJlbInfo.getWJMC1(),
//                            plJlbInfo.getWJID1(),
//                            plJlbInfo.getWJMC2(),
//                            plJlbInfo.getWJID2(),
//                            plJlbInfo.getYCLXX(),
//                            plJlbInfo.getYCLBH(),
//                            plJlbInfo.getYCLSL(),
//                            zbId, // PLJLZBID - 关联子表ID
//                            plJlmxbInfo.getBCSJPLQTY(),
//                            plJlmxbInfo.getPLXH(),
//                            plJlmxbInfo.getMOMBY5(), // 分拼号
//                            momby6); // MOMBY6 - 下料软件排料标识
//
//                    if (countMXB == 0) {
//                        throwException("保存排料明细表失败!!!", -1);
//                    }
//                }
//            }
//
//
//            conn.commit();
//            return AjaxResult.success("保存成功！");
//
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
    }

    /**
     * 抛出错误
     * @param argErrMessage 异常信息
     */
    private void throwException(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }


//    /**
//     * 构建本次排版明细
//     */
//
//    public AjaxResult buildPbList(List<DgMomComponentOrderPlus> dgMomComponentOrderPlusList,String pbcs) {
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            List<DgMomComponentOrderPlus> dgMomComponentOrderPlusListTemp = new ArrayList<>();
//            if(pbcs.equals("0")){
//                //第一次排版，不考虑校验问题；
//            }else{
//                //多次排版；
//                if(dgMomComponentOrderPlusList.size() > 0){
//                    for (DgMomComponentOrderPlus dgMomComponentOrderPlus : dgMomComponentOrderPlusList) {
//                        //可能存在排版方式发生变化的情况;
//                        if(dgMomComponentOrderPlus.getPBSTYLE().equals("0")){
//                            String componentorderbatchid = dgMomComponentOrderPlus.getCOMPONENTORDERBATCHID();
//                            String pbnumber = "1-1";
//                            String pbstyle = "1";
//                            //分体;
//                            //查询整体已排料数量;
//                            StringBuilder pljl_sql = PLGlSql.findPLGlJlInfoSql(componentorderbatchid,pbnumber,pbstyle);
//                            List<PLGlJlInfo> forList = JDBCUtils.getForList(conn, PLGlJlInfo.class, pljl_sql.toString());
//                            BigDecimal yplsl = new BigDecimal("0");
//                            if(forList != null && forList.size() > 0){
//                                for (PLGlJlInfo glJlInfo : forList) {
//                                    BigDecimal bcqty = glJlInfo.getBCQTY();
//                                    yplsl = new BigDecimal(""+(yplsl.intValue() + bcqty.intValue()));
//                                }
//                            }
//                            BigDecimal qty = dgMomComponentOrderPlus.getQTY();
//                            Double aDouble = MathUtil.subtractPlus(qty, yplsl, 2);
//                            //剩余可排料数量；
//                            dgMomComponentOrderPlus.setQTY(new BigDecimal(aDouble.toString()));
//                        }
//                    }
//                }
//            }
//
//
//
//            for (DgMomComponentOrderPlus dgMomComponentOrderPlus : dgMomComponentOrderPlusList) {
//                String componentorderbatchid = dgMomComponentOrderPlus.getCOMPONENTORDERBATCHID();
//                String pbbl = dgMomComponentOrderPlus.getPBBL();
//                Integer xhcs = Integer.parseInt(pbbl);
//                for (int i = 0; i < xhcs; i++) {
//                    String pbnumber = xhcs+"-"+(i+1);
//                    DgMomComponentOrderPlus dgMomComponentOrderPlusFZ = new DgMomComponentOrderPlus();
//                    BeanUtils.copyProperties(dgMomComponentOrderPlus,dgMomComponentOrderPlusFZ);
//                    dgMomComponentOrderPlusFZ.setPLNUMBER(pbnumber);
//                    //查询已排料数量；
//                    StringBuilder pljl_sql = PLGlSql.findPLGlJlInfoSql(componentorderbatchid,pbnumber,dgMomComponentOrderPlus.getPBSTYLE());
//                    List<PLGlJlInfo> forList = JDBCUtils.getForList(conn, PLGlJlInfo.class, pljl_sql.toString());
//                    BigDecimal yplsl = new BigDecimal("0");
//                    if(forList != null && forList.size() > 0){
//                        for (PLGlJlInfo glJlInfo : forList) {
//                            BigDecimal bcqty = glJlInfo.getBCQTY();
//                            yplsl = new BigDecimal(""+(yplsl.intValue() + bcqty.intValue()));
//                        }
//                    }
//                    dgMomComponentOrderPlusFZ.setYPQTY(yplsl);
//                    dgMomComponentOrderPlusFZ.setPBCS(pbcs);
//                    dgMomComponentOrderPlusListTemp.add(dgMomComponentOrderPlusFZ);
//                }
//            }
//            conn.commit();
//            return AjaxResult.success("操作成功！",dgMomComponentOrderPlusListTemp);
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
//
//    }


    /**
     * 本次排版文件是否重复
     */
    public AjaxResult wjmcCFJC(String wjmc) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询历史排料记录，判断文件名称是否重复；
            StringBuilder sql = PLGlSql.findWjMcInfo(wjmc);
            List<PLGlJlInfo> forList = JDBCUtils.getForList(conn, PLGlJlInfo.class, sql.toString());
            if (forList != null && forList.size() > 0) {
                throwException("该排料文件在其他排料操作中已使用！", -1);
            }
            conn.commit();
            return AjaxResult.success("校验成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 备料计划查询，
     * 条件：
     * 1.含有数控工序的备料计划
     * 2.没有做完排产的备料计划
     */
    public AjaxResult<List<Dgmomptdgmomglljjsczxblb106>> queryBlPlanList(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106,Integer typeBS,
                                                                         Integer limitlength, Integer startpage) {
        Connection conn = null;

        AjaxResult var7;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            int totality = 0;
            StringBuilder sql = PLGlSql.queryBlPlanList(dgmomptdgmomglljjsczxblb106, typeBS);
            List<Dgmomptdgmomglljjsczxblb106> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglljjsczxblb106.class, StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString(), new Object[0]);
            if (forList != null && forList.size() > 0) {
                List<Dgmomptdgmomglljjsczxblb106> forList_count = JDBCUtils.getForList(conn, Dgmomptdgmomglljjsczxblb106.class, sql.toString());
                totality = forList_count.size();
            }
            conn.commit();
            AjaxResult var18 = AjaxResult.success("操作成功！", forList, totality);
            return var18;
        } catch (BaseRuntimeException var14) {
            var14.printStackTrace();
            JDBCUtils.dataRollback(conn);
            var7 = AjaxResult.error(var14.getAlterErrMessage());
        } catch (Exception var15) {
            var15.printStackTrace();
            JDBCUtils.dataRollback(conn);
            var7 = AjaxResult.error("系统未知异常，联系管理员！！！");
            return var7;
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

        return var7;



//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            StringBuilder sql = PLGlSql.queryBlPlanList(dgmomptdgmomglljjsczxblb106,typeBS);
//            List<Dgmomptdgmomglljjsczxblb106> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglljjsczxblb106.class, sql.toString());
//            conn.commit();
//            return AjaxResult.success("操作成功！", forList);
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
    }


    /**
     * @param dgmomptdgmomglljjsczxblb106
     * @param yclsl
     * @return
     */
    public AjaxResult<List<Dgmomptdgmomglljjsczxblb106>> buildPbList(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106, Integer yclsl) {
        Connection conn = null;
        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<Dgmomptdgmomglljjsczxblb106> dgmomptdgmomglljjsczxblb106List = new ArrayList();
            if (dgmomptdgmomglljjsczxblb106 != null && dgmomptdgmomglljjsczxblb106.getPLFS() != null) {


                //StringBuilder sql = PLGlSql.queryBlPlanList(dgmomptdgmomglljjsczxblb106, null);
                //List<Dgmomptdgmomglljjsczxblb106> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglljjsczxblb106.class, sql.toString());

                if (dgmomptdgmomglljjsczxblb106.getPLFS().equals("0")) {
                    dgmomptdgmomglljjsczxblb106.setPLXH("1-1");
                    dgmomptdgmomglljjsczxblb106.setMOMPLQTY(dgmomptdgmomglljjsczxblb106.getMOMBCPLQTY());
                    dgmomptdgmomglljjsczxblb106.setPBJLBID(UUID.randomUUID().toString());
                    dgmomptdgmomglljjsczxblb106.setPBJLBMXID(UUID.randomUUID().toString());
                    dgmomptdgmomglljjsczxblb106.setMOMBY3("true");
                    dgmomptdgmomglljjsczxblb106.setMOMBY7(yclsl + "");
                    dgmomptdgmomglljjsczxblb106List.add(dgmomptdgmomglljjsczxblb106);
                }

                if (dgmomptdgmomglljjsczxblb106.getPLFS().equals("1")) {
                    Integer plbl = dgmomptdgmomglljjsczxblb106.getPLBL();
                    String zbid = UUID.randomUUID().toString();

                    for(int i = 1; i <= plbl; ++i) {
                        Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106_temp = new Dgmomptdgmomglljjsczxblb106();
                        BeanUtils.copyProperties(dgmomptdgmomglljjsczxblb106, dgmomptdgmomglljjsczxblb106_temp);
                        dgmomptdgmomglljjsczxblb106_temp.setPLXH("1-" + i);
                        dgmomptdgmomglljjsczxblb106_temp.setMOMPLQTY(dgmomptdgmomglljjsczxblb106.getMOMBCPLQTY());
                        dgmomptdgmomglljjsczxblb106_temp.setPBJLBID(zbid);
                        dgmomptdgmomglljjsczxblb106_temp.setPBJLBMXID(UUID.randomUUID().toString());
                        if (i == 1) {
                            dgmomptdgmomglljjsczxblb106_temp.setMOMBY3("true");
                        } else {
                            dgmomptdgmomglljjsczxblb106_temp.setMOMBY3("false");
                        }

                        dgmomptdgmomglljjsczxblb106_temp.setMOMBY7(yclsl + "");
                        dgmomptdgmomglljjsczxblb106List.add(dgmomptdgmomglljjsczxblb106_temp);
                    }
                }
            } else {
                this.throwException("请求参数为空或者排料方式为空！！！", -1);
            }

            conn.commit();
            var5 = AjaxResult.success("操作成功！", dgmomptdgmomglljjsczxblb106List);
            return var5;
        } catch (BaseRuntimeException var16) {
            var16.printStackTrace();
            JDBCUtils.dataRollback(conn);
            var5 = AjaxResult.error(var16.getAlterErrMessage());
            return var5;
        } catch (Exception var17) {
            var17.printStackTrace();
            JDBCUtils.dataRollback(conn);
            var5 = AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

        return var5;






//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            List<Dgmomptdgmomglljjsczxblb106> dgmomptdgmomglljjsczxblb106List = new ArrayList<>();
//            if (dgmomptdgmomglljjsczxblb106 != null && dgmomptdgmomglljjsczxblb106.getPLFS() != null) {
//                //查询备料计划表，获取已排料数量；
//                StringBuilder sql = PLGlSql.queryBlPlanList(dgmomptdgmomglljjsczxblb106,null);
//                List<Dgmomptdgmomglljjsczxblb106> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglljjsczxblb106.class, sql.toString());
//                BigDecimal momplqty = forList.get(0).getMOMPLQTY();
//
//                if (dgmomptdgmomglljjsczxblb106.getPLFS().equals("0")) {
//                    //整体排料
//                    dgmomptdgmomglljjsczxblb106.setPLXH("1-1");
//                    //计算本次排料数量
//                    dgmomptdgmomglljjsczxblb106.setMOMPLQTY(dgmomptdgmomglljjsczxblb106.getMOMBCPLQTY());
//                    //主表ID
//                    dgmomptdgmomglljjsczxblb106.setPBJLBID(UUID.randomUUID().toString());
//                    //明细表ID
//                    dgmomptdgmomglljjsczxblb106.setPBJLBMXID(UUID.randomUUID().toString());
//
//                    dgmomptdgmomglljjsczxblb106.setMOMBY3("true");
//
//                    dgmomptdgmomglljjsczxblb106.setMOMBY7(yclsl + "");
//
//                    dgmomptdgmomglljjsczxblb106List.add(dgmomptdgmomglljjsczxblb106);
//                }
//
//                if (dgmomptdgmomglljjsczxblb106.getPLFS().equals("1")) {
//                    Integer plbl = dgmomptdgmomglljjsczxblb106.getPLBL();
//                    String zbid = UUID.randomUUID().toString();
//                    for (int i = 1; i <= plbl; i++) {
//                        Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106_temp = new Dgmomptdgmomglljjsczxblb106();
//                        BeanUtils.copyProperties(dgmomptdgmomglljjsczxblb106, dgmomptdgmomglljjsczxblb106_temp);
//                        dgmomptdgmomglljjsczxblb106_temp.setPLXH("1-" + i);
////                        //最新历史排料数量
////                        dgmomptdgmomglljjsczxblb106_temp.setMOMPLQTY(momplqty);
////                        //计算本次排料数量
////                        dgmomptdgmomglljjsczxblb106_temp.setMOMBCPLQTY(new BigDecimal(yclsl));
//
//
//                        //计算本次排料数量
//                        dgmomptdgmomglljjsczxblb106_temp.setMOMPLQTY(dgmomptdgmomglljjsczxblb106.getMOMBCPLQTY());
//
//
//                        //主表ID
//                        dgmomptdgmomglljjsczxblb106_temp.setPBJLBID(zbid);
//                        //明细表ID
//                        dgmomptdgmomglljjsczxblb106_temp.setPBJLBMXID(UUID.randomUUID().toString());
//                        if (i == 1) {
//                            dgmomptdgmomglljjsczxblb106_temp.setMOMBY3("true");
//                        } else {
//                            dgmomptdgmomglljjsczxblb106_temp.setMOMBY3("false");
//                        }
//
//                        dgmomptdgmomglljjsczxblb106_temp.setMOMBY7(yclsl + "");
//
//
//                        dgmomptdgmomglljjsczxblb106List.add(dgmomptdgmomglljjsczxblb106_temp);
//                    }
//                }
//            } else {
//                throwException("请求参数为空或者排料方式为空！！！", -1);
//            }
//            conn.commit();
//            return AjaxResult.success("操作成功！", dgmomptdgmomglljjsczxblb106List);
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
    }

    public AjaxResult<List<Dgmomptdgmomglfgmpljlmxb>> findPlJlMx(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = PLGlSql.findPlJlMxSql(dgmomptdgmomglljjsczxblb106);
            List<Dgmomptdgmomglfgmpljlmxb> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlmxb.class, sql.toString());
            conn.commit();
            return AjaxResult.success("操作成功！", forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult updatePlJlMx(List<Dgmomptdgmomglfgmpljlmxb> dgmomptdgmomglfgmpljlmxbList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据ID把对应数据的累计排料数进行累加
            for (Dgmomptdgmomglfgmpljlmxb dgmomptdgmomglfgmpljlmxb : dgmomptdgmomglfgmpljlmxbList) {
                String bcsjplqty = dgmomptdgmomglfgmpljlmxb.getMOMBY10();
                String id = dgmomptdgmomglfgmpljlmxb.getID();
                StringBuilder sql = PLGlSql.updatePlJlMxSql(bcsjplqty, id);
                int updateCount = JDBCUtils.update(conn, sql.toString());
                if (updateCount == 0) {
                    throwException("更新排料零件明细数据失败！！", -1);
                }
            }


            //判断本次排料是否完成；
            String pljlzbids = dgmomptdgmomglfgmpljlmxbList.stream().map(Dgmomptdgmomglfgmpljlmxb::getPLJLZBID).collect(Collectors.joining(","));
            //更新排料进度；
            //本次计划排料量和累计已排料数量相同，说明排料完成；
            StringBuilder sql2 = PLGlSql.updatePlJlMxSql2(StringUtils.conversionDataForIn(pljlzbids));
            int updateCount2 = JDBCUtils.update(conn, sql2.toString());
            if (updateCount2 == 0) {
                throwException("更新排料零件明细的完成状态失败！！", -1);
            }
            //本次分体或者整体排料下的零件明细全部完成才算本次排料完成；
            String[] split = pljlzbids.split(",");
            for (String s : split) {
                StringBuilder sql3 = PLGlSql.findNotWCPlJlMxSql(s);
                List<Dgmomptdgmomglfgmpljlmxb> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlmxb.class, sql3.toString());
                if (forList == null || forList.size() == 0) {
                    //已完成排料;
                    StringBuilder sql4 = PLGlSql.updatePlJlZbSql2(s);
                    int updateCount4 = JDBCUtils.update(conn, sql4.toString());
                    if (updateCount4 == 0) {
                        throwException("更新排料零件的完成状态失败！！", -1);
                    }
                }
            }


            conn.commit();
            return AjaxResult.success("操作成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 排料操作日志查询，
     */
    public AjaxResult<List<Dgmomptdgmomglfgmpljlb>> queryPlanList(Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb,
                                                                  Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            int totality = 0;
            StringBuilder queryPlPlanListSql = PLGlSql.queryPlPlanList(dgmomptdgmomglfgmpljlb);
            List<Dgmomptdgmomglfgmpljlb> forList = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlb.class, StringUtils.getPageSqlByOracle(queryPlPlanListSql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                List<Dgmomptdgmomglfgmpljlb> forList1 = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlb.class, queryPlPlanListSql.toString());
                totality = forList1.size();
            }
            conn.commit();
            return AjaxResult.success("操作成功！", forList, totality);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult<List<Dgmomptdgmomglfgmpljlzb>> queryPlCzMxList(Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = PLGlSql.queryPlCzMxList(dgmomptdgmomglfgmpljlb.getID());
            List<Dgmomptdgmomglfgmpljlzb> forList1 = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlzb.class, sql.toString());
            conn.commit();
            return AjaxResult.success("操作成功！", forList1);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 106备料计划批量撤回
     */
    public AjaxResult chPlanList(Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            //根据排料记录的ID，本本次排料的零件进行撤回；并删除本次排料记录；
            //1.删除最底层的排料零件明细
            StringBuilder updateMxSql = PLGlSql.updateMxSql(StringUtils.conversionDataForIn(dgmomptdgmomglfgmpljlb.getID()));
            int update1 = JDBCUtils.update(conn, updateMxSql.toString());
            if (update1 == 0) {
                throwException("删除最底层的排料零件明细失败!!!", -1);
            }


            //2.更新备料计划的排料数据
            //查询对应的备料计划，更新备料数量;
            StringBuilder findBlPlInfoSql = PLGlSql.findBlPlInfoSql(StringUtils.conversionDataForIn(dgmomptdgmomglfgmpljlb.getID()));
            List<Dgmomptdgmomglfgmpljlzb> dgmomptdgmomglfgmpljlzbList = JDBCUtils.getForList(conn, Dgmomptdgmomglfgmpljlzb.class, findBlPlInfoSql.toString());
            if (dgmomptdgmomglfgmpljlzbList == null || dgmomptdgmomglfgmpljlzbList.size() == 0) {
                throwException("查询106备料计划主数据失败!!!", -1);
            }
            for (Dgmomptdgmomglfgmpljlzb dgmomptdgmomglfgmpljlzb : dgmomptdgmomglfgmpljlzbList) {
                String bljhid = dgmomptdgmomglfgmpljlzb.getBLJHID();
                String yclsl = dgmomptdgmomglfgmpljlzb.getYCLSL();
                //更新备料计划数据；
                StringBuilder updateBljhSql = PLGlSql.updateBljhSql2(yclsl, bljhid);
                int update4 = JDBCUtils.update(conn, updateBljhSql.toString());
                if (update4 == 0) {
                    throwException("更新备料计划数据失败!!!", -1);
                }
            }

            //3.删除排料零件
            StringBuilder updateZbSql = PLGlSql.updateZbSql(StringUtils.conversionDataForIn(dgmomptdgmomglfgmpljlb.getID()));
            int update2 = JDBCUtils.update(conn, updateZbSql.toString());
            if (update2 == 0) {
                throwException("删除排料零件失败!!!", -1);
            }


            //4.删除排料日志
            StringBuilder updateRZSql = PLGlSql.updateRZSql(StringUtils.conversionDataForIn(dgmomptdgmomglfgmpljlb.getID()));
            int update3 = JDBCUtils.update(conn, updateRZSql.toString());
            if (update3 == 0) {
                throwException("删除排料日志失败!!!", -1);
            }

            conn.commit();
            return AjaxResult.success("操作成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 同步备料计划数据到XS中间表
     * 将DGMOMPTDGMOMGLLJJSCZXBLB106表中未同步的数据（MOMBY8不为'1'）同步到WorkOrder中间表
     */
    public AjaxResult syncBlPlanToXS(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106) {

        Connection oracleConn = null;

        AjaxResult var4;
        try {
            oracleConn = JDBCUtils.getConnection();
            oracleConn.setAutoCommit(false);
            StringBuilder sql = PLGlSql.queryUnsyncedBlPlanList(dgmomptdgmomglljjsczxblb106);
            List<Dgmomptdgmomglljjsczxblb106> forList = JDBCUtils.getForList(oracleConn, Dgmomptdgmomglljjsczxblb106.class, sql.toString());
            AjaxResult var5;
            if (forList == null || forList.isEmpty()) {
                oracleConn.commit();
                var5 = AjaxResult.success("没有需要同步的数据！");
                return var5;
            }

            String URL = ConstantAllocation.ESB_ZS + "/" + ConstantAllocation.GETNESTPLAN;

            if (URL != null) {
                int successCount = 0;
                int failCount = 0;
                List<WorkOrder> workOrderList = new ArrayList();
                Iterator var8 = forList.iterator();

                while(var8.hasNext()) {
                    Dgmomptdgmomglljjsczxblb106 blPlan = (Dgmomptdgmomglljjsczxblb106)var8.next();

                    try {
                        WorkOrder workOrder = new WorkOrder();
                        workOrder.setID(blPlan.getID());
                        workOrder.setWoNo(blPlan.getMOMJOBNUMBER());
                        workOrder.setProjectName(blPlan.getMOMPROJECTNAME());
                        workOrder.setPartCode(blPlan.getMOMCOMPDRAWNO());
                        workOrder.setPartName(blPlan.getMOMCOMPDRAWNAME());
                        workOrder.setMaterial(blPlan.getMOMMATERIAL());
                        if (blPlan.getMOMSPECIFICATION() != null && !blPlan.getMOMSPECIFICATION().trim().isEmpty()) {
                            try {
                                workOrder.setThickness(Double.parseDouble(blPlan.getMOMSPECIFICATION()));
                            } catch (NumberFormatException var29) {
                                workOrder.setThickness((Double)null);
                            }
                        }

                        if (blPlan.getMOMWEIGHT() != null) {
                            workOrder.setNetweight(blPlan.getMOMWEIGHT().doubleValue());
                        }

                        if (blPlan.getMOMBLQTY() != null) {
                            workOrder.setQtyOrdered(blPlan.getMOMBLQTY().intValue());
                        }

                        workOrderList.add(workOrder);
                    } catch (Exception var30) {
                        var30.printStackTrace();
                        ++failCount;
                    }
                }

                String jsonData;
                AjaxResult var38;
                if (!workOrderList.isEmpty()) {
                    try {
                        jsonData = JSONUtils.list2Json(workOrderList);
                        RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jsonData);
                        OkHttpClient client = new OkHttpClient();
                        Request request = (new Request.Builder()).url(URL).method("POST", body)
                                .addHeader("Content-Type", "application/json")
                                .addHeader("ClientId", "com.dec.mfg.mom")
                                .addHeader("OperationCode", ConstantAllocation.GETNESTPLAN).build();
                        String response = null;

                        try {
                            Response httpResponse = client.newCall(request).execute();
                            response = httpResponse.body().string();
                        } catch (IOException var28) {
                            var28.printStackTrace();
                            throw new RuntimeException("发送HTTP请求失败：" + var28.getMessage(), var28);
                        }

                        boolean isSuccess = false;
                        if (response != null && !response.trim().isEmpty() && (response.contains("\"code\":\"200\"") || response.contains("\"code\":200") || response.contains("code\":\"200\"") || response.contains("success") || response.contains("成功"))) {
                            isSuccess = true;
                        }

                        if (!isSuccess) {
                            failCount = workOrderList.size();
                            oracleConn.commit();
                            AjaxResult var42 = AjaxResult.error("同步请求失败，响应：" + (response != null ? response : "无响应"));
                            return var42;
                        }

                        Iterator var14 = workOrderList.iterator();

                        while(var14.hasNext()) {
                            WorkOrder workOrder = (WorkOrder)var14.next();

                            try {
                                StringBuilder updateSql = PLGlSql.updateBljhSyncFlagSql(workOrder.getID());
                                int updateFlag = JDBCUtils.update(oracleConn, updateSql.toString());
                                if (updateFlag > 0) {
                                    ++successCount;
                                } else {
                                    ++failCount;
                                }
                            } catch (Exception var27) {
                                var27.printStackTrace();
                                ++failCount;
                            }
                        }

                        oracleConn.commit();
                    } catch (Exception var31) {
                        var31.printStackTrace();
                        JDBCUtils.dataRollback(oracleConn);
                        var38 = AjaxResult.error("同步请求异常：" + var31.getMessage());
                        return var38;
                    }
                }

                jsonData = String.format("同步完成！成功：%d条，失败：%d条", successCount, failCount);
                var38 = AjaxResult.success(jsonData);
                return var38;
            }

            oracleConn.commit();
            var5 = AjaxResult.error("下料软件同步接口地址未配置，请联系管理员配置！");
            return var5;
        } catch (BaseRuntimeException var32) {
            var32.printStackTrace();
            if (oracleConn != null) {
                JDBCUtils.dataRollback(oracleConn);
            }

            var4 = AjaxResult.error(var32.getAlterErrMessage());
        } catch (Exception var33) {
            var33.printStackTrace();
            if (oracleConn != null) {
                JDBCUtils.dataRollback(oracleConn);
            }

            var4 = AjaxResult.error("系统未知异常，联系管理员！！！");
            return var4;
        } finally {
            if (oracleConn != null) {
                JDBCUtils.closeResource(oracleConn, null, null);
            }

        }

        return var4;
//    }

//        Connection oracleConn = null;
//        Connection sqlServerConn = null;
//        try {
//            // 1. 从Oracle数据库查询未同步的备料计划数据
//            oracleConn = JDBCUtils.getConnection();
//            oracleConn.setAutoCommit(false);
//
//            StringBuilder sql = PLGlSql.queryUnsyncedBlPlanList(dgmomptdgmomglljjsczxblb106);
//            List<Dgmomptdgmomglljjsczxblb106> forList = JDBCUtils.getForList(oracleConn, Dgmomptdgmomglljjsczxblb106.class, sql.toString());
//
//
//
//            if (forList == null || forList.isEmpty()) {
//                oracleConn.commit();
//                return AjaxResult.success("没有需要同步的数据！");
//            }
//
//            // 2. 连接SQL Server数据库
//            sqlServerConn = XSJdbcUtils.getConnection();
//            sqlServerConn.setAutoCommit(false);
//
//            int successCount = 0;
//            int failCount = 0;
//
//            // 3. 遍历数据，插入到WorkOrder中间表
//            for (Dgmomptdgmomglljjsczxblb106 blPlan : forList) {
//                try {
//                    // 3.1 封装WorkOrder对象
//                    WorkOrder workOrder = new WorkOrder();
//                    workOrder.setID(blPlan.getID());
//                    workOrder.setWoNo(blPlan.getMOMJOBNUMBER());
//                    workOrder.setProjectName(blPlan.getMOMPROJECTNAME());
//                    workOrder.setPartCode(blPlan.getMOMCOMPDRAWNO());
//                    workOrder.setPartName(blPlan.getMOMCOMPDRAWNAME());
//                    workOrder.setMaterial(blPlan.getMOMMATERIAL());
//
//                    // 规格（Thickness）转换为Double
//                    if (blPlan.getMOMSPECIFICATION() != null && !blPlan.getMOMSPECIFICATION().trim().isEmpty()) {
//                        try {
//                            workOrder.setThickness(Double.parseDouble(blPlan.getMOMSPECIFICATION()));
//                        } catch (NumberFormatException e) {
//                            // 如果转换失败，设置为null
//                            workOrder.setThickness(null);
//                        }
//                    }
//
//                    // 单重（Netweight）转换为Double
//                    if (blPlan.getMOMWEIGHT() != null) {
//                        workOrder.setNetweight(blPlan.getMOMWEIGHT().doubleValue());
//                    }
//
//                    // 计划数量（QtyOrdered）转换为Integer
//                    if (blPlan.getMOMBLQTY() != null) {
//                        workOrder.setQtyOrdered(blPlan.getMOMBLQTY().intValue());
//                    }
//
//                    // 创建时间和创建人
//                    if (blPlan.getMOMCREATEEDIT_CREATEDON() != null) {
//                        workOrder.setCreatDate(blPlan.getMOMCREATEEDIT_CREATEDON());
//                    } else {
//                        workOrder.setCreatDate(new Date());
//                    }
//                    workOrder.setCreator(blPlan.getMOMCREATEEDIT_CREATEDBY());
//
//                    // 3.2 插入到WorkOrder中间表
//                    StringBuilder insertSql = PLGlSql.insertWorkOrderSql();
//                    int updateCount = XSJdbcUtils.update(sqlServerConn, insertSql.toString(),
//                            workOrder.getID(),
//                            workOrder.getWoNo(),
//                            workOrder.getProjectName(),
//                            workOrder.getPartCode(),
//                            workOrder.getPartName(),
//                            workOrder.getMaterial(),
//                            workOrder.getThickness(),
//                            workOrder.getNetweight(),
//                            workOrder.getQtyOrdered(),
//                            workOrder.getQtyNeed(),
//                            workOrder.getQtyNested(),
//                            workOrder.getPartData1(),
//                            workOrder.getPartData2(),
//                            workOrder.getPartData3(),
//                            workOrder.getPartData4(),
//                            workOrder.getPartData5(),
//                            workOrder.getPartData6(),
//                            workOrder.getPartData7(),
//                            workOrder.getPartData8(),
//                            workOrder.getPartData9(),
//                            workOrder.getPartData10(),
//                            workOrder.getCreatDate(),
//                            workOrder.getCreator());
//
//                    if (updateCount > 0) {
//                        // 3.3 更新Oracle数据库中的MOMBY8字段为'1'，标识已同步
//                        StringBuilder updateSql = PLGlSql.updateBljhSyncFlagSql(blPlan.getID());
//                        int updateFlag = JDBCUtils.update(oracleConn, updateSql.toString());
//                        if (updateFlag > 0) {
//                            successCount++;
//                        } else {
//                            failCount++;
//                            throwException("更新同步标识失败，备料计划ID：" + blPlan.getID(), -1);
//                        }
//                    } else {
//                        failCount++;
//                        throwException("插入WorkOrder中间表失败，备料计划ID：" + blPlan.getID(), -1);
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    failCount++;
//                    // 继续处理下一条数据
//                }
//            }
//
//            // 4. 提交事务
//            sqlServerConn.commit();
//            oracleConn.commit();
//
//            String message = String.format("同步完成！成功：%d条，失败：%d条", successCount, failCount);
//            return AjaxResult.success(message);
//
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            // 异常时数据回滚
//            if (sqlServerConn != null) {
//                XSJdbcUtils.dataRollback(sqlServerConn);
//            }
//            if (oracleConn != null) {
//                JDBCUtils.dataRollback(oracleConn);
//            }
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            // 异常时数据回滚
//            if (sqlServerConn != null) {
//                XSJdbcUtils.dataRollback(sqlServerConn);
//            }
//            if (oracleConn != null) {
//                JDBCUtils.dataRollback(oracleConn);
//            }
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            XSJdbcUtils.closeResource(sqlServerConn, null, null);
//            JDBCUtils.closeResource(oracleConn, null, null);
//        }
    }
}



