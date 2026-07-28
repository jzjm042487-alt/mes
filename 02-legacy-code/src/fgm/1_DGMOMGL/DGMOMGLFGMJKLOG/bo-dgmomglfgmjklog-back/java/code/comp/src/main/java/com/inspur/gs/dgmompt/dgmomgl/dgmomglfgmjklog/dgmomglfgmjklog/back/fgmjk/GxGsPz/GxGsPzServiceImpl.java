package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.GxGsPz;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.ExtensionPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.*;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class GxGsPzServiceImpl implements GxGsPzService{

    private static final Logger syslog = LoggerFactory.getLogger(GxGsPzServiceImpl.class);
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

    /**
     * 工序工时配置查看
     */
    public AjaxResult queryGxGsPzList(GxGsPzBean gxGsPzBean, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = GxGsPzSql.queryGxGsPzList(gxGsPzBean);
            List<GxGsPzBean> forList = JDBCUtils.getForList(conn, GxGsPzBean.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                List<GxGsPzBean> forList1 = JDBCUtils.getForList(conn, GxGsPzBean.class, sql.toString());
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
     * 工序工时配置
     * 新增/修改
     */
    public AjaxResult updateGxGsPzInfo(GxGsPzBean gxGsPzBean) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //判断是新增还是修改;
            if (gxGsPzBean.getID() == null || gxGsPzBean.getID().equals("")) {
                //校验是否重复;
                StringBuilder sql = GxGsPzSql.jYqueryGxGsPzList(gxGsPzBean);
                List<GxGsPzBean> forList = JDBCUtils.getForList(conn, GxGsPzBean.class,sql.toString());
                if(forList != null && forList.size() > 0){
                    throwException("新增工序工时配置数据重复了！", -1);
                }

                //新增
                //参数校验
                GxGsJY(gxGsPzBean);
                gxGsPzBean.setID(UUID.randomUUID().toString());
                gxGsPzBean.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                gxGsPzBean.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                gxGsPzBean.setMOMDATASTATE("0");
                //新增
                StringBuilder insert_sql = GxGsPzSql.insertGxGsSql(gxGsPzBean);
                int update = JDBCUtils.update(conn, insert_sql.toString(),
                        gxGsPzBean.getID(), gxGsPzBean.getMOMBJSTYLE(), gxGsPzBean.getMOMLJSTYLE(),
                        gxGsPzBean.getMOMPROCESSNO(), gxGsPzBean.getMOMPROCESSNAME(), gxGsPzBean.getMOMDATASTATE(),
                        gxGsPzBean.getMOMCREATEEDIT_CREATEDBY(),
                        gxGsPzBean.getMOMCREATEEDIT_CREATEDON());
                if (update == 0) {
                    throwException("新增工序工时配置数据异常【sql】！", -1);
                }
            } else {

                //校验是否重复;
                StringBuilder sql = GxGsPzSql.jYqueryGxGsPzList(gxGsPzBean);
                List<GxGsPzBean> forList = JDBCUtils.getForList(conn, GxGsPzBean.class,sql.toString());
                if(forList != null && forList.size() > 0){
                    throwException("编辑工序工时配置数据重复了！", -1);
                }



                //修改
                //参数校验
                GxGsJY(gxGsPzBean);

                gxGsPzBean.setMOMCREATEEDIT_LASTCHANGEDBY(LoginPersonInfo.getLoginPersonInfo());
                gxGsPzBean.setMOMCREATEEDIT_LASTCHANGEDON(new java.sql.Date(new Date().getTime()));

                //修改
                StringBuilder update_sql = GxGsPzSql.updateGxGsSql(gxGsPzBean);
                int update = JDBCUtils.update(conn, update_sql.toString(),
                        gxGsPzBean.getMOMBJSTYLE(), gxGsPzBean.getMOMLJSTYLE(), gxGsPzBean.getMOMPROCESSNO(), gxGsPzBean.getMOMPROCESSNAME(),
                        gxGsPzBean.getMOMCREATEEDIT_LASTCHANGEDBY(), gxGsPzBean.getMOMCREATEEDIT_LASTCHANGEDON(), gxGsPzBean.getID());
                if (update == 0) {
                    throwException("修改工序工时配置数据异常【sql】！", -1);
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

    private void GxGsJY(GxGsPzBean gxGsPzBean) throws BaseException {
        if (StringUtils.isNull(gxGsPzBean.getMOMBJSTYLE())) {
            throwException("部件类型为空!!!", -1);
        }
        if (StringUtils.isNull(gxGsPzBean.getMOMLJSTYLE())) {
            throwException("零件类型为空!!!", -1);
        }
        if (StringUtils.isNull(gxGsPzBean.getMOMPROCESSNO())) {
            throwException("工序编码为空!!!", -1);
        }
        if (StringUtils.isNull(gxGsPzBean.getMOMPROCESSNAME())) {
            throwException("工序名称为空!!!", -1);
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


    public AjaxResult deleteGxGsPzInfo(GxGsPzBean gxGsPzBean) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //删除主表，对应的明细表也会删除;
            String id = gxGsPzBean.getID();
            //删除主表;
            StringBuilder zb_sql = GxGsPzSql.deleteGxGsPz(id);
            int update111 = JDBCUtils.update(conn, zb_sql.toString());
            if (update111 == 0) {
                throwException("删除工序工时配置数据异常【sql】！", -1);
            }
            //删除明细表；
            StringBuilder mxb_sql = GxGsPzSql.deleteGxGsPzMx(id);
            JDBCUtils.update(conn, mxb_sql.toString());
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


    public AjaxResult queryGxGsPzMxList(GxGsPzBean gxGsPzBean) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据主表ID，查询明细表;
            StringBuilder sql = GxGsPzSql.queryGxGsPzMxListSQL(gxGsPzBean);
            //查询明细，不需要分页
            List<GxGsPzMxBean> forList = new ArrayList<>();
            forList = JDBCUtils.getForList(conn, GxGsPzMxBean.class, sql.toString());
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

    public AjaxResult updateGxGsPzMxInfo(GxGsPzMxBean gxGsPzMxBean) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //判断是新增还是修改;
            if (gxGsPzMxBean.getID() == null || gxGsPzMxBean.getID().equals("")) {


                //根据主表ID，查询明细表;
                StringBuilder sql = GxGsPzSql.jYqueryGxGsPzMxListSQL(gxGsPzMxBean);
                //查询明细，不需要分页
                List<GxGsPzMxBean> forList = new ArrayList<>();
                forList = JDBCUtils.getForList(conn, GxGsPzMxBean.class, sql.toString());
                if(forList != null && forList.size() > 0){
                    throwException("新增工序工时配置明细数据重复了！", -1);
                }

                //新增
                //参数校验
                GxGsMxJY(gxGsPzMxBean);
                gxGsPzMxBean.setID(UUID.randomUUID().toString());
                gxGsPzMxBean.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                gxGsPzMxBean.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                gxGsPzMxBean.setMOMDATASTATE("0");
                //新增
                StringBuilder insert_sql = GxGsPzSql.insertGxGsMxSql(gxGsPzMxBean);
                int update = JDBCUtils.update(conn, insert_sql.toString(),
                        gxGsPzMxBean.getID(),gxGsPzMxBean.getMOMCSBM(),gxGsPzMxBean.getMOMCSMC(),gxGsPzMxBean.getMOMCSSQL(),
                        gxGsPzMxBean.getMOMDATASTATE(),gxGsPzMxBean.getPID(),
                        gxGsPzMxBean.getMOMCREATEEDIT_LASTCHANGEDBY(),gxGsPzMxBean.getMOMCREATEEDIT_CREATEDON());
                if (update == 0) {
                    throwException("新增工序工时配置明细数据异常【sql】！", -1);
                }
            } else {

                //根据主表ID，查询明细表;
                StringBuilder sql = GxGsPzSql.jYqueryGxGsPzMxListSQL(gxGsPzMxBean);
                //查询明细，不需要分页
                List<GxGsPzMxBean> forList = new ArrayList<>();
                forList = JDBCUtils.getForList(conn, GxGsPzMxBean.class, sql.toString());
                if(forList != null && forList.size() > 0){
                    throwException("编辑工序工时配置明细数据重复了！", -1);
                }


                //修改
                //参数校验
                GxGsMxJY(gxGsPzMxBean);
                gxGsPzMxBean.setMOMCREATEEDIT_LASTCHANGEDBY(LoginPersonInfo.getLoginPersonInfo());
                gxGsPzMxBean.setMOMCREATEEDIT_LASTCHANGEDON(new java.sql.Date(new Date().getTime()));
                //修改
                StringBuilder update_sql = GxGsPzSql.updateGxGsMxSql(gxGsPzMxBean);
                int update = JDBCUtils.update(conn, update_sql.toString(),
                        gxGsPzMxBean.getMOMCSBM(),gxGsPzMxBean.getMOMCSMC(),gxGsPzMxBean.getMOMCSSQL(),
                        gxGsPzMxBean.getMOMCREATEEDIT_LASTCHANGEDBY(),gxGsPzMxBean.getMOMCREATEEDIT_LASTCHANGEDON(),gxGsPzMxBean.getID());
                if (update == 0) {
                    throwException("修改工序工时配置数据异常【sql】！", -1);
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

    private void GxGsMxJY(GxGsPzMxBean gxGsPzMxBean) throws BaseException {
        if (StringUtils.isNull(gxGsPzMxBean.getMOMCSBM())) {
            throwException("影响参数编码为空!!!", -1);
        }
        if (StringUtils.isNull(gxGsPzMxBean.getMOMCSMC())) {
            throwException("影响参数名称为空!!!", -1);
        }
        if (StringUtils.isNull(gxGsPzMxBean.getMOMCSSQL())) {
            throwException("影响参数SQL为空!!!", -1);
        }
        if (StringUtils.isNull(gxGsPzMxBean.getPID())) {
            throwException("主表ID为空!!!", -1);
        }
    }


    public AjaxResult deleteGxGsPzMxInfo(GxGsPzMxBean gxGsPzMxBean) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //删除明细表；
            StringBuilder mxb_sql = GxGsPzSql.deleteGxGsPzMx111(gxGsPzMxBean.getID());
            int update = JDBCUtils.update(conn, mxb_sql.toString());
            if (update == 0) {
                throwException("修改工序工时配置数据异常【sql】！", -1);
            }
            conn.commit();
            return AjaxResult.success("删除成功！");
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
     * 根据派工单ID，查询对应的工时信息
     */
    public AjaxResult findGsInfoByDispatchorder(GxGsPzMxBean gxGsPzMxBean) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            syslog.error("=================根据派工单ID，查询对应的工时信息开始================="+dateFormat.format(new Date()));
            syslog.error("=================根据派工单ID，查询对应的工时信息开始================="+dateFormat.format(new Date()));

            Map map222 = new HashMap();
            //根据派工单的id，查询零件的类型和部件的类型;
            StringBuilder dispatch_sql = GxGsPzSql.findDispatchorderSql(gxGsPzMxBean);
            List<DispatchingOrder> dispatchingOrderList = JDBCUtils.getForList(conn,DispatchingOrder.class,dispatch_sql.toString());
            if(dispatchingOrderList == null || dispatchingOrderList.size() == 0){
                //查不到数据
                throwException("根据派工单ID,查询不到派工单信息！", -1);
            }
            DispatchingOrder dispatchingOrder = dispatchingOrderList.get(0);
            String processno = dispatchingOrder.getPROCESSNO();
            if(StringUtils.isEmpty(processno)){
                throwException("工序编码为空！", -1);
            }
            String processname = dispatchingOrder.getPROCESSNAME();
            //封装接口数据;
            Map<String,Object> map = new HashMap<>();
            map.put("cpType","MOM");
            map.put("bjType","集箱");
            map.put("ljType","筒身");
            map.put("processCode",processno);
            map.put("processName",processname);
            //查询工序工时配置信息;
            StringBuilder gsgxInfoSql = GxGsPzSql.queryGxGsPzMxListSQLByPgd(dispatchingOrder);
            List<GxGsPzMxBean> gsgxPzInfoforList = JDBCUtils.getForList(conn, GxGsPzMxBean.class, gsgxInfoSql.toString());
            if(gsgxPzInfoforList == null || gsgxPzInfoforList.size() == 0){
                throwException("根据派工单信息,查询不到工序工时配置信息！", -1);
            }
            //请求接口;
            syslog.error("=====================获取【工序工时影响因素接口1】的请求参数：" + JSONUtils.map2Json(map));
            //请求集控系统接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(map));
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url("http://10.81.132.50:8080/api/JxMomApi/PostStandParms")
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .build();
            try {
                Response response = client.newCall(request).execute();
                String returnDate = response.body().string();
                syslog.error("================返回结果："+returnDate);

                if (response.code() == 200) {
                    List<Map<String,Object>>  mapList = (List<Map<String, Object>>) JSONUtils
                            .readJson2ListFormat(returnDate,List.class,Map.class,"yyyy-mm-dd hh24:ss");
                    for (Map<String, Object> stringObjectMap : mapList) {
                        String parmCode = stringObjectMap.get("parmCode").toString();
                        String value = getZxSql(parmCode,gsgxPzInfoforList,conn,gxGsPzMxBean.getID());
                        if(StringUtils.isNotEmpty(value)){
                            stringObjectMap.put("parmValue",value);
                        }
                    }
                    //数据补充后，请求第二个接口；
                    syslog.error("=====================获取【工序工时影响因素接口2】的请求参数：" + JSONUtils.listToJson(mapList));
                    //请求集控系统接口;
                    RequestBody body222 = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.listToJson(mapList));
                    OkHttpClient client222 = new OkHttpClient();
                    Request request222 = new Request.Builder()
                            .url("http://10.81.132.50:8080/api/JxMomApi/CalcHourByStand")
                            .method("POST", body222)
                            .addHeader("Content-Type", "application/json")
                            .build();
                    Response response222 = client222.newCall(request222).execute();
                    String returnDate222 = response222.body().string();

                    syslog.error("================返回结果："+returnDate222);

                    if (response222.code() == 200) {
                        //转Map;
                        map222 = JSONUtils.readJson2Object(returnDate222, Map.class);
                    }
                } else {
                    throwException("获取【工序工时影响因素2】接口异常", -1);
                }
            } catch (IOException e) {
                throwException("获取【工序工时影响因素2】接口异常:" + e.getMessage(), -1);
            }

            syslog.error("=================根据派工单ID，查询对应的工时信息结束================="+dateFormat.format(new Date()));
            syslog.error("=================根据派工单ID，查询对应的工时信息结束================="+dateFormat.format(new Date()));


            conn.commit();
            return AjaxResult.success("查询成功！",map222);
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
            syslog.error("=================根据派工单ID，查询对应的工时信息结束================="+dateFormat.format(new Date()));
            syslog.error("=================根据派工单ID，查询对应的工时信息结束================="+dateFormat.format(new Date()));
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private String getZxSql(String parmCode, List<GxGsPzMxBean> gsgxPzInfoforList,Connection conn,String id) throws BaseException {
        String momcssql = "";
        for (GxGsPzMxBean gsPzMxBean : gsgxPzInfoforList) {
            if(parmCode.equals(gsPzMxBean.getMOMCSBM())){
                momcssql = gsPzMxBean.getMOMCSSQL();
                break;
            }
        }
        if(momcssql.equals("")){
            return "";
        }
        System.out.println("===============执行SQL:"+momcssql);
        //执行SQL;
        String value = JDBCUtils.getValue(conn, momcssql,id);
        return  value;
    }




}
