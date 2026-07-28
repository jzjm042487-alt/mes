package com.yuejun.springboot.fgmjk.Bom;


import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomScgl;
import com.yuejun.springboot.fgmjk.ConstantAllocation;
import com.yuejun.springboot.fgmjk.util.*;
import okhttp3.*;
import javax.servlet.http.Cookie;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class BomServiceImpl {

    private static final Pattern UUID_PATTERN = Pattern.compile(
            "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    /**
     * BOM信息查询
     *
     * @param bom
     * @param limitlength
     * @param startpage
     * @return
     */
    public AjaxResult findBomList(Bom bom, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder bomListSql = BomSql.bomListSql(bom);
            List<Bom> forList = JDBCUtils.getForList(conn, Bom.class,
                    StringUtils.getPageSqlByOracle(bomListSql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                StringBuilder bomCountSql = BomSql.bomCountSql(bom);
                BigDecimal value = JDBCUtils.getValue(conn, bomCountSql.toString());
                totality = value.intValue();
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

    public AjaxResult findPartDraw(Bom bom) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder bjthListSql = BomSql.findPartDraw(bom);
            List<Bom> forList = JDBCUtils.getForList(conn, Bom.class,
                    StringUtils.getPageSqlByOracle(bjthListSql.toString(), 50, 1).toString());
            conn.commit();
            return AjaxResult.success("查询成功！", forList);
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

    public AjaxResult findProcessLineList(ProcessRoute processroute, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = BomSql.findGYLX(processroute);
            List<ProcessRoute> forList = JDBCUtils.getForList(conn, ProcessRoute.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                StringBuilder countSql = BomSql.findGYLXCount(processroute);
                BigDecimal value = JDBCUtils.getValue(conn, countSql.toString());
                totality = value.intValue();
                if(forList.get(0).getSSBJGUID().contains("MX")){
                     //一体化数据;
                     // 批量查询映射，避免每条数据都单独查一次（N+1 查询）
                     Set<String> allCardIds = new LinkedHashSet<>();
                     for (ProcessRoute processRoute : forList) {
                         String momfilenumbers = processRoute.getMOMFILENUMBERS();
                         if (StringUtils.isEmpty(momfilenumbers)) {
                             continue;
                         }
                         String[] splitIds = momfilenumbers.split(",");
                         for (String id : splitIds) {
                             if (StringUtils.isNotEmpty(id)) {
                                 allCardIds.add(id.trim());
                             }
                         }
                     }

                     if (!allCardIds.isEmpty()) {
                         String allCardIdsStr = allCardIds.stream().collect(Collectors.joining(","));
                         StringBuilder cardNameHzSql = BomSql.findCardNameHzByCardIdsBatch(allCardIdsStr);
                         List<ProcessRoute> cardNameHzList = JDBCUtils.getForList(conn, ProcessRoute.class, cardNameHzSql.toString());

                         Map<String, List<String>> cardIdToFileNos = new HashMap<>();
                         if (cardNameHzList != null && !cardNameHzList.isEmpty()) {
                             for (ProcessRoute cardNameHz : cardNameHzList) {
                                 if (StringUtils.isEmpty(cardNameHz.getID()) || StringUtils.isEmpty(cardNameHz.getMOMFILENUMBERS())) {
                                     continue;
                                 }
                                 cardIdToFileNos.computeIfAbsent(cardNameHz.getID(), k -> new ArrayList<>()).add(cardNameHz.getMOMFILENUMBERS());
                             }
                         }

                         for (ProcessRoute processRoute : forList) {
                             String momfilenumbers = processRoute.getMOMFILENUMBERS();
                             if (StringUtils.isEmpty(momfilenumbers)) {
                                 continue;
                             }
                             LinkedHashSet<String> mergedFileNos = new LinkedHashSet<>();
                             String[] splitIds = momfilenumbers.split(",");
                             for (String id : splitIds) {
                                 String trimId = id == null ? "" : id.trim();
                                 if (StringUtils.isEmpty(trimId)) {
                                     continue;
                                 }
                                 List<String> fileNos = cardIdToFileNos.get(trimId);
                                 if (fileNos != null && !fileNos.isEmpty()) {
                                     mergedFileNos.addAll(fileNos);
                                 }
                             }
                             if (!mergedFileNos.isEmpty()) {
                                 processRoute.setMOMFILENUMBERSHZ(mergedFileNos.stream().collect(Collectors.joining(",")));
                             }
                         }
                     }
                 }else{

                     for (ProcessRoute processRoute : forList) {
                         String momfilenumbers = processRoute.getMOMFILENUMBERS();
                         if (!StringUtils.isEmpty(momfilenumbers)) {
                             processRoute.setMOMFILENUMBERSHZ(momfilenumbers);
                         }
                     }
                 }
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

    public AjaxResult findProcessLineMxList(ProcessRoute processroute) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = BomSql.findGYLXMX(processroute);
            List<ProcessRouteMx> forList = JDBCUtils.getForList(conn, ProcessRouteMx.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), 5000, 1).toString());
            if(forList != null && forList.size() > 0){
                boolean isYthData = forList.stream().anyMatch(item -> containsUuid(item.getMOMFILENUMBERS()));
                if(isYthData){
                    // 一体化数据：批量查询映射，避免每条数据都单独查一次（N+1 查询）
                    Set<String> allCardIds = new LinkedHashSet<>();
                    for (ProcessRouteMx processRouteMx : forList) {
                        String momfilenumbers = processRouteMx.getMOMFILENUMBERS();
                        if (StringUtils.isEmpty(momfilenumbers)) {
                            continue;
                        }
                        String[] splitIds = momfilenumbers.split(",");
                        for (String id : splitIds) {
                            if (StringUtils.isNotEmpty(id)) {
                                allCardIds.add(id.trim());
                            }
                        }
                    }

                    if (!allCardIds.isEmpty()) {
                        String allCardIdsStr = allCardIds.stream().collect(Collectors.joining(","));
                        StringBuilder cardNameHzSql = BomSql.findCardNameHzByCardIdsBatch(allCardIdsStr);
                        List<ProcessRouteMx> cardNameHzList = JDBCUtils.getForList(conn, ProcessRouteMx.class, cardNameHzSql.toString());

                        Map<String, List<String>> cardIdToFileNos = new HashMap<>();
                        if (cardNameHzList != null && !cardNameHzList.isEmpty()) {
                            for (ProcessRouteMx cardNameHz : cardNameHzList) {
                                if (StringUtils.isEmpty(cardNameHz.getID()) || StringUtils.isEmpty(cardNameHz.getMOMFILENUMBERS())) {
                                    continue;
                                }
                                cardIdToFileNos.computeIfAbsent(cardNameHz.getID(), k -> new ArrayList<>()).add(cardNameHz.getMOMFILENUMBERS());
                            }
                        }

                        for (ProcessRouteMx processRouteMx : forList) {
                            String momfilenumbers = processRouteMx.getMOMFILENUMBERS();
                            if (StringUtils.isEmpty(momfilenumbers)) {
                                continue;
                            }
                            LinkedHashSet<String> mergedFileNos = new LinkedHashSet<>();
                            String[] splitIds = momfilenumbers.split(",");
                            for (String id : splitIds) {
                                String trimId = id == null ? "" : id.trim();
                                if (StringUtils.isEmpty(trimId)) {
                                    continue;
                                }
                                List<String> fileNos = cardIdToFileNos.get(trimId);
                                if (fileNos != null && !fileNos.isEmpty()) {
                                    mergedFileNos.addAll(fileNos);
                                }
                            }
                            if (!mergedFileNos.isEmpty()) {
                                processRouteMx.setMOMFILENUMBERSHZ(mergedFileNos.stream().collect(Collectors.joining(",")));
                            }
                        }
                    }
                }else{
                    //T5
                    for (ProcessRouteMx processRouteMx : forList) {
                        String momfilenumbers = processRouteMx.getMOMFILENUMBERS();
                        if (!StringUtils.isEmpty(momfilenumbers)) {
                            processRouteMx.setMOMFILENUMBERSHZ(momfilenumbers);
                        }
                    }

                }
            }


            conn.commit();
            return AjaxResult.success("查询成功！", forList);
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
     * 一体化：文件号（CARDNAMEHZ）模糊搜索
     */
    public AjaxResult findYthFileNumberFuzzy(YthFileNumberFuzzyRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (request == null || StringUtils.isEmpty(request.getKeyword())) {
                throwException("搜索关键字不能为空！", -1);
            }
            String keywordSafe = request.getKeyword().trim().replace("'", "''");
            StringBuilder sql = BomSql.findYthFileNumberFuzzy(keywordSafe);
            List<YthFileNumberFuzzyItem> forList = JDBCUtils.getForList(conn, YthFileNumberFuzzyItem.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), 200, 1).toString());
            conn.commit();
            return AjaxResult.success("查询成功！", forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 文件汇总：按文件号（FILENAME）模糊搜索，最多返回 200 条
     */
    public AjaxResult findFileNameFuzzy(YthFileNumberFuzzyRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (request == null || StringUtils.isEmpty(request.getKeyword())) {
                throwException("搜索关键字不能为空！", -1);
            }
            String keywordSafe = request.getKeyword().trim().replace("'", "''");
            StringBuilder sql = BomSql.findFileSummaryByFileNameFuzzy(keywordSafe);
            List<YthFileNumberFuzzyItem> forList = JDBCUtils.getForList(conn, YthFileNumberFuzzyItem.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), 200, 1).toString());
            conn.commit();
            return AjaxResult.success("查询成功！", forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private boolean containsUuid(String momfilenumbers) {
        if (StringUtils.isEmpty(momfilenumbers)) {
            return false;
        }
        String[] values = momfilenumbers.split(",");
        for (String value : values) {
            if (value != null && UUID_PATTERN.matcher(value.trim()).matches()) {
                return true;
            }
        }
        return false;
    }

    public AjaxResult findPartBBDraw(Bom bom) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            StringBuilder bjthListSql = BomSql.findPartBBDraw(bom);
            List<Bom> forList = JDBCUtils.getForList(conn, Bom.class,
                    StringUtils.getPageSqlByOracle(bjthListSql.toString(), 50, 1).toString());
            conn.commit();
            return AjaxResult.success("查询成功！", forList);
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
     * 零件类别查询（按照车间）
     *
     * @param bom
     * @return
     */
    public AjaxResult findLjLbList(Bom bom) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = BomSql.findLjLbList(bom);
            List<Bom> forList = JDBCUtils.getForList(conn, Bom.class, sql.toString());
            conn.commit();
            return AjaxResult.success("查询成功！", forList);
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
     * 零件类别更新;
     *
     * @param bomList
     * @return
     */
    public AjaxResult updateLjLbList(List<Bom> bomList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            for (Bom bom : bomList) {
                if (StringUtils.isEmpty(bom.getNEWLJLB())) {
                    throwException("零件类别不能为空！！！", -1);
                }
                //根据物料ID，更新物料表，零件清单表，零件订单表及分批表；
                String momcomponentid = bom.getMOMCOMPONENTID();
                String newljlb = bom.getNEWLJLB();

                //1.物料表
                StringBuilder wl_update = BomSql.updateWl(momcomponentid, newljlb);
                int update1 = JDBCUtils.update(conn, wl_update.toString());
                if (update1 == 0) {
                    throwException("物料更新失败！！！", -1);
                }
                //2.零件清单表
                StringBuilder ljqd_update = BomSql.updateLjqd(momcomponentid, newljlb);
                int update2 = JDBCUtils.update(conn, ljqd_update.toString());
                if (update2 == 0) {
                    throwException("零件清单表更新失败！！！", -1);
                }
                //3.零件订单表
                StringBuilder ljdd_update = BomSql.updateLjdd(momcomponentid, newljlb);
                JDBCUtils.update(conn, ljdd_update.toString());

                //4.零件订单分批表
                StringBuilder ljddfp_update = BomSql.updateLjddfp(momcomponentid, newljlb);
                JDBCUtils.update(conn, ljddfp_update.toString());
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
     * 抛出错误
     *
     * @param argErrMessage 异常信息
     */
    private void throwException(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }

    public AjaxResult updateProcessRoutList(List<ProcessRoute> processRouteList) {
        Connection conn = null;
        try {

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if (processRouteList == null || processRouteList.size() == 0) {
                throwException("请求参数为空！！！", -1);
            }

            for (ProcessRoute processRoute : processRouteList) {
                String id = processRoute.getID();
                String momnewfilenumbers = processRoute.getMOMNEWFILENUMBERS();
                if (StringUtils.isEmpty(id)) {
                    throwException("工艺路线ID为空！！！", -1);
                }

                if (StringUtils.isEmpty(momnewfilenumbers)) {
                    throwException("工艺文件号为空！！！", -1);
                }

                //校验之前是否存在文件号;如果存在，判断是否生成了工艺路线明细
                if (StringUtils.isEmpty(processRoute.getMOMFILENUMBERS())) {
                    //更新工艺路线ID;
                    StringBuilder updateProcessRoutSql = BomSql.updateProcessRoutSql(processRoute);
                    int update1 = JDBCUtils.update(conn, updateProcessRoutSql.toString());
                    if (update1 == 0) {
                        throwException("工艺文件号更新失败！！！", -1);
                    }
                    //更新BOM里面的零件类别
                    updateLjLb(processRouteList,conn);
                } else {
                    //判断是否生成了工艺路线明细；
                    StringBuilder findProcessRouteMxSql = BomSql.findProcessRouteMxSql(processRoute);
                    List<ProcessRouteMx> findProcessRouteMxList = JDBCUtils.getForList(conn, ProcessRouteMx.class, findProcessRouteMxSql.toString());
                    if (findProcessRouteMxList == null || findProcessRouteMxList.size() == 0) {
                        //更新工艺路线ID;
                        StringBuilder updateProcessRoutSql = BomSql.updateProcessRoutSql(processRoute);
                        int update1 = JDBCUtils.update(conn, updateProcessRoutSql.toString());
                        if (update1 == 0) {
                            throwException("工艺文件号更新失败！！！", -1);
                        }
                        //更新BOM里面的零件类别
                        updateLjLb(processRouteList,conn);
                    } else {
                        throwException("【" + momnewfilenumbers + "】该文件号已匹配工艺卡！！！", -1);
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

    private void updateLjLb(List<ProcessRoute> processRouteList,Connection conn) throws BaseException {
        if(StringUtils.isEmpty(processRouteList.get(0).getBOMID())){
            throwException("BOMID必传！", -1);
        }
        if(StringUtils.isNotEmpty(processRouteList.get(0).getMOMBY9())){
           //更新零件类别
           StringBuilder sql =  BomSql.updateLjLbSql(processRouteList.get(0));
            int update1 = JDBCUtils.update(conn, sql.toString());
            if (update1 == 0) {
                throwException("BOM更新失败！！！", -1);
            }
        }
    }





    public AjaxResult updateProcessLineMxInfo(ProcessRoute processroute) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String momqualitypoint = processroute.getMOMQUALITYPOINT();
            StringBuilder sql = new StringBuilder("");
            if (StringUtils.isEmpty(momqualitypoint)) {
                //将质检点设置为空；
                sql = BomSql.updateZJD(processroute.getID());
            } else {
                sql = BomSql.updateZJD(processroute.getID(), processroute.getMOMQUALITYPOINT());
            }
            int update = JDBCUtils.update(conn, sql.toString());

            if (update == 0) {
                throwException("更新工艺路线明细失败！！！", -1);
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

    public AjaxResult updateBjBB(DgMomScgl scgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验
            checkBbUpdate(scgl);
            //更新部件订单下料时使用的部件版本；
            StringBuilder updateSql = BomSql.updateBjBBSql(scgl);
            int update = JDBCUtils.update(conn, updateSql.toString());
            if (update == 0) {
                throwException("更新部件订单下料时，使用的部件版本失败了！！！", -1);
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

    private void checkBbUpdate(DgMomScgl scgl) throws BaseException {
        if (scgl == null) {
            throwException("请求参数不能为空！", -1);
        }
        if (StringUtils.isEmpty(scgl.getMOMJOBNUMBER())) {
            throwException("工号不能为空！", -1);
        }
        if (StringUtils.isEmpty(scgl.getMOMPARTSDRAWINGNUMBER())) {
            throwException("部件号不能为空！", -1);
        }
        if (StringUtils.isEmpty(scgl.getSSBJBB())) {
            throwException("部件版本不能为空！", -1);
        }

    }

    public AjaxResult findBjBBList(DgMomScgl scgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据部件号，查询部件所有的部件版本;
            StringBuilder findBjBbSql = BomSql.findBjBbSql(scgl);
            List<DgMomScgl> forList = JDBCUtils.getForList(conn, DgMomScgl.class, findBjBbSql.toString());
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


    /**
     * 根据工号和部件号，查询部件订单,
     * 再根据部件订单上绑定的ssbjguid获取对应的工艺数据
     */
    public AjaxResult findprocessRouteList(DgMomScgl scgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<ProcessRoute> processRouteList = new ArrayList<>();
//            //根据工号和部件号，查询部件订单
//            StringBuilder sql = BomSql.findPartInfo(scgl);
//            DgMomScgl instance = JDBCUtils.getInstance(conn, DgMomScgl.class, sql.toString());
//            if(instance == null || instance.getSSBJID() == null){
//                throwException("该部件未下发，请先下发后再操作", -1);
//            }
            //根据部件订单上绑定的ssbjguid获取对应的工艺数据
            StringBuilder sql2 = BomSql.findGylxSql(scgl.getSSBJID());
            processRouteList = JDBCUtils.getForList(conn, ProcessRoute.class, sql2.toString());
            conn.commit();
            return AjaxResult.success("操作成功！", processRouteList, processRouteList.size());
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

    public AjaxResult findBjddList(DgMomScgl scgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomScgl> instanceListReturn = new ArrayList<>();

            List<DgMomScgl> instanceList = new ArrayList<>();
            StringBuilder sql = BomSql.findBjddList(scgl);
            instanceList = JDBCUtils.getForList(conn, DgMomScgl.class, sql.toString());
            if (instanceList == null || instanceList.size() == 0) {
                throwException("该计划时间段内没有106的部件订单", -1);
            }
            //工艺路线不包含外购但是包含106，并且工艺卡为空的数据;
            //数据过滤；
            for (DgMomScgl dgMomScgl : instanceList) {
                List<ProcessRoute> processRouteList = new ArrayList<>();
                //查询工艺数据
                StringBuilder sql2 = BomSql.findGylxSql111(dgMomScgl.getSSBJID());
                processRouteList = JDBCUtils.getForList(conn, ProcessRoute.class, sql2.toString());
                if (processRouteList != null && processRouteList.size() > 0) {
                    instanceListReturn.add(dgMomScgl);
                }
            }
            conn.commit();
            return AjaxResult.success("操作成功！", instanceListReturn);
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

    public AjaxResult createProcessRoute(List<String> BJINFO) {
        List<String> drawings = new ArrayList<>(); //用于保存分隔后的部件号

        //判断部件信息是否为空
        Assert.notEmpty(BJINFO, "部件信息为空");
        for (int i = 0; i < BJINFO.size(); i++) {
            drawings.add(BJINFO.get(i).split("--")[1]);
        }
        //对部件号去重
        System.out.println(drawings);
        drawings = drawings.stream().distinct().collect(Collectors.toList());
        System.out.println(drawings);
       // 创建 OkHttp 客户端（可复用）
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS) // 连接超时 10s
                .readTimeout(300, java.util.concurrent.TimeUnit.SECONDS)   // 读取超时 5min
                .build();
        MediaType mediaType = MediaType.parse("text/plain");
        RequestBody emptyBody = RequestBody.create(mediaType, ""); // 空 body

        for (String partNo : drawings) {
            System.out.println("开始处理部件: " + partNo);

            try {
                String url = ConstantAllocation.GYLXJKDZ
                        + "/yuejun/esbService/esbDgHttpApi/toGenerateProcessRouteMX/"
                        + partNo + "/106";

                System.out.println("请求接口 URL: " + url);

                Request request = new Request.Builder()
                        .url(url)
                        .method("POST", emptyBody)
                        .addHeader("Content-Type", "application/json;charset=UTF-8")
                        .addHeader("Accept", "*/*")
                        .build();

                try (Response response = client.newCall(request).execute()) {
                    String resultMsg = response.body() != null ? response.body().string() : "";

                    if (!response.isSuccessful()) {
                        System.err.println("部件 [" + partNo + "] 请求失败，状态码: " + response.code() + "，响应: " + resultMsg);
                        throw new RuntimeException("HTTP 错误，状态码: " + response.code() + ", 响应: " + resultMsg);
                    }

                    System.out.println("部件 [" + partNo + "] 成功，响应: " + resultMsg);
                }
            } catch (Exception e) {
                System.err.println("调用生成工艺路线接口发生异常: " + e.getMessage());
                throw new RuntimeException("调用生成工艺路线接口失败，部件号: " + partNo, e);
            }
        }

        return AjaxResult.success("操作成功！");
    }

    public AjaxResult createScrollPlanTwo(List<String> BJINFO) {

        String caf_web_session = "";
        ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = servletRequestAttributes.getRequest();
        javax.servlet.http.Cookie[] cookies = request.getCookies();
        if (cookies != null && cookies.length > 0) {
            for (Cookie value : cookies) {
                if ("caf_web_session".equals(value.getName())) {
                    caf_web_session = value.getValue();
                }
            }
        }
        System.out.println("===========session"+caf_web_session);


        Connection conn = null;
        //判断是否为空
        Assert.notEmpty(BJINFO, "部件信息为空");

        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<String> BjOrderIDs = new ArrayList<>(); //用于存储查询到的部件订单id
            for (int i = 0; i < BJINFO.size(); i++) {
                String JobNumber = BJINFO.get(i).split("--")[0]; //存储工号
                String PartsDrawingNumbers = BJINFO.get(i).split("--")[1]; //存储部件号

                //根据工号和部件号，查询部件订单ID
                StringBuilder sql = BomSql.findPartOrderID(JobNumber, PartsDrawingNumbers);
                DgMomScgl instanceList = JDBCUtils.getInstance(conn, DgMomScgl.class, sql.toString());
                assert instanceList != null;
                BjOrderIDs.add(instanceList.getID()); //将找到的ID存入集合中
            }
            //根据部件订单表IDs 获取没有生成派工单，且有工艺路线明细的零件订单分批表ID
            System.out.println(BjOrderIDs);
            StringBuilder sql1 = BomSql.findLjQDFPID(BjOrderIDs);
            List<OrderIDs> LJAndiDs = JDBCUtils.getForList(conn, OrderIDs.class, sql1.toString());

            //判断零件订单分批ID是否为空
            if (LJAndiDs == null){
                return AjaxResult.error("该部件信息下没有零件订单分批数据");
            }
            Assert.notEmpty(LJAndiDs, "没有找到对应的零件订单分批ID");
            List<String> ids = new ArrayList<>(); //用于保存零件订单分批ID
            for (int i = 0; i < LJAndiDs.size(); i++) {
                ids.add(LJAndiDs.get(i).getID());
            }
            //调用第三方接口，生成派工单
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                //构建请求参数
                String fpids = String.join(",", ids);
                String jsonBody = "{\"ids\": \"" + fpids + "\"}";
                System.out.println("请求参数格式为" + jsonBody);

                HttpPut put = new HttpPut(ConstantAllocation.PGD_BY_COMPONENT_ID + "/api/dgmompt/dgmomgl/v1.0/dgmomglljfpdd_frm/service/batchgeneratedispatchlist");
                put.setHeader("Content-Type", "application/json; charset=UTF-8");
                put.setHeader("Cookie", "caf_web_session="+caf_web_session);

                put.setEntity(new StringEntity(jsonBody, StandardCharsets.UTF_8));

                try (CloseableHttpResponse response = client.execute(put)) {
                    int status = response.getStatusLine().getStatusCode();
                    String responseBody = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);


                    System.out.println("状态码: " + status);
                    System.out.println("响应: " + responseBody);

                    if (status != 200){
                        return AjaxResult.error("操作失败 ");
                    }

                }
            } catch (Exception e) {
                e.printStackTrace();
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

    public AjaxResult updateBomLjLb(ProcessRoute processroute) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<ProcessRoute> processRouteList = new ArrayList<>();
            processRouteList.add(processroute);
            //更新BOM里面的零件类别
            updateLjLb(processRouteList,conn);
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
}
