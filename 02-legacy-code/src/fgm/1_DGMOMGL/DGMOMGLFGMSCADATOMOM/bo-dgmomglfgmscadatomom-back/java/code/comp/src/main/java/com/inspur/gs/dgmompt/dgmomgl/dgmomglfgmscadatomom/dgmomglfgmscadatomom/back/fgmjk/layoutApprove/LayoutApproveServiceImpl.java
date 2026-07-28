package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.layoutApprove;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.util.*;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class LayoutApproveServiceImpl implements LayoutApproveService{


    /**
     * 查询排料记录主表
     */
    public AjaxResult findLayoutRecords(LayoutApprove layoutApprove, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            //每页有多少条
            Integer limitLength = Integer.parseInt(request.getParameter("limitlength"));
            //当前第多少页
            Integer startPage = Integer.parseInt(request.getParameter("startpage"));
            StringBuilder sql = LayoutApproveSql.findLayoutRecordsSql(layoutApprove);
            //查询排料记录主表
            List<LayoutApprove> layoutApproveList = JDBCUtils.getForList(conn, LayoutApprove.class, StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());
            if (layoutApproveList != null && layoutApproveList.size() > 0) {
                //查询部件信息；
                for (LayoutApprove approve : layoutApproveList) {
                    StringBuilder findPartPlanSql = LayoutApproveSql.findPardPlanSql(approve.getMOMPRODUCTIONORDERID());
                    List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
                    if (partPlanList != null && partPlanList.size() > 0) {
                        String partsdrawingnumber = partPlanList.stream().map(LayoutApprove::getMOMPARTSDRAWINGNUMBER).collect(Collectors.joining(","));
                        String jobnumber = partPlanList.stream().map(LayoutApprove::getMOMJOBNUMBER).collect(Collectors.joining(","));
                        approve.setMOMPARTSDRAWINGNUMBER(partsdrawingnumber);
                        approve.setMOMJOBNUMBER(jobnumber);
                    }
                }
                //查询数量；
                List<LayoutApprove> layoutApproveCount = JDBCUtils.getForList(conn, LayoutApprove.class, sql.toString());
                totality = layoutApproveCount.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功", layoutApproveList, totality);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    public AjaxResult findQfTableHeard(LayoutApprove layoutApprove, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<Map<String, String>> tableHeardList = new ArrayList<>();
            //查询段数最大的数据;
            List<Integer> dlength = new ArrayList();
            StringBuilder findQfTableHeardSql = LayoutApproveSql.findQfTableHeardSql(layoutApprove);
            List<DgMomptMomLljwlglpljgqfb> dgMomptMomLljwlglpljgqfbList = JDBCUtils.getForList(conn, DgMomptMomLljwlglpljgqfb.class, findQfTableHeardSql.toString());
            if (dgMomptMomLljwlglpljgqfbList != null && dgMomptMomLljwlglpljgqfbList.size() > 0) {
                for (DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb : dgMomptMomLljwlglpljgqfbList) {
                    String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
                    int length = mompipesection.split(",").length;
                    dlength.add(length);
                }
            }
            Map<String, String> map1 = new HashMap<>();
            map1.put("lm", "材质");
            map1.put("zd", "mommaterialquality");
            tableHeardList.add(map1);

            Map<String, String> map2 = new HashMap<>();
            map2.put("lm", "规格");
            map2.put("zd", "momspecifications");
            tableHeardList.add(map2);

            Map<String, String> map3 = new HashMap<>();
            map3.put("lm", "长度");
            map3.put("zd", "momlength");
            tableHeardList.add(map3);

            Map<String, String> map4 = new HashMap<>();
            map4.put("lm", "数量");
            map4.put("zd", "momnumber");
            tableHeardList.add(map4);
            if (dlength != null && dlength.size() > 0) {
                Integer max = Collections.max(dlength);
                for (int i = 1; i <= max; i++) {
                    Map<String, String> map = new HashMap<>();
                    map.put("lm", "第" + i + "段");
                    map.put("zd", "d" + i);
                    tableHeardList.add(map);
                }
            }

            Map<String, String> map5 = new HashMap<>();
            map5.put("lm", "审批状态");
            map5.put("zd", "momapprovestatus");
            tableHeardList.add(map5);

            Map<String, String> map6 = new HashMap<>();
            map6.put("lm", "排料员");
            map6.put("zd", "createdby");
            tableHeardList.add(map6);

            Map<String, String> map7 = new HashMap<>();
            map7.put("lm", "是否有余料");
            map7.put("zd", "momstockdemand");
            tableHeardList.add(map7);

            conn.commit();
            return AjaxResult.success(tableHeardList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult findQfTableData(LayoutApprove layoutApprove, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            //每页有多少条
            Integer limitLength = Integer.parseInt(request.getParameter("limitlength"));
            //当前第多少页
            Integer startPage = Integer.parseInt(request.getParameter("startpage"));

            List<Map<String, Object>> tableHeardList = new ArrayList<>();
            //查询切法数据;
            StringBuilder findQfTableHeardSql = LayoutApproveSql.findQfTableHeardSql(layoutApprove);
            List<DgMomptMomLljwlglpljgqfb> dgMomptMomLljwlglpljgqfbList = JDBCUtils.getForList(conn, DgMomptMomLljwlglpljgqfb.class, StringUtils.getPageSqlByOracle(findQfTableHeardSql.toString(), limitLength, startPage).toString());
            if (dgMomptMomLljwlglpljgqfbList != null && dgMomptMomLljwlglpljgqfbList.size() > 0) {
                for (DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb : dgMomptMomLljwlglpljgqfbList) {
                    LinkedHashMap<String, Object> map = new LinkedHashMap<>();
                    map.put("mommaterialquality", dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY());
                    map.put("momspecifications", dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS());
                    map.put("momlength", dgMomptMomLljwlglpljgqfb.getMOMLENGTH());
                    map.put("momnumber", dgMomptMomLljwlglpljgqfb.getMOMNUMBER());
                    //段的数据
                    String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
                    String[] dzList = mompipesection.split(",");
                    int length = dzList.length;
                    for (int i = 1; i <= length; i++) {
                        map.put("d" + i, dzList[i - 1]);
                    }
                    map.put("momapprovestatus", dgMomptMomLljwlglpljgqfb.getMOMAPPROVESTATUS());
                    map.put("createdby", dgMomptMomLljwlglpljgqfb.getCREATEDBY());
                    map.put("momstockdemand", dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND().equals("1") ? "是" : "否");
                    map.put("id", dgMomptMomLljwlglpljgqfb.getID());
                    map.put("momstocklength", dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH());
                    tableHeardList.add(map);
                }
                List<DgMomptMomLljwlglpljgqfb> countList = JDBCUtils.getForList(conn, DgMomptMomLljwlglpljgqfb.class, findQfTableHeardSql.toString());
                totality = countList.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功", tableHeardList, totality);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 查询原材料信息
     */
    public AjaxResult findRawMaterialData(LayoutApprove layoutApprove, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询原材料信息
            StringBuilder findRawMaterialDataSql = LayoutApproveSql.findRawMaterialDataSql(layoutApprove);
            List<DgMomptMomglLxRawMaterial> dgMomptMomglLxRawMaterialList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, findRawMaterialDataSql.toString());
            conn.commit();
            return AjaxResult.success(dgMomptMomglLxRawMaterialList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    /**
     * 查询原材料信息
     */
    public AjaxResult findPfRawMaterialData(LayoutApprove layoutApprove, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询原材料信息
            StringBuilder findRawMaterialDataSql = LayoutApproveSql.findPfRawMaterialDataSql(layoutApprove);
            List<DgMomptMomglLxRawMaterial> dgMomptMomglLxRawMaterialList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, findRawMaterialDataSql.toString());
            conn.commit();
            return AjaxResult.success(dgMomptMomglLxRawMaterialList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    /**
     * 切法保存；
     * 新增或者修改通用的;
     */
    public AjaxResult saveQfData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验
            dgMomptMomLljwlglpljgqfb.setMOMDATASTATE("0");
            dgMomptMomLljwlglpljgqfb.setMOMCREATEEDIT_CREATEDBY("冯光明");
            dgMomptMomLljwlglpljgqfb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomptMomLljwlglpljgqfb.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomptMomLljwlglpljgqfb.setMOMAPPROVESTATUS("0");
            //原材料长度
            String momlength = dgMomptMomLljwlglpljgqfb.getMOMLENGTH();
            if (StringUtils.isEmpty(momlength)) {
                throwException("原材料长度不能为空!", -1);
            }
            //原材料下料数量
            String momnumber = dgMomptMomLljwlglpljgqfb.getMOMNUMBER();
            if (StringUtils.isEmpty(momnumber)) {
                throwException("原材料下料数量不能为空!", -1);
            }
            //切法段数
            String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
            if (StringUtils.isEmpty(mompipesection)) {
                throwException("切法段数不能为空!", -1);
            }
            //排料主表ID
            String mompljlbid = dgMomptMomLljwlglpljgqfb.getMOMPLJLBID();
            if (StringUtils.isEmpty(mompljlbid)) {
                throwException("排料主表ID不能为空!", -1);
            }
            //材质
            String mommaterialquality = dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY();
            if (StringUtils.isEmpty(mommaterialquality)) {
                throwException("原材料的材质不能为空!", -1);
            }
            //规格
            String momspecifications = dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS();
            if (StringUtils.isEmpty(momspecifications)) {
                throwException("原材料的规格不能为空!", -1);
            }
            //判断是否有余料;
            String momstockdemand = dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND();
            if (StringUtils.isEmpty(momstockdemand)) {
                throwException("余料状态不能为空!", -1);
            }
            //判断是否有库存ID;
            String kcid = dgMomptMomLljwlglpljgqfb.getKCID();
            if (StringUtils.isEmpty(kcid)) {
                throwException("库存ID不能为空!", -1);
            }
            if (momstockdemand.equals("1")) {
                //余料长度
                String momstocklength = dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH();
                if (StringUtils.isEmpty(momstocklength)) {
                    throwException("余料长度不能为空!", -1);
                }
                //存在余料,余料入库;
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = new DgMomptMomglLxRawMaterial();
                dgMomptMomglLxRawMaterial.setID(UUID.randomUUID().toString());
                dgMomptMomglLxRawMaterial.setMOMBY1(mompljlbid);
                dgMomptMomglLxRawMaterial.setMOMMATERIAL(dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY());
                dgMomptMomglLxRawMaterial.setMOMSPECIFICATION(dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS().replace("φ", "").replace("×", "*"));
                dgMomptMomglLxRawMaterial.setMOMLENGTH(new BigDecimal(MathUtil.divide(momstocklength, 1000, 3)));
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal(momnumber));
                dgMomptMomglLxRawMaterial.setMOMISSURPLUS("1");
                dgMomptMomglLxRawMaterial.setMOMDATASTATE("0");
                dgMomptMomglLxRawMaterial.setMOMCREATEEDIT_CREATEDBY("冯光明");
                dgMomptMomglLxRawMaterial.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomptMomglLxRawMaterial.setVERSION(new java.sql.Date(new Date().getTime()));
                dgMomptMomglLxRawMaterial.setMOMLSABANDON("0");
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                //保存到原材料库存表中;
                StringBuilder saveRawMaterialSql = LayoutApproveSql.saveRawMaterialSql();
                int updateKcCount = JDBCUtils.update(conn, saveRawMaterialSql.toString(),
                        dgMomptMomglLxRawMaterial.getID(),
                        dgMomptMomglLxRawMaterial.getMOMCREATEEDIT_CREATEDBY(),
                        dgMomptMomglLxRawMaterial.getMOMCREATEEDIT_CREATEDON(),
                        dgMomptMomglLxRawMaterial.getMOMDATASTATE(),
                        dgMomptMomglLxRawMaterial.getMOMLENGTH(),
                        dgMomptMomglLxRawMaterial.getMOMMATERIAL(),
                        dgMomptMomglLxRawMaterial.getMOMNUMBER(),
                        dgMomptMomglLxRawMaterial.getMOMSPECIFICATION(),
                        dgMomptMomglLxRawMaterial.getVERSION(),
                        dgMomptMomglLxRawMaterial.getMOMISSURPLUS(),
                        dgMomptMomglLxRawMaterial.getMOMBY1(),
                        dgMomptMomglLxRawMaterial.getMOMLSABANDON(), dgMomptMomglLxRawMaterial.getMOMMETER());
                if (updateKcCount == 0) {
                    throwException("保存余料到原材料库存表中发生了SQL异常!!!", -1);
                }
            }
            //把切法保存到切法库中;
            StringBuilder saveDgQfbSql = LayoutApproveSql.saveDgQfbSql();
            dgMomptMomLljwlglpljgqfb.setID(UUID.randomUUID().toString());
            int updateQfCount = JDBCUtils.update(conn, saveDgQfbSql.toString(),
                    dgMomptMomLljwlglpljgqfb.getID(),
                    dgMomptMomLljwlglpljgqfb.getMOMCREATEEDIT_CREATEDBY(),
                    dgMomptMomLljwlglpljgqfb.getMOMCREATEEDIT_CREATEDON(),
                    dgMomptMomLljwlglpljgqfb.getMOMDATASTATE(),
                    dgMomptMomLljwlglpljgqfb.getMOMLENGTH(),
                    dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY(),
                    dgMomptMomLljwlglpljgqfb.getMOMNUMBER(),
                    dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION(),
                    dgMomptMomLljwlglpljgqfb.getMOMPLJLBID(),
                    dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS(),
                    dgMomptMomLljwlglpljgqfb.getVERSION(),
                    dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND(),
                    dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH(),
                    dgMomptMomLljwlglpljgqfb.getMOMAPPROVESTATUS());
            if (updateQfCount == 0) {
                throwException("保存切法时发生了SQL异常!!!", -1);
            }
            //查询库存信息;
            StringBuilder findKcSql = LayoutApproveSql.findKcSql();
            DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid);
            if (dgMomptMomglLxRawMaterial == null) {
                throwException("选中的原材料库存异常!!!", -1);
            }
            //扣减库存;
            dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() - Integer.parseInt(momnumber))));
            dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
            StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
            int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
            if (updateKcCount == 0) {
                throwException("更新库存时发生了SQL异常!!!", -1);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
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


    public AjaxResult findQfDetailData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = LayoutApproveSql.findQfDetailDataSql(dgMomptMomLljwlglpljgqfb);
            DgMomptMomLljwlglpljgqfb qfDetail = JDBCUtils.getInstance(conn, DgMomptMomLljwlglpljgqfb.class, sql.toString());
            conn.commit();
            return AjaxResult.success(qfDetail);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    /**
     * 切法保存；
     * 修改
     */
    public AjaxResult editQfCheckData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //判断该切法是否有余料;
            StringBuilder sql = LayoutApproveSql.saveKcYlSql(dgMomptMomLljwlglpljgqfb);
            List<DgMomptMomLljwlglpljgqfb> qfbList = JDBCUtils.getForList(conn, DgMomptMomLljwlglpljgqfb.class, sql.toString());
            //如果存在余料，判断该余料是否被占用;
            if (qfbList != null && qfbList.size() > 0) {
                System.out.println("余料存在，未被占用");
            } else {
                throwException("余料被拼法占用了", -1);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }


    }

    /**
     * 切法；
     * 修改保存
     */
    public AjaxResult editSaveQfData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；
            //切法ID
            String id = dgMomptMomLljwlglpljgqfb.getID();
            if (StringUtils.isEmpty(id)) {
                throwException("切法ID不能为空!", -1);
            }
            //原材料长度
            String momlength = dgMomptMomLljwlglpljgqfb.getMOMLENGTH();
            if (StringUtils.isEmpty(momlength)) {
                throwException("原材料长度不能为空!", -1);
            }
            //原材料下料数量
            String momnumber = dgMomptMomLljwlglpljgqfb.getMOMNUMBER();
            if (StringUtils.isEmpty(momnumber)) {
                throwException("原材料下料数量不能为空!", -1);
            }
            //切法段数
            String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
            if (StringUtils.isEmpty(mompipesection)) {
                throwException("切法段数不能为空!", -1);
            }
            //排料主表ID
            String mompljlbid = dgMomptMomLljwlglpljgqfb.getMOMPLJLBID();
            if (StringUtils.isEmpty(mompljlbid)) {
                throwException("排料主表ID不能为空!", -1);
            }
            //材质
            String mommaterialquality = dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY();
            if (StringUtils.isEmpty(mommaterialquality)) {
                throwException("原材料的材质不能为空!", -1);
            }
            //规格
            String momspecifications = dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS();
            if (StringUtils.isEmpty(momspecifications)) {
                throwException("原材料的规格不能为空!", -1);
            }
            //判断是否有余料;
            String momstockdemand = dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND();
            if (StringUtils.isEmpty(momstockdemand)) {
                throwException("余料状态不能为空!", -1);
            }
            //判断是否有库存ID;
            String kcid = dgMomptMomLljwlglpljgqfb.getKCID();
            if (StringUtils.isEmpty(kcid)) {
                throwException("库存ID不能为空!", -1);
            }
            if (momstockdemand.equals("1")) {
                //余料长度
                String momstocklength = dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH();
                if (StringUtils.isEmpty(momstocklength)) {
                    throwException("余料长度不能为空!", -1);
                }
            }
            ////////////////////////////////////////////////////////////////////////////////////////////////////////////
            //判断原切法是否有余料，如果有，判断是否被占用；
            StringBuilder sql = LayoutApproveSql.findQfDetailDataSql(dgMomptMomLljwlglpljgqfb);
            DgMomptMomLljwlglpljgqfb qfDetail = JDBCUtils.getInstance(conn, DgMomptMomLljwlglpljgqfb.class, sql.toString());
            if (qfDetail.getMOMSTOCKDEMAND().equals("1")) {
                //存在余料，判断是否被占用
                StringBuilder sqlQf = LayoutApproveSql.saveKcYlZySql(qfDetail);
                List<DgMomptMomglLxRawMaterial> kcbList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, sqlQf.toString());
                //如果存在余料，判断该余料是否被占用;
                if (kcbList != null && kcbList.size() > 0) {
                    System.out.println("余料存在，未被占用");
                } else {
                    throwException("余料被拼法占用了", -1);
                }
                //存在余料，但是余料没有被占用;
                //删除余料库存;
                StringBuilder delYlKc = LayoutApproveSql.delYlKcSql(kcbList.get(0));
                int update = JDBCUtils.update(conn, delYlKc.toString());
                if (update == 0) {
                    throwException("更新余料库存发生了异常!!!", -1);
                }
                //删除切法数据;
                StringBuilder delQfJlSql = LayoutApproveSql.delQfJlSql(dgMomptMomLljwlglpljgqfb);
                int updateQF = JDBCUtils.update(conn, delQfJlSql.toString());
                if (updateQF == 0) {
                    throwException("更新切法时发生了异常!!!", -1);
                }
                //恢复原有库存；
                String momnumber1 = qfDetail.getMOMNUMBER();
                //查询原来的原材料库存
                String kcid1 = dgMomptMomLljwlglpljgqfb.getKCID();
                //查询库存信息;
                StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid1);
                if (dgMomptMomglLxRawMaterial == null) {
                    throwException("选中的原材料库存异常!!!", -1);
                }
                //累加库存;
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(momnumber1))));
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                if (updateKcCount == 0) {
                    throwException("更新库存时发生了SQL异常!!!", -1);
                }
                //走新增的逻辑;
                addQf(dgMomptMomLljwlglpljgqfb, conn);
            } else {
                //不存在余料；
                //删除切法数据;
                StringBuilder delQfJlSql = LayoutApproveSql.delQfJlSql(dgMomptMomLljwlglpljgqfb);
                int updateQF = JDBCUtils.update(conn, delQfJlSql.toString());
                if (updateQF == 0) {
                    throwException("更新切法时发生了异常!!!", -1);
                }
                //恢复原有库存；
                String momnumber1 = qfDetail.getMOMNUMBER();
                //查询原来的原材料库存
                String kcid1 = dgMomptMomLljwlglpljgqfb.getKCID();
                //查询库存信息;
                StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid1);
                if (dgMomptMomglLxRawMaterial == null) {
                    throwException("选中的原材料库存异常!!!", -1);
                }
                //累加库存;
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(momnumber1))));
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                if (updateKcCount == 0) {
                    throwException("更新库存时发生了SQL异常!!!", -1);
                }
                //走新增的逻辑;
                addQf(dgMomptMomLljwlglpljgqfb, conn);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    private void addQf(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, Connection conn) throws BaseException {
        dgMomptMomLljwlglpljgqfb.setMOMDATASTATE("0");
        dgMomptMomLljwlglpljgqfb.setMOMCREATEEDIT_CREATEDBY("冯光明");
        dgMomptMomLljwlglpljgqfb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
        dgMomptMomLljwlglpljgqfb.setVERSION(new java.sql.Date(new Date().getTime()));
        dgMomptMomLljwlglpljgqfb.setMOMAPPROVESTATUS("0");
        //原材料长度
        String momlength = dgMomptMomLljwlglpljgqfb.getMOMLENGTH();
        if (StringUtils.isEmpty(momlength)) {
            throwException("原材料长度不能为空!", -1);
        }
        //原材料下料数量
        String momnumber = dgMomptMomLljwlglpljgqfb.getMOMNUMBER();
        if (StringUtils.isEmpty(momnumber)) {
            throwException("原材料下料数量不能为空!", -1);
        }
        //切法段数
        String mompipesection = dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION();
        if (StringUtils.isEmpty(mompipesection)) {
            throwException("切法段数不能为空!", -1);
        }
        //排料主表ID
        String mompljlbid = dgMomptMomLljwlglpljgqfb.getMOMPLJLBID();
        if (StringUtils.isEmpty(mompljlbid)) {
            throwException("排料主表ID不能为空!", -1);
        }
        //材质
        String mommaterialquality = dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY();
        if (StringUtils.isEmpty(mommaterialquality)) {
            throwException("原材料的材质不能为空!", -1);
        }
        //规格
        String momspecifications = dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS();
        if (StringUtils.isEmpty(momspecifications)) {
            throwException("原材料的规格不能为空!", -1);
        }
        //判断是否有余料;
        String momstockdemand = dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND();
        if (StringUtils.isEmpty(momstockdemand)) {
            throwException("余料状态不能为空!", -1);
        }
        //判断是否有库存ID;
        String kcid = dgMomptMomLljwlglpljgqfb.getKCID();
        if (StringUtils.isEmpty(kcid)) {
            throwException("库存ID不能为空!", -1);
        }

        if (momstockdemand.equals("1")) {
            //余料长度
            String momstocklength = dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH();
            if (StringUtils.isEmpty(momstocklength)) {
                throwException("余料长度不能为空!", -1);
            }
            //存在余料,余料入库;
            DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = new DgMomptMomglLxRawMaterial();
            dgMomptMomglLxRawMaterial.setID(UUID.randomUUID().toString());
            dgMomptMomglLxRawMaterial.setMOMBY1(mompljlbid);
            dgMomptMomglLxRawMaterial.setMOMMATERIAL(dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY());
            dgMomptMomglLxRawMaterial.setMOMSPECIFICATION(dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS().replace("φ", "").replace("×", "*"));
            dgMomptMomglLxRawMaterial.setMOMLENGTH(new BigDecimal(MathUtil.divide(momstocklength, 1000, 3)));
            dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal(momnumber));
            dgMomptMomglLxRawMaterial.setMOMISSURPLUS("1");
            dgMomptMomglLxRawMaterial.setMOMDATASTATE("0");
            dgMomptMomglLxRawMaterial.setMOMCREATEEDIT_CREATEDBY("冯光明");
            dgMomptMomglLxRawMaterial.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomptMomglLxRawMaterial.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomptMomglLxRawMaterial.setMOMLSABANDON("0");
            dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
            //保存到原材料库存表中;
            StringBuilder saveRawMaterialSql = LayoutApproveSql.saveRawMaterialSql();
            int updateKcCount = JDBCUtils.update(conn, saveRawMaterialSql.toString(),
                    dgMomptMomglLxRawMaterial.getID(),
                    dgMomptMomglLxRawMaterial.getMOMCREATEEDIT_CREATEDBY(),
                    dgMomptMomglLxRawMaterial.getMOMCREATEEDIT_CREATEDON(),
                    dgMomptMomglLxRawMaterial.getMOMDATASTATE(),
                    dgMomptMomglLxRawMaterial.getMOMLENGTH(),
                    dgMomptMomglLxRawMaterial.getMOMMATERIAL(),
                    dgMomptMomglLxRawMaterial.getMOMNUMBER(),
                    dgMomptMomglLxRawMaterial.getMOMSPECIFICATION(),
                    dgMomptMomglLxRawMaterial.getVERSION(),
                    dgMomptMomglLxRawMaterial.getMOMISSURPLUS(),
                    dgMomptMomglLxRawMaterial.getMOMBY1(),
                    dgMomptMomglLxRawMaterial.getMOMLSABANDON(), dgMomptMomglLxRawMaterial.getMOMMETER());
            if (updateKcCount == 0) {
                throwException("保存余料到原材料库存表中发生了SQL异常!!!", -1);
            }
        }
        //把切法保存到切法库中;
        StringBuilder saveDgQfbSql = LayoutApproveSql.saveDgQfbSql();
        dgMomptMomLljwlglpljgqfb.setID(UUID.randomUUID().toString());
        int updateQfCount = JDBCUtils.update(conn, saveDgQfbSql.toString(),
                dgMomptMomLljwlglpljgqfb.getID(),
                dgMomptMomLljwlglpljgqfb.getMOMCREATEEDIT_CREATEDBY(),
                dgMomptMomLljwlglpljgqfb.getMOMCREATEEDIT_CREATEDON(),
                dgMomptMomLljwlglpljgqfb.getMOMDATASTATE(),
                dgMomptMomLljwlglpljgqfb.getMOMLENGTH(),
                dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY(),
                dgMomptMomLljwlglpljgqfb.getMOMNUMBER(),
                dgMomptMomLljwlglpljgqfb.getMOMPIPESECTION(),
                dgMomptMomLljwlglpljgqfb.getMOMPLJLBID(),
                dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS(),
                dgMomptMomLljwlglpljgqfb.getVERSION(),
                dgMomptMomLljwlglpljgqfb.getMOMSTOCKDEMAND(),
                dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH(),
                dgMomptMomLljwlglpljgqfb.getMOMAPPROVESTATUS());
        if (updateQfCount == 0) {
            throwException("保存切法时发生了SQL异常!!!", -1);
        }
        //查询库存信息;
        StringBuilder findKcSql = LayoutApproveSql.findKcSql();
        DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid);
        if (dgMomptMomglLxRawMaterial == null) {
            throwException("选中的原材料库存异常!!!", -1);
        }
        //扣减库存;
        dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() - Integer.parseInt(momnumber))));
        dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
        StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
        int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
        if (updateKcCount == 0) {
            throwException("更新库存时发生了SQL异常!!!", -1);
        }

    }


    /**
     * 切法；
     * 删除
     */
    public AjaxResult deleteQfData(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb111, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验
            String ids = dgMomptMomLljwlglpljgqfb111.getID();
            if (StringUtils.isEmpty(ids)) {
                throwException("要删除的切法ID不能为空!", -1);
            }
            //考虑批量删除问题；
            String[] split = ids.split(",");
            for (String id : split) {
                ////////////////////////////////////////////////////////////////////////////////////////////////////////////
                //判断原切法是否有余料，如果有，判断是否被占用；
                DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb = new DgMomptMomLljwlglpljgqfb();
                dgMomptMomLljwlglpljgqfb.setID(id);
                StringBuilder sql = LayoutApproveSql.findQfDetailDataSql(dgMomptMomLljwlglpljgqfb);
                DgMomptMomLljwlglpljgqfb qfDetail = JDBCUtils.getInstance(conn, DgMomptMomLljwlglpljgqfb.class, sql.toString());


                //查询原料库存;
                StringBuilder sqlyclkc = LayoutApproveSql.findYclKcSql(qfDetail);
                List<DgMomptMomglLxRawMaterial> yclkcList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, sqlyclkc.toString());
                if (yclkcList != null && yclkcList.size() == 1) {
                    dgMomptMomLljwlglpljgqfb.setKCID(yclkcList.get(0).getID());
                } else {
                    throwException("原材料长度为：【" + qfDetail.getMOMLENGTH() + "mm】库存信息查不到！", -1);
                }
                if (qfDetail.getMOMSTOCKDEMAND().equals("1")) {
                    //存在余料，判断是否被占用
                    StringBuilder sqlQf = LayoutApproveSql.saveKcYlZySql(qfDetail);
                    List<DgMomptMomglLxRawMaterial> kcbList = JDBCUtils.getForList(conn, DgMomptMomglLxRawMaterial.class, sqlQf.toString());
                    //如果存在余料，判断该余料是否被占用;
                    if (kcbList != null && kcbList.size() > 0) {
                        System.out.println("余料存在，未被占用");
                    } else {
                        throwException("余料长度为：【" + qfDetail.getMOMSTOCKLENGTH() + "mm】占用了", -1);
                    }
                    //存在余料，但是余料没有被占用;
                    //删除余料库存;
                    StringBuilder delYlKc = LayoutApproveSql.delYlKcSql(kcbList.get(0));
                    int update = JDBCUtils.update(conn, delYlKc.toString());
                    if (update == 0) {
                        throwException("更新余料库存发生了异常!!!", -1);
                    }
                    //删除切法数据;
                    StringBuilder delQfJlSql = LayoutApproveSql.delQfJlSql(dgMomptMomLljwlglpljgqfb);
                    int updateQF = JDBCUtils.update(conn, delQfJlSql.toString());
                    if (updateQF == 0) {
                        throwException("更新切法时发生了异常!!!", -1);
                    }
                    //恢复原有库存；
                    String momnumber1 = qfDetail.getMOMNUMBER();
                    //查询原来的原材料库存
                    String kcid1 = dgMomptMomLljwlglpljgqfb.getKCID();
                    //查询库存信息;
                    StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                    DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid1);
                    if (dgMomptMomglLxRawMaterial == null) {
                        throwException("选中的原材料库存异常!!!", -1);
                    }
                    //累加库存;
                    dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(momnumber1))));
                    dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                    StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                    int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                    if (updateKcCount == 0) {
                        throwException("更新库存时发生了SQL异常!!!", -1);
                    }
                } else {
                    //不存在余料；
                    //删除切法数据;
                    StringBuilder delQfJlSql = LayoutApproveSql.delQfJlSql(dgMomptMomLljwlglpljgqfb);
                    int updateQF = JDBCUtils.update(conn, delQfJlSql.toString());
                    if (updateQF == 0) {
                        throwException("更新切法时发生了异常!!!", -1);
                    }
                    //恢复原有库存；
                    String momnumber1 = qfDetail.getMOMNUMBER();
                    //查询原来的原材料库存
                    String kcid1 = dgMomptMomLljwlglpljgqfb.getKCID();
                    //查询库存信息;
                    StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                    DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid1);
                    if (dgMomptMomglLxRawMaterial == null) {
                        throwException("选中的原材料库存异常!!!", -1);
                    }
                    //累加库存;
                    dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() + Integer.parseInt(momnumber1))));
                    dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                    StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                    int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                    if (updateKcCount == 0) {
                        throwException("更新库存时发生了SQL异常!!!", -1);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }


    }


    /**
     * 查询工号;
     * @param layoutApprove
     * @param request
     * @return
     */
    public AjaxResult queryJobNumber(LayoutApprove layoutApprove, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据排料主表，查询工号；
            StringBuilder findPartPlanSql = LayoutApproveSql.findPardPlanSql(layoutApprove.getMOMPRODUCTIONORDERID());
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    public AjaxResult queryPartNumber(LayoutApprove layoutApprove, HttpServletRequest request) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据排料主表，查询工号；
            StringBuilder findPartPlanSql = LayoutApproveSql.findPardPlanInfoSql(layoutApprove.getMOMPRODUCTIONORDERID(), layoutApprove.getMOMJOBNUMBER());
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    public AjaxResult queryComponentNumber(LayoutApprove layoutApprove, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据排料主表，查询零件号；
            StringBuilder findPartPlanSql = LayoutApproveSql.findComponentInfoSql(layoutApprove.getMOMPRODUCTIONORDERID(), layoutApprove.getID());
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 查询下料长度;
     * @param layoutApprove
     * @param request
     * @return
     */
    public AjaxResult queryComponentXlLength(LayoutApprove layoutApprove, HttpServletRequest request) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据零件的下料长度
            StringBuilder findPartPlanSql = LayoutApproveSql.findComponentXlInfoSql(layoutApprove.getMOMPRODUCTIONORDERID(), layoutApprove.getID(), layoutApprove.getMOMCOMPONENTDRAWINGNO());
            List<DgMomPtdgLxLLdbl> partPlanList = JDBCUtils.getForList(conn, DgMomPtdgLxLLdbl.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 拼法
     * 新增
     */
    public AjaxResult insertSavePfData(DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；
            if (dgMomPtLxwlglljpfb == null) {
                throwException("切法参数不能为空!!!", -1);
            }
            //排料主表ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getPLJLBID())) {
                throwException("排料主表ID不能为空!!!", -1);
            }
            //部件计划ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPRODUCTIONORDERID())) {
                throwException("部件计划ID不能为空!!!", -1);
            }
            //工号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMJOBNUMBER())) {
                throwException("工号不能为空!!!", -1);
            }
            //部件图号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNO())) {
                throwException("部件图号不能为空!!!", -1);
            }
            //部件名称
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNAME())) {
                throwException("部件名称不能为空!!!", -1);
            }
            //零件图号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMCOMPONENTDRAWINGNO())) {
                throwException("零件图号不能为空!!!", -1);
            }
            //材质
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMMATERIAL())) {
                throwException("材质不能为空!!!", -1);
            }
            //规格
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMSPECIFICATION())) {
                throwException("规格不能为空!!!", -1);
            }
            //零件图号
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMCOMPONENTDRAWINGNO())) {
                throwException("零件图号不能为空!!!", -1);
            }
            //本次下料数
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMROOTNUMBER())) {
                throwException("本次下料数不能为空!!!", -1);
            }
            //下料长度
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMBLANKINGLENGTH())) {
                throwException("下料长度不能为空!!!", -1);
            }
            //零件ID
            if (StringUtils.isNull(dgMomPtLxwlglljpfb.getMOMCOMPONENTID())) {
                throwException("零件ID不能为空!!!", -1);
            }

            //管段集合
            if (dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList() == null || dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList().size() == 0) {
                throwException("管段集合不能为空!!!", -1);
            }
            String zb_id = UUID.randomUUID().toString();
            //完善参数;
            dgMomPtLxwlglljpfb.setID(zb_id);
            dgMomPtLxwlglljpfb.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomPtLxwlglljpfb.setMOMCREATEEDIT_CREATEDBY("冯光明");
            dgMomPtLxwlglljpfb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomPtLxwlglljpfb.setMOMDATASTATE("0");
            //保存主表;
            StringBuilder sql = LayoutApproveSql.insertSaveQfZbSql();
            int update = JDBCUtils.update(conn, sql.toString(),
                    dgMomPtLxwlglljpfb.getID(),
                    dgMomPtLxwlglljpfb.getMOMCREATEEDIT_CREATEDBY(),
                    dgMomPtLxwlglljpfb.getMOMCREATEEDIT_CREATEDON(),
                    dgMomPtLxwlglljpfb.getMOMDATASTATE(),
                    dgMomPtLxwlglljpfb.getVERSION(),
                    dgMomPtLxwlglljpfb.getMOMCOMPONENTDRAWINGNO(),
                    dgMomPtLxwlglljpfb.getMOMJOBNUMBER(),
                    dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNAME(),
                    dgMomPtLxwlglljpfb.getMOMPARTDRAWINGNO(),
                    dgMomPtLxwlglljpfb.getMOMPRODUCTIONORDERID(),
                    dgMomPtLxwlglljpfb.getMOMROOTNUMBER(),
                    dgMomPtLxwlglljpfb.getMOMMATERIAL(),
                    dgMomPtLxwlglljpfb.getMOMSPECIFICATION(),
                    dgMomPtLxwlglljpfb.getPLJLBID(),
                    dgMomPtLxwlglljpfb.getMOMBLANKINGLENGTH());
            if (update == 0) {
                throwException("保存排料主表SQL异常!!!", -1);
            }
            //更新落料零件的已下发数量;
            String momcomponentid = dgMomPtLxwlglljpfb.getMOMCOMPONENTID();
            StringBuilder lldSql = LayoutApproveSql.findLldSql(momcomponentid);
            DgMomPtdgLxLLdbl lld = JDBCUtils.getInstance(conn, DgMomPtdgLxLLdbl.class, lldSql.toString());
            lld.setMOMLAYOUTEDNUMBER(new BigDecimal((lld.getMOMLAYOUTEDNUMBER().intValue() + Integer.parseInt(dgMomPtLxwlglljpfb.getMOMROOTNUMBER() + ""))));
            StringBuilder lldUpdateSql = LayoutApproveSql.updateLldSql();
            int update1 = JDBCUtils.update(conn, lldUpdateSql.toString(), lld.getMOMLAYOUTEDNUMBER(), lld.getID());
            if (update1 == 0) {
                throwException("更新落料单SQL异常!!!", -1);
            }
            //校验管段集合参数；
            List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = dgMomPtLxwlglljpfb.getDgMomPtLxwlglljpfbmxList();
            int i = 1;
            for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                dgMomPtLxwlglljpfbmx.setPARENTID(zb_id);
                dgMomPtLxwlglljpfbmx.setID(UUID.randomUUID().toString());
                dgMomPtLxwlglljpfbmx.setMOMCREATEEDIT_CREATEDBY("冯光明");
                dgMomPtLxwlglljpfbmx.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomPtLxwlglljpfbmx.setMOMDATASTATE("0");
                //余料状态
                String momissurplus = dgMomPtLxwlglljpfbmx.getMOMISSURPLUS();
                if (StringUtils.isNull(momissurplus)) {
                    throwException("余料状态不能为空!!!", -1);
                }
                //顺序号
                String momserialnumber = dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER();
                if (StringUtils.isNull(momserialnumber)) {
                    throwException("本次下料数不能为空!!!", -1);
                }
                //材质
                String mommaterial = dgMomPtLxwlglljpfbmx.getMOMMATERIAL();
                if (StringUtils.isNull(mommaterial)) {
                    throwException("材质不能为空!!!", -1);
                }
                //规格
                String momspecification = dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION();
                if (StringUtils.isNull(momspecification)) {
                    throwException("规格不能为空!!!", -1);
                }
                //长度
                BigDecimal momlength = dgMomPtLxwlglljpfbmx.getMOMLENGTH();
                if (StringUtils.isNull(momlength)) {
                    throwException("长度不能为空!!!", -1);
                }
                //管子原材料ID
                String kcid = dgMomPtLxwlglljpfbmx.getKCID();
                if (StringUtils.isNull(kcid)) {
                    throwException("管子材料ID不能为空!!!", -1);
                }

                //查询库存信息;
                StringBuilder findKcSql = LayoutApproveSql.findKcSql();
                DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial = JDBCUtils.getInstance(conn, DgMomptMomglLxRawMaterial.class, findKcSql.toString(), kcid);
                if (dgMomptMomglLxRawMaterial == null) {
                    throwException("选中的原材料库存异常!!!", -1);
                }
                //扣减库存;
                dgMomptMomglLxRawMaterial.setMOMNUMBER(new BigDecimal((dgMomptMomglLxRawMaterial.getMOMNUMBER().intValue() - Integer.parseInt(dgMomPtLxwlglljpfb.getMOMROOTNUMBER().intValue() + ""))));
                dgMomptMomglLxRawMaterial.setMOMMETER(new BigDecimal(MathUtil.multiply(dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getMOMLENGTH()).toString()));
                StringBuilder updateKcSql = LayoutApproveSql.updateKcSql();
                int updateKcCount = JDBCUtils.update(conn, updateKcSql.toString(), dgMomptMomglLxRawMaterial.getMOMMETER(), dgMomptMomglLxRawMaterial.getMOMNUMBER(), dgMomptMomglLxRawMaterial.getID());
                if (updateKcCount == 0) {
                    throwException("更新库存时发生了SQL异常!!!", -1);
                }
                if (i == 1) {
                    //第一段方向
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (StringUtils.isNull(momorientation)) {
                        throwException("第一段方向不能为空!!!", -1);
                    }
                } else if (i == dgMomPtLxwlglljpfbmxList.size()) {
                    //最后一段方向
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (StringUtils.isNull(momorientation)) {
                        throwException("最后一段方向不能为空!!!", -1);
                    }
                } else {
                    String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                    if (!StringUtils.isNull(momorientation)) {
                        throwException("中间管段方向要设置成空的!!!", -1);
                    }
                }
                i++;
                //保存切法明细数据;
                StringBuilder sqlmx = LayoutApproveSql.insertSaveQfMxbSql();
                int updateMx = JDBCUtils.update(conn, sqlmx.toString(),
                        dgMomPtLxwlglljpfbmx.getID(),
                        dgMomPtLxwlglljpfbmx.getMOMCREATEEDIT_CREATEDBY(),
                        dgMomPtLxwlglljpfbmx.getMOMCREATEEDIT_CREATEDON(),
                        dgMomPtLxwlglljpfbmx.getMOMDATASTATE(),
                        dgMomPtLxwlglljpfbmx.getMOMMATERIAL(),
                        dgMomPtLxwlglljpfbmx.getMOMORIENTATION(),
                        dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER(),
                        dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION(),
                        dgMomPtLxwlglljpfbmx.getPARENTID(),
                        dgMomPtLxwlglljpfbmx.getMOMISSURPLUS(),
                        dgMomPtLxwlglljpfbmx.getMOMLENGTH());
                if (updateMx == 0) {
                    throwException("保存排料拼法明细表SQL异常!!!", -1);
                }
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult test(DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //=======================================
            //业务代码块
            int update = JDBCUtils.update(conn, "");
            if (update == 0) {
                throwException("SQL异常!!!", -1);
            }

            //=======================================
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    /*
     * 下发生产订单
     */
    public AjaxResult generateProductionOrder(LayoutApprove layoutApprove, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<Map<String,String>> mapList = new ArrayList<>();
            //查询下发的排料信息
            String id = layoutApprove.getID();
            if(StringUtils.isNull(id)){
                throwException("请选择排料记录进行计划下发!!!", -1);
            }
            StringBuilder sql = LayoutApproveSql.findPlZB();
            String[] split = id.split(",");
            for (String s : split) {
                List<DgMomPtLxwlglljpfb> dgMomPtLxwlglljpfbList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfb.class, sql.toString(), s);
                if(dgMomPtLxwlglljpfbList != null && dgMomPtLxwlglljpfbList.size() > 0){
                    for (DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb : dgMomPtLxwlglljpfbList) {
                        Map<String,String> pfMap = new HashMap<>();
                        pfMap.put("mompartid",dgMomPtLxwlglljpfb.getMOMPARTORDERPLANID());
                        pfMap.put("momcomponentid",dgMomPtLxwlglljpfb.getMOMCOMPONENTID());
                        pfMap.put("momcomponentdrawingno",dgMomPtLxwlglljpfb.getMOMCOMPONENTDRAWINGNO());
                        pfMap.put("momlength",dgMomPtLxwlglljpfb.getMOMBLANKINGLENGTH().toString());
                        pfMap.put("momxlnumber",dgMomPtLxwlglljpfb.getMOMROOTNUMBER().toString());
                        pfMap.put("mompfid",dgMomPtLxwlglljpfb.getID());
                        //查询拼法形式
                        StringBuilder pfmxSql = LayoutApproveSql.findPlPfmx();
                        List<DgMomPtLxwlglljpfbmx> dgMomPtLxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfmxSql.toString(), dgMomPtLxwlglljpfb.getID());
                        if(dgMomPtLxwlglljpfbmxList == null || dgMomPtLxwlglljpfbmxList.size() ==0){
                            throwException("查询拼法明细SQL异常!!!", -1);
                        }
                        StringBuilder mompfstyle = new StringBuilder("");
                        for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : dgMomPtLxwlglljpfbmxList) {
                            BigDecimal momlength = dgMomPtLxwlglljpfbmx.getMOMLENGTH();
                            String mommaterial = dgMomPtLxwlglljpfbmx.getMOMMATERIAL();
                            String momspecification = dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION();
                            String momorientation = dgMomPtLxwlglljpfbmx.getMOMORIENTATION();
                            mompfstyle.append(momlength.toString()+",");
                            mompfstyle.append(mommaterial+",");
                            mompfstyle.append(momspecification+",");
                            mompfstyle.append(momorientation+",");
                            mompfstyle.append("|");
                        }
                        pfMap.put("mompfstyle",mompfstyle.toString());
                        mapList.add(pfMap);
                    }
                }else{
                    throwException("查询拼法主表SQL异常!!!", -1);
                }
            }
            System.out.println("=========最终的参数========"+JSONUtils.listToJson(mapList));
            //==========================================================================================================






            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }
}