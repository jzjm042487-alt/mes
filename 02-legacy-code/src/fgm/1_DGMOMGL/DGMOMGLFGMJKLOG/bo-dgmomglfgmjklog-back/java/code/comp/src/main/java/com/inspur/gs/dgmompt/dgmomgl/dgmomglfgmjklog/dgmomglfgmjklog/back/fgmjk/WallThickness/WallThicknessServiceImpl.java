package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WallThickness;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.DgMomZzmKc;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class WallThicknessServiceImpl implements WallThicknessService{



    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    SimpleDateFormat sdf_ymd = new SimpleDateFormat("yyyy-MM-dd");



    /**
     * 查询车间
     */
    public AjaxResult queryCj(CjInfo cjinfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryCjSql = WallThicknessSql.findCjInfo();
            List<CjInfo> forList = JDBCUtils.getForList(conn, CjInfo.class, queryCjSql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult queryPartType(PartTypeInfo parttypeinfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryPartTypeSql = WallThicknessSql.queryqueryPartTypeSql();
            List<PartTypeInfo> forList = JDBCUtils.getForList(conn, PartTypeInfo.class, queryPartTypeSql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult queryStandardProcess(StandardProcessInfo standardprocessinfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryStandardProcessSql = WallThicknessSql.queryStandardProcessSql();
            List<StandardProcessInfo> forList = JDBCUtils.getForList(conn, StandardProcessInfo.class, queryStandardProcessSql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult queryMommaterial(MaterialInfo materialinfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryMaterialinfoSql = WallThicknessSql.queryMaterialinfoSql();
            List<MaterialInfo> forList = JDBCUtils.getForList(conn, MaterialInfo.class, queryMaterialinfoSql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 新增保存
     * @param dgmomfgmwallthickness
     * @return
     */
    public AjaxResult insertSaveWallThickness(DgMomFgmWallthickness dgmomfgmwallthickness) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验;
            checkWallThickness(dgmomfgmwallthickness);
            //保存前校验；
            StringBuilder sql = WallThicknessSql.checkWallThickness(dgmomfgmwallthickness);
            //抽检类型，车间，部件类型，在制品形式不能重复；
            DgMomFgmWallthickness instance = JDBCUtils.getInstance(conn, DgMomFgmWallthickness.class, sql.toString());
            if(instance != null && instance.getID() != null){
                throwException("车间,部件类型,抽检类型,在制品形式4个条件不能重复!!!", -1);
            }
            //===========数据封装===========
            //主表
            dgmomfgmwallthickness.setID(UUID.randomUUID().toString());
            //操作人
            dgmomfgmwallthickness.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            //操作时间
            dgmomfgmwallthickness.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgmomfgmwallthickness.setMOMDATASTATE("0");
            StringBuilder insertWallthickness = WallThicknessSql.insertWallthickness();
            int update = JDBCUtils.update(conn, insertWallthickness.toString(),
                    dgmomfgmwallthickness.getID(),dgmomfgmwallthickness.getMOMJCLE(),dgmomfgmwallthickness.getMOMBJLXID(),
                    dgmomfgmwallthickness.getMOMZZPXS(),dgmomfgmwallthickness.getMOMGXXXID(),dgmomfgmwallthickness.getMOMCJID(),
                    dgmomfgmwallthickness.getMOMCREATEEDIT_CREATEDBY(),dgmomfgmwallthickness.getMOMCREATEEDIT_CREATEDON(),
                    dgmomfgmwallthickness.getMOMDATASTATE(),null,null,dgmomfgmwallthickness.getMRBL());
            if(update == 0){
                throwException("壁厚检测配置主表数据保存失败!!!", -1);
            }
            //明细表；
            List<DgMomFgmWallthicknessMx> dgMomWallthicknessMxList = dgmomfgmwallthickness.getDgMomWallthicknessMxList();
            for (DgMomFgmWallthicknessMx dgMomFgmWallthicknessMx : dgMomWallthicknessMxList) {
                dgMomFgmWallthicknessMx.setID(UUID.randomUUID().toString());
                dgMomFgmWallthicknessMx.setPARENTID(dgmomfgmwallthickness.getID());
                //操作人
                dgMomFgmWallthicknessMx.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                //操作时间
                dgMomFgmWallthicknessMx.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomFgmWallthicknessMx.setMOMDATASTATE("0");
                StringBuilder insertWallthicknessMx = WallThicknessSql.insertWallthicknessMx();
                int update111 = JDBCUtils.update(conn, insertWallthicknessMx.toString(),
                        dgMomFgmWallthicknessMx.getID(),dgMomFgmWallthicknessMx.getMOMMOMMATERIAL(),dgMomFgmWallthicknessMx.getMOMWJ(),
                        dgMomFgmWallthicknessMx.getMOMBH(),dgMomFgmWallthicknessMx.getMOMGG(),dgMomFgmWallthicknessMx.getMOMCJBL(),
                        dgMomFgmWallthicknessMx.getMOMCJGS(),dgMomFgmWallthicknessMx.getPARENTID(),
                        dgMomFgmWallthicknessMx.getMOMCREATEEDIT_CREATEDBY(),dgMomFgmWallthicknessMx.getMOMCREATEEDIT_CREATEDON(),
                        dgMomFgmWallthicknessMx.getMOMDATASTATE(),
                        dgMomFgmWallthicknessMx.getJCSX(),dgMomFgmWallthicknessMx.getJCXX(),dgMomFgmWallthicknessMx.getBCZ(),
                        dgMomFgmWallthicknessMx.getMOMJOBNUMBER(),dgMomFgmWallthicknessMx.getMOMPARTSDRAWINGNUMBER());
                if(update111 == 0){
                    throwException("壁厚检测配置明细数据保存失败!!!", -1);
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private void checkWallThickness(DgMomFgmWallthickness dgmomfgmwallthickness) throws BaseException {
        if(dgmomfgmwallthickness==null){
            throwException("壁厚检测主数据为空!!!", -1);
        }
        if(dgmomfgmwallthickness.getDgMomWallthicknessMxList() == null || dgmomfgmwallthickness.getDgMomWallthicknessMxList().size() == 0){
            throwException("壁厚检测明细数据为空!!!", -1);
        }
        if(StringUtils.isEmpty(dgmomfgmwallthickness.getMOMJCLE())){
            throwException("检测类型为空!!!", -1);
        }
        if(StringUtils.isEmpty(dgmomfgmwallthickness.getMOMCJID())){
            throwException("车间ID为空!!!", -1);
        }
        if(StringUtils.isEmpty(dgmomfgmwallthickness.getMOMBJLXID())){
            throwException("部件类别为空!!!", -1);
        }
        if(StringUtils.isEmpty(dgmomfgmwallthickness.getMOMZZPXS())){
            throwException("在制品形式为空!!!", -1);
        }
        if(StringUtils.isEmpty(dgmomfgmwallthickness.getMOMGXXXID())){
            throwException("工序信息为空!!!", -1);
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
     * 壁厚检测配置
     * 数据查询(主数据)
     */

    public AjaxResult findWallThicknessDataList(DgMomFgmWallthickness dgmomfgmwallthickness,Integer limitlength,Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = WallThicknessSql.findWallThicknessDataList(dgmomfgmwallthickness);
            List<DgMomFgmWallthickness> forList = JDBCUtils.getForList(conn, DgMomFgmWallthickness.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if(forList!=null && forList.size()>0){
                List<DgMomFgmWallthickness> forList1 = JDBCUtils.getForList(conn, DgMomFgmWallthickness.class,sql.toString());
                totality = forList1.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功！",forList,totality);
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

    public AjaxResult findWallThicknessMxDataList(DgMomFgmWallthickness dgmomfgmwallthickness) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = WallThicknessSql.findWallThicknessMxDataList(dgmomfgmwallthickness);
            List<DgMomFgmWallthicknessMx> forList = JDBCUtils.getForList(conn, DgMomFgmWallthicknessMx.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 壁厚检测配置
     * 编辑保存
     */
    public AjaxResult updateSaveWallThickness(DgMomFgmWallthickness dgmomfgmwallthickness) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验;
            checkWallThickness(dgmomfgmwallthickness);
            //判断是新增还是编辑；
            if(StringUtils.isEmpty(dgmomfgmwallthickness.getID())){
                throwException("编辑保存时,壁厚检测配置主表ID不能为空!!!", -1);
            }
            //删除主表；
            StringBuilder deleteZBSql = WallThicknessSql.deleteZBSql(dgmomfgmwallthickness.getID());
            int update1 = JDBCUtils.update(conn, deleteZBSql.toString());
            if(update1 == 0){
                throwException("壁厚检测配置主表数据更新失败!!!", -1);
            }
            //删除明细表;
            StringBuilder deleteMXSql = WallThicknessSql.deleteMXSql(dgmomfgmwallthickness.getID());
            int update2 = JDBCUtils.update(conn, deleteMXSql.toString());
            if(update2 == 0){
                throwException("壁厚检测配置明细数据更新失败!!!", -1);
            }

            //保存前校验；
            StringBuilder sql = WallThicknessSql.checkWallThickness(dgmomfgmwallthickness);
            //抽检类型，车间，部件类型，在制品形式不能重复；
            DgMomFgmWallthickness instance = JDBCUtils.getInstance(conn, DgMomFgmWallthickness.class, sql.toString());
            if(instance != null && instance.getID() != null){
                throwException("车间,部件类型,抽检类型,在制品形式4个条件不能重复!!!", -1);
            }
            //===========数据封装===========
            //主表
            dgmomfgmwallthickness.setID(UUID.randomUUID().toString());
            //操作人
            dgmomfgmwallthickness.setMOMCREATEEDIT_LASTCHANGEDBY(LoginPersonInfo.getLoginPersonInfo());
            //操作时间
            dgmomfgmwallthickness.setMOMCREATEEDIT_LASTCHANGEDON(new java.sql.Date(new Date().getTime()));

            //操作人
            dgmomfgmwallthickness.setMOMCREATEEDIT_CREATEDBY(dgmomfgmwallthickness.getMOMCREATEEDITCREATEDBY());
            //操作时间
            dgmomfgmwallthickness.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(sdf.parse(dgmomfgmwallthickness.getMOMCREATEEDITCREATEDON()).getTime()));


            dgmomfgmwallthickness.setMOMDATASTATE("0");
            StringBuilder insertWallthickness = WallThicknessSql.insertWallthickness();
            int update = JDBCUtils.update(conn, insertWallthickness.toString(),
                    dgmomfgmwallthickness.getID(),dgmomfgmwallthickness.getMOMJCLE(),dgmomfgmwallthickness.getMOMBJLXID(),
                    dgmomfgmwallthickness.getMOMZZPXS(),dgmomfgmwallthickness.getMOMGXXXID(),dgmomfgmwallthickness.getMOMCJID(),
                    dgmomfgmwallthickness.getMOMCREATEEDIT_CREATEDBY(),dgmomfgmwallthickness.getMOMCREATEEDIT_CREATEDON(),
                    dgmomfgmwallthickness.getMOMDATASTATE(),
                    dgmomfgmwallthickness.getMOMCREATEEDIT_LASTCHANGEDBY(),dgmomfgmwallthickness.getMOMCREATEEDIT_LASTCHANGEDON(),dgmomfgmwallthickness.getMRBL());
            if(update == 0){
                throwException("壁厚检测配置主表数据保存失败!!!", -1);
            }
            //明细表；
            List<DgMomFgmWallthicknessMx> dgMomWallthicknessMxList = dgmomfgmwallthickness.getDgMomWallthicknessMxList();
            for (DgMomFgmWallthicknessMx dgMomFgmWallthicknessMx : dgMomWallthicknessMxList) {
                dgMomFgmWallthicknessMx.setID(UUID.randomUUID().toString());
                dgMomFgmWallthicknessMx.setPARENTID(dgmomfgmwallthickness.getID());
                //操作人
                dgMomFgmWallthicknessMx.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                //操作时间
                dgMomFgmWallthicknessMx.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomFgmWallthicknessMx.setMOMDATASTATE("0");
                StringBuilder insertWallthicknessMx = WallThicknessSql.insertWallthicknessMx();
                int update111 = JDBCUtils.update(conn, insertWallthicknessMx.toString(),
                        dgMomFgmWallthicknessMx.getID(),dgMomFgmWallthicknessMx.getMOMMOMMATERIAL(),dgMomFgmWallthicknessMx.getMOMWJ(),
                        dgMomFgmWallthicknessMx.getMOMBH(),dgMomFgmWallthicknessMx.getMOMGG(),dgMomFgmWallthicknessMx.getMOMCJBL(),
                        dgMomFgmWallthicknessMx.getMOMCJGS(),dgMomFgmWallthicknessMx.getPARENTID(),
                        dgMomFgmWallthicknessMx.getMOMCREATEEDIT_CREATEDBY(),dgMomFgmWallthicknessMx.getMOMCREATEEDIT_CREATEDON(),
                        dgMomFgmWallthicknessMx.getMOMDATASTATE(),
                        dgMomFgmWallthicknessMx.getJCSX(),dgMomFgmWallthicknessMx.getJCXX(),dgMomFgmWallthicknessMx.getBCZ(),
                        dgMomFgmWallthicknessMx.getMOMJOBNUMBER(),dgMomFgmWallthicknessMx.getMOMPARTSDRAWINGNUMBER());
                if(update111 == 0){
                    throwException("壁厚检测配置明细数据保存失败!!!", -1);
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult deleteWallThicknessZB(DgMomFgmWallthickness dgmomfgmwallthickness) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isEmpty(dgmomfgmwallthickness.getID())){
                throwException("数据删除时,壁厚检测配置主表ID不能为空!!!", -1);
            }
            String[] split = dgmomfgmwallthickness.getID().split(",");
            for (String s : split) {
                //删除主表；
                StringBuilder deleteZBSql = WallThicknessSql.deleteUpdateZBSql(s);
                int update1 = JDBCUtils.update(conn, deleteZBSql.toString());
                if(update1 == 0){
                    throwException("壁厚检测配置主表数据更新失败!!!", -1);
                }
                //删除明细表;
                StringBuilder deleteMXSql = WallThicknessSql.deleteUpdateMXSql(s);
                int update2 = JDBCUtils.update(conn, deleteMXSql.toString());
                if(update2 == 0){
                    throwException("壁厚检测配置明细数据更新失败!!!", -1);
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult deleteWallThicknessMX(DgMomFgmWallthickness dgmomfgmwallthickness) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isEmpty(dgmomfgmwallthickness.getID())){
                throwException("数据删除时,壁厚检测配置明细ID不能为空!!!", -1);
            }
            //删除明细表;
            StringBuilder deleteMXSql = WallThicknessSql.deleteUpdateMXSql111(dgmomfgmwallthickness.getID());
            int update2 = JDBCUtils.update(conn, deleteMXSql.toString());
            if(update2 == 0){
                throwException("壁厚检测配置明细数据更新失败!!!", -1);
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult findToDoWallThicknessXBK(DgMomZzmKc dgmomzzmkc, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;


            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dgmomzzmkc.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);


            //查找线边库;
            StringBuilder xbkSql =  WallThicknessSql.findToDoWallThicknessXBKSql(dgmomzzmkc);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class,
                    StringUtils.getPageSqlByOracle(xbkSql.toString(), limitlength, startpage).toString());
            if(forList!=null && forList.size() > 0){
                StringBuilder xbkSql22 =  WallThicknessSql.findToDoWallThicknessXBKSql222(dgmomzzmkc);
                BigDecimal value = JDBCUtils.getValue(conn, xbkSql22.toString());
                totality = value.intValue();
            }
            conn.commit();
            return AjaxResult.success("查询成功！",forList,totality);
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
     * 仪器查询
     */
    public AjaxResult findYQlist(DgMomZzmKc dgmomzzmkc) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dgmomzzmkc.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);

            StringBuilder yqfindSql =  WallThicknessSql.yqfindSql(dgmomzzmkc);
            List<YqPzInfo> forList = JDBCUtils.getForList(conn, YqPzInfo.class, yqfindSql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 查询材质规格信息
     */
    public AjaxResult findMaterialAndSpecificationInfo(DgMomZzmKc dgmomzzmkc) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = WallThicknessSql.findMaterialAndSpecificationSQL(dgmomzzmkc);
            DgMomZzmKc instance = JDBCUtils.getInstance(conn, DgMomZzmKc.class, sql.toString());
            if(instance == null || instance.getMOMLEVELCODE() == null){
                throwException("根据线边库ID，查询不到管屏的层级码！！！", -1);
            }
            StringBuilder sql2 = WallThicknessSql.findMaterialAndSpecificationSQL2(instance);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, sql2.toString());
            if(forList == null || forList.size() == 0){
                throwException("材质规格数据为空！！！", -1);
            }
            conn.commit();
            return AjaxResult.success(forList);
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
     * 查询材质规格信息
     */
    public AjaxResult findMaterialAndSpecificationInfoFSB(DgMomZzmKc dgmomzzmkc) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomZzmKc> forList = new ArrayList<>();
            StringBuilder sql2 = WallThicknessSql.findMaterialAndSpecificationSQL3(dgmomzzmkc);
            forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, sql2.toString());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 保存壁厚检测执行结果
     */
    public AjaxResult saveWallThicknessResult(List<DgMomFgmWallthickneRecords> dgMomFgmWallthickneRecordsList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            checkWallThicknessResult(dgMomFgmWallthickneRecordsList);
            //保存检验结果；
            for (DgMomFgmWallthickneRecords dgMomFgmWallthickneRecords : dgMomFgmWallthickneRecordsList) {
                dgMomFgmWallthickneRecords.setID(UUID.randomUUID().toString());
                //操作人
                dgMomFgmWallthickneRecords.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                //操作时间
                dgMomFgmWallthickneRecords.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomFgmWallthickneRecords.setMOMDATASTATE("0");
                StringBuilder sql = WallThicknessSql.saveWallThicknessResultSQL(dgMomFgmWallthickneRecords);
                int update = JDBCUtils.update(conn, sql.toString(),
                        dgMomFgmWallthickneRecords.getID(),dgMomFgmWallthickneRecords.getMATERIAL(),dgMomFgmWallthickneRecords.getSPECIFICATION(),
                        dgMomFgmWallthickneRecords.getDATA1(),dgMomFgmWallthickneRecords.getDATA2(),dgMomFgmWallthickneRecords.getCHECKRESULT(),
                        dgMomFgmWallthickneRecords.getZZPID(),dgMomFgmWallthickneRecords.getYQID(),dgMomFgmWallthickneRecords.getMOMCREATEEDIT_CREATEDBY(),
                        dgMomFgmWallthickneRecords.getMOMCREATEEDIT_CREATEDON(),dgMomFgmWallthickneRecords.getMOMDATASTATE(),
                        dgMomFgmWallthickneRecords.getJSYQSX(),dgMomFgmWallthickneRecords.getJSYQXX(),dgMomFgmWallthickneRecords.getHFBM(),
                        dgMomFgmWallthickneRecords.getCHECKDATE());
                if(update == 0){
                    throwException("保存壁厚检测执行结果失败!!!", -1);
                }
            }
            //更新线边库的执行状态;
            StringBuilder updateXBKsql = WallThicknessSql.updateXBKsql(dgMomFgmWallthickneRecordsList.get(0).getZZPID(),
                    dgMomFgmWallthickneRecordsList.get(0).getCHECKDATE());
            int update = JDBCUtils.update(conn, updateXBKsql.toString());
            if(update == 0){
                throwException("更新在制屏的检测状态失败!!!", -1);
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private void checkWallThicknessResult(List<DgMomFgmWallthickneRecords> dgMomFgmWallthickneRecordsList) throws BaseException {
        if(dgMomFgmWallthickneRecordsList == null || dgMomFgmWallthickneRecordsList.size() == 0){
            throwException("检测结果数据为空！！！", -1);
        }
        for (DgMomFgmWallthickneRecords dgMomFgmWallthickneRecords : dgMomFgmWallthickneRecordsList) {
            if(StringUtils.isEmpty(dgMomFgmWallthickneRecords.getZZPID())){
                throwException("在制品ID为空！！！", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmWallthickneRecords.getYQID())){
                throwException("仪器ID为空！！！", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmWallthickneRecords.getMATERIAL())){
                throwException("材质为空！！！", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmWallthickneRecords.getSPECIFICATION())){
                throwException("规格为空！！！", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmWallthickneRecords.getDATA1())){
                throwException("数据1为空！！！", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmWallthickneRecords.getDATA2())){
                throwException("数据2为空！！！", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmWallthickneRecords.getCHECKRESULT())){
                throwException("检测结论为空！！！", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmWallthickneRecords.getCHECKDATE())){
                dgMomFgmWallthickneRecords.setCHECKDATE(sdf_ymd.format(new Date()));
            }
        }




    }

    public AjaxResult findWallThicknessResult(DgMomFgmWallthickneRecords dgmomfgmwallthicknerecords) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder findWallThicknessResultSql = WallThicknessSql.findWallThicknessResultSql(dgmomfgmwallthicknerecords);
            List<DgMomFgmWallthickneRecords> forList = JDBCUtils.getForList(conn, DgMomFgmWallthickneRecords.class, findWallThicknessResultSql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult findMomJobnumber(DgMomZzmKc dgmomzzmkc) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dgmomzzmkc.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);

            //查询工号
            StringBuilder sql = WallThicknessSql.findMomJobnumberSQL(dgmomzzmkc);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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


    public AjaxResult findMomPartsdrawingnumber(DgMomZzmKc dgmomzzmkc) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询工号
            StringBuilder sql = WallThicknessSql.findMomPartsdrawingnumber(dgmomzzmkc);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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




    public AjaxResult findMomJobnumberQX(DgMomZzmKc dgmomzzmkc) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            dgmomzzmkc.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);

            //查询工号
            StringBuilder sql = WallThicknessSql.findMomJobnumberSQLQX(dgmomzzmkc);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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


    public AjaxResult findMomPartsdrawingnumberQX(DgMomZzmKc dgmomzzmkc) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询工号
            StringBuilder sql = WallThicknessSql.findMomPartsdrawingnumberQX(dgmomzzmkc);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult findMomcomponentdrawingno(DgMomZzmKc dgmomzzmkc) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询工号
            StringBuilder sql = WallThicknessSql.findMomcomponentdrawingno(dgmomzzmkc);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 根据工号，部件号,查询相同材质，规格的拼法信息
     */
    public AjaxResult findPfbInfo(DgMomZzmKc dgmomzzmkc) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder pfbInfoListSql = WallThicknessSql.pfbInfoListSql(dgmomzzmkc);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, pfbInfoListSql.toString());
            if(forList != null && forList.size() > 0){
                for (DgMomZzmKc dgMomZzmKc : forList) {
                    dgMomZzmKc.setMOMCJBL("0");
                    dgMomZzmKc.setMOMCJGS("0");
                    dgMomZzmKc.setYJBL(0);
                    //根据工号，部件号,材质，规格查询已检测根数;
                    StringBuilder yjInfo = WallThicknessSql.findYjBhInfo(dgMomZzmKc);
                    BigDecimal value = JDBCUtils.getValue(conn, yjInfo.toString());
                    dgMomZzmKc.setYJNUMBER(value);
                    if(value != null && value.doubleValue() > 0){
                        int yjbl = MathUtil.multiply(MathUtil.divide(value, dgMomZzmKc.getMOMROOTNUMBER(), 2),100).intValue();
                        dgMomZzmKc.setYJBL(yjbl);
                    }
                    //根据部件类型，材质，规格，查询对应的抽检比例和抽检要求；
                    //查询壁厚配置主表
                    StringBuilder pzZb = WallThicknessSql.findPzZb(dgMomZzmKc);
                    DgMomZzmKc instance = JDBCUtils.getInstance(conn, DgMomZzmKc.class, pzZb.toString());
                    if(instance == null){
                        //配置主表不存在；
                    }else{
                        //查询配置明细；
                        StringBuilder pzMx1 = WallThicknessSql.findPzMb(instance.getID(),dgMomZzmKc);
                        DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, pzMx1.toString());
                        if(instance1 != null){
                            dgMomZzmKc.setMOMCJBL(instance1.getMOMCJBL());
                            dgMomZzmKc.setMOMCJGS(instance1.getMOMCJGS());
                            continue;
                        }
                        StringBuilder pzMx2 = WallThicknessSql.findPzMb(instance.getID(),null);
                        DgMomZzmKc instance2 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, pzMx2.toString());
                        if(instance2 != null){
                            dgMomZzmKc.setMOMCJBL(instance2.getMOMCJBL());
                            dgMomZzmKc.setMOMCJGS(instance2.getMOMCJGS());
                            continue;
                        }
                    }
                }
            }
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult checkWallThicknessWc(DgMomZzmKc dgmomzzmkc) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询该部件下所有的线边库，将其更新成已完成
            StringBuilder sql = WallThicknessSql.updateXBKJCsql(dgmomzzmkc);
            int update = JDBCUtils.update(conn, sql.toString());
            if(update == 0){
                throwException("更新在制品失败！！！", -1);
            }
            //更新部件计划的状态
            StringBuilder sql2 = WallThicknessSql.updateScglState(dgmomzzmkc);
            int update2 = JDBCUtils.update(conn, sql2.toString());
            if(update2 == 0){
                throwException("更新部件计划失败！！！", -1);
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }
}



