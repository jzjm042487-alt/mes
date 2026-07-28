package com.yuejun.springboot.fgmjk.sap;

import com.yuejun.springboot.fgmjk.AssemblyPlan.AssemblyPlanSql;
import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomBzgl;
import com.yuejun.springboot.fgmjk.util.*;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SapServiceImpl {

    public JSONObject receiveBjDdData(DgMomptdgmomglfgmbjddzb dgMomptdgmomglfgmbjddzb) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("ZTYPE", "S");
        jsonobject.put("MESSAGE", "处理成功");
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //核心处理逻辑;
            //数据校验;
            toCheckBjDdData(dgMomptdgmomglfgmbjddzb);
            //判断该订单是否重复推送，如果重复不做处理；
            String aufnr = dgMomptdgmomglfgmbjddzb.getAUFNR();
            StringBuilder bjddsql = SapSql.findBjDdInfoSql(aufnr);
            DgMomptdgmomglfgmbjddzb instance = JDBCUtils.getInstance(conn, DgMomptdgmomglfgmbjddzb.class, bjddsql.toString());
            if (instance != null && instance.getID() != null) {
                //System.out.println("本次订单重复推送,不做处理!");
                //jsonobject.put("MESSAGE", "本次订单重复推送,不做处理!");
                //先删除，后插入(主表)
                StringBuilder deleteSql = SapSql.deleteBjddZbSql(instance.getID());
                int update = JDBCUtils.update(conn, deleteSql.toString());
                if (update == 0) {
                    throwException("本次订单重复推送,更新历史订单失败!!!", -1);
                }
                //先删除，后插入(明细表)
                StringBuilder deleteMxSql = SapSql.deleteBjddMxSql(instance.getID());
                int updateMx = JDBCUtils.update(conn, deleteMxSql.toString());
                if (updateMx == 0) {
                    throwException("本次订单重复推送,更新历史订单失败!!!", -1);
                }
                //数据新增
            }
            //保存操作；
            String zbid = UUID.randomUUID().toString();
            Date czsj = new java.sql.Date(new Date().getTime());
            dgMomptdgmomglfgmbjddzb.setID(zbid);
            dgMomptdgmomglfgmbjddzb.setMOMCREATEEDIT_CREATEDON(czsj);
            dgMomptdgmomglfgmbjddzb.setMOMDATASTATE("0");
            //保存主表；
            StringBuilder saveZBsql = SapSql.saveZBsql();
            int update = JDBCUtils.update(conn, saveZBsql.toString(),
                    dgMomptdgmomglfgmbjddzb.getID(), dgMomptdgmomglfgmbjddzb.getAUFNR(), dgMomptdgmomglfgmbjddzb.getAUFART(),
                    dgMomptdgmomglfgmbjddzb.getWERKS(), dgMomptdgmomglfgmbjddzb.getCY_SEQNR(), dgMomptdgmomglfgmbjddzb.getMATNR(),
                    dgMomptdgmomglfgmbjddzb.getMAKTX(), dgMomptdgmomglfgmbjddzb.getGAMNG(), dgMomptdgmomglfgmbjddzb.getGMEIN(),
                    dgMomptdgmomglfgmbjddzb.getPROJN(), dgMomptdgmomglfgmbjddzb.getGSTRP(), dgMomptdgmomglfgmbjddzb.getGLTRP(),
                    dgMomptdgmomglfgmbjddzb.getMOMCREATEEDIT_CREATEDON(), dgMomptdgmomglfgmbjddzb.getMOMDATASTATE()
            );
            if (update == 0) {
                throwException("保存订单失败!!!", -1);
            }
            List<DgMomptdgmomglfgmbjddmx> item = dgMomptdgmomglfgmbjddzb.getITEM();
            for (DgMomptdgmomglfgmbjddmx dgMomptdgmomglfgmbjddmx : item) {
                dgMomptdgmomglfgmbjddmx.setID(UUID.randomUUID().toString());
                dgMomptdgmomglfgmbjddmx.setBJDDZBID(zbid);
                dgMomptdgmomglfgmbjddmx.setMOMCREATEEDIT_CREATEDON(czsj);
                dgMomptdgmomglfgmbjddmx.setMOMDATASTATE("0");
                //保存明细表；
                StringBuilder saveMXsql = SapSql.saveMXsql();
                int update1 = JDBCUtils.update(conn, saveMXsql.toString(),
                        dgMomptdgmomglfgmbjddmx.getID(), dgMomptdgmomglfgmbjddmx.getBJDDZBID(), dgMomptdgmomglfgmbjddmx.getPOSNR(),
                        dgMomptdgmomglfgmbjddmx.getMATNR(), dgMomptdgmomglfgmbjddmx.getMAKTX(), dgMomptdgmomglfgmbjddmx.getBDMNG(),
                        dgMomptdgmomglfgmbjddmx.getMEINS(), dgMomptdgmomglfgmbjddmx.getMOMCREATEEDIT_CREATEDON(),
                        dgMomptdgmomglfgmbjddmx.getMOMDATASTATE(), dgMomptdgmomglfgmbjddmx.getDUMPS());
                if (update1 == 0) {
                    throwException("保存订单明细失败!!!", -1);
                }
            }
            conn.commit();
            return jsonobject;
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getAlterErrMessage());
            return jsonobject;
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getMessage());
            return jsonobject;
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private void toCheckBjDdData(DgMomptdgmomglfgmbjddzb dgMomptdgmomglfgmbjddzb) throws BaseException {
        String aufnr = dgMomptdgmomglfgmbjddzb.getAUFNR();
        if (StringUtils.isEmpty(aufnr)) {
            throwException("生产订单号不能为空!!!", -1);
        }
        List<DgMomptdgmomglfgmbjddmx> item = dgMomptdgmomglfgmbjddzb.getITEM();
        if (item == null || item.size() == 0) {
            throwException("订单明细不能为空!!!", -1);
        }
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

    /**
     * 接收SAP推送过来的部件订单信息状态
     * @param
     * @return
     */
    public JSONObject receiveBjDdDataStat(DgMomptdgmomglfgmbjddzb dgMomptdgmomglfgmbjddzb) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("ZTYPE", "S");
        jsonobject.put("MESSAGE", "处理成功");
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验
            checkReceiveBjDdDataStat(dgMomptdgmomglfgmbjddzb);
            //查询订单是否存在；
            String aufnr = dgMomptdgmomglfgmbjddzb.getAUFNR();
            StringBuilder bjddsql = SapSql.findBjDdInfoSql(aufnr);
            DgMomptdgmomglfgmbjddzb instance = JDBCUtils.getInstance(conn, DgMomptdgmomglfgmbjddzb.class, bjddsql.toString());
            if (instance != null && instance.getID() != null) {
                if (dgMomptdgmomglfgmbjddzb.getSTAT().equals("I0076")) {
                    //删除；
                    dgMomptdgmomglfgmbjddzb.setMOMDATASTATE("1");
                    //删除明细表
                    StringBuilder deleteMX = SapSql.deleteMX(instance.getID());
                    int update = JDBCUtils.update(conn, deleteMX.toString());
                    if (update == 0) {
                        throwException("更新订单明细状态失败!!!", -1);
                    }
                } else {
                    dgMomptdgmomglfgmbjddzb.setMOMDATASTATE("0");
                }
                StringBuilder updateZb = SapSql.updateZbStat(instance);
                int update = JDBCUtils.update(conn, updateZb.toString(),
                        dgMomptdgmomglfgmbjddzb.getSTAT(), dgMomptdgmomglfgmbjddzb.getMOMDATASTATE(), dgMomptdgmomglfgmbjddzb.getAUFNR());
                if (update == 0) {
                    throwException("更新订单状态失败!!!", -1);
                }
            } else {
                System.out.println("本次推送的订单不存在!");
                jsonobject.put("MESSAGE", "本次推送的订单不存在,不在处理！");
            }
            conn.commit();
            return jsonobject;
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getAlterErrMessage());
            return jsonobject;
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getMessage());
            return jsonobject;
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private void checkReceiveBjDdDataStat(DgMomptdgmomglfgmbjddzb dgMomptdgmomglfgmbjddzb) throws BaseException {

        String aufnr = dgMomptdgmomglfgmbjddzb.getAUFNR();
        if (StringUtils.isEmpty(aufnr)) {
            throwException("生产订单号不能为空!!!", -1);
        }
        String stat = dgMomptdgmomglfgmbjddzb.getSTAT();
        if (StringUtils.isEmpty(stat)) {
            throwException("生产订单的状态不能为空!!!", -1);
        }

    }

    public JSONObject findBjDDReportWorkDetails(BjDDReportWorkDetails bjDDReportWorkDetails) {

        JSONObject jsonobject = new JSONObject();
        jsonobject.put("ZTYPE", "S");
        jsonobject.put("MESSAGE", "处理成功");
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder findBjDDReportWorkDetailsSql = SapSql.findBjDDReportWorkDetails(bjDDReportWorkDetails);
            List<BjDDReportWorkDetails> bjDDReportWorkDetailsList = JDBCUtils.getForList(conn, BjDDReportWorkDetails.class, findBjDDReportWorkDetailsSql.toString());
            if (bjDDReportWorkDetailsList != null && bjDDReportWorkDetailsList.size() > 0) {
                String jobnumber = bjDDReportWorkDetailsList.get(0).getJOBNUMBER();
                String partsdrawingnumber = bjDDReportWorkDetailsList.get(0).getPARTSDRAWINGNUMBER();

                LinkedHashMap<String, Object> map = new LinkedHashMap<>();
                map.put("AUFNR", jobnumber + "." + partsdrawingnumber);
                List mapList = new ArrayList();
                for (BjDDReportWorkDetails ddReportWorkDetails : bjDDReportWorkDetailsList) {
                    LinkedHashMap<String, Object> mapp = new LinkedHashMap<>();
                    mapp.put("WERKS", ddReportWorkDetails.getWERKS());
                    mapp.put("LMNGA", numberFormat(ddReportWorkDetails.getLMNGA()));
                    mapp.put("VORNR", ddReportWorkDetails.getVORNR());
                    mapp.put("ARBPL", ddReportWorkDetails.getARBPL());
                    mapp.put("VGW01", numberFormat(ddReportWorkDetails.getVGW01()));
                    mapp.put("VGE01", ddReportWorkDetails.getVGE01());
                    mapp.put("VGW02", numberFormat(ddReportWorkDetails.getVGW02()));
                    mapp.put("VGE02", ddReportWorkDetails.getVGE02());
                    mapList.add(mapp);
                }
                map.put("ITEM", mapList);
                System.out.println("=========================================");
                System.out.println("===========" + JSONUtils.map2Json(map));
            }
            conn.commit();
            return jsonobject;
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getAlterErrMessage());
            return jsonobject;
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getMessage());
            return jsonobject;
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }


    }


    public JSONObject findBjDDReportWorkDetailsWXWW(BjDDReportWorkDetails bjDDReportWorkDetails) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("ZTYPE", "S");
        jsonobject.put("MESSAGE", "处理成功");
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder findBjDDReportWorkDetailsSql = SapSql.findBjDDReportWorkDetailsWXWW(bjDDReportWorkDetails);
            List<BjDDReportWorkDetails2> bjDDReportWorkDetailsList = JDBCUtils.getForList(conn, BjDDReportWorkDetails2.class, findBjDDReportWorkDetailsSql.toString());
            if (bjDDReportWorkDetailsList != null && bjDDReportWorkDetailsList.size() > 0) {
                String jobnumber = bjDDReportWorkDetailsList.get(0).getJOBNUMBER();
                String partsdrawingnumber = bjDDReportWorkDetailsList.get(0).getPARTSDRAWINGNUMBER();

                LinkedHashMap<String, Object> map = new LinkedHashMap<>();
                map.put("AUFNR", jobnumber + "." + partsdrawingnumber);
                List mapList = new ArrayList();
                for (BjDDReportWorkDetails2 ddReportWorkDetails : bjDDReportWorkDetailsList) {
                    LinkedHashMap<String, Object> mapp = new LinkedHashMap<>();
                    mapp.put("ARBPL", ddReportWorkDetails.getARBPL());
                    mapp.put("WERKS", ddReportWorkDetails.getWERKS());
                    mapp.put("VORNR", ddReportWorkDetails.getVORNR());
                    mapp.put("LMNGA", ddReportWorkDetails.getLMNGA());
                    mapp.put("STEUS", ddReportWorkDetails.getSTEUS());
                    mapp.put("BMSCH", numberFormat(ddReportWorkDetails.getBMSCH()));
                    mapp.put("LTXA1", ddReportWorkDetails.getLTXA1());
                    mapp.put("MEINH", ddReportWorkDetails.getMEINH());
                    mapp.put("VGW01", numberFormat(ddReportWorkDetails.getVGW01()));
                    mapp.put("VGE01", ddReportWorkDetails.getVGE01());
                    mapp.put("VGW02", numberFormat(ddReportWorkDetails.getVGW02()));
                    mapp.put("VGE02", ddReportWorkDetails.getVGE02());
                    mapp.put("VGW03", numberFormat(ddReportWorkDetails.getVGW03()));
                    mapp.put("VGE03", ddReportWorkDetails.getVGE03());
                    mapp.put("VGW04", numberFormat(ddReportWorkDetails.getVGW04()));
                    mapp.put("VGE04", ddReportWorkDetails.getVGE04());
                    mapList.add(mapp);
                }
                map.put("ITEM", mapList);
                System.out.println("=========================================");
                System.out.println("===========" + JSONUtils.map2Json(map));
            }
            conn.commit();
            return jsonobject;
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getAlterErrMessage());
            return jsonobject;
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getMessage());
            return jsonobject;
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private BigDecimal numberFormat(BigDecimal bigdecimal) {
        if (bigdecimal == null || bigdecimal.intValue() == 0) {
            return new BigDecimal("0.000");
        } else {
            double v = bigdecimal.doubleValue();
            DecimalFormat decimalformat = new DecimalFormat("#.###");
            String format = decimalformat.format(v);
            return new BigDecimal(format);
        }
    }

    public JSONObject fgm() {
        System.out.println("=====开始");
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("ZTYPE", "S");
        jsonobject.put("MESSAGE", "处理成功");
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = AssemblyPlanSql.queryBzListSql();
            List<DgMomBzgl> forList = JDBCUtils.getForList(conn, DgMomBzgl.class, sql.toString());
            String collect = forList.stream().map(DgMomBzgl::getMOMBY7).collect(Collectors.joining(","));
            System.out.println("====="+collect);
            //批量更新；
            String ids = forList.stream().map(DgMomBzgl::getID).collect(Collectors.joining(","));
            StringBuilder plUpdatesql = AssemblyPlanSql.plUpdatesql(ids);
            int update = JDBCUtils.update(conn, plUpdatesql.toString());
            if(update==0){
                throwException("操作失败!!!", -1);
            }
            //throwException("xxxxxxxxxxxxxx!!", -1);
            System.out.println("=====结束");
            conn.commit();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getAlterErrMessage());
            return jsonobject;
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            jsonobject.put("ZTYPE", "E");
            jsonobject.put("MESSAGE", e.getMessage());
            return jsonobject;
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return jsonobject;
    }



}
