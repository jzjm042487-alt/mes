package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.service.serviceImpl;

import cn.hutool.http.ContentType;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.service.UserAssistInfoService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.sql.UserAssistInfoSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.utils.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.vo.QueryFactoryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.vo.QueryTypeWorkVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.vo.QueryUserVo;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.apache.commons.io.IOUtils;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.ContentDisposition;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.InputStreamResource;

import javax.activation.DataHandler;
import java.io.*;
import java.math.BigDecimal;
import java.net.InetAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.utils.IpConfig.getLocalHostExactAddress;

public class UserAssistInfoServiceImpl implements UserAssistInfoService {

    private Logger logger = LoggerFactory.getLogger(UserAssistInfoServiceImpl.class);

    @Override
    public JSONObject test() {

        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);

        System.out.println("success");

        return JS;
    }

    public JSONObject queryUserList(QueryUserVo queryUserVo) {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //查询用户信息
            StringBuilder queryUserSql = UserAssistInfoSql.queryUserSql();
            StringBuilder queryUserCountSql = UserAssistInfoSql.queryUserCountSql();
            if(StringUtils.isNotEmpty(queryUserVo.getSearchValue())){
                queryUserSql.append(" and ( CODE like '%" + queryUserVo.getSearchValue() + "%'");
                queryUserSql.append(" or NAME_CHS like '%" + queryUserVo.getSearchValue() + "%' ) ");

                queryUserCountSql.append(" and ( CODE like '%" + queryUserVo.getSearchValue() + "%'");
                queryUserCountSql.append(" or NAME_CHS like '%" + queryUserVo.getSearchValue() + "%' ) ");
            }

            List<GspUser> userList = JDBCUtils.getForList(conn,GspUser.class, StringUtils.getPageSqlByOracle(queryUserSql.toString(), queryUserVo.getLimitlength(), queryUserVo.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryUserCountSql.toString());

            JS.put("data", userList);
            JS.put("count", count);

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject addUserAssistInfo(List<UserAssistInfo> userAssistInfoList) {

        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info", "新增成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            if(StringUtils.isNotEmpty(userAssistInfoList) && userAssistInfoList.size()>0){
                PreparedStatement ps = null;
                StringBuilder sql = UserAssistInfoSql.saveUserAssistInfoSql();
                ps = conn.prepareStatement(sql.toString());
                for(UserAssistInfo userAssistInfo:userAssistInfoList){

                    //查询该用户是否已经添加过
                    StringBuilder queryUserAssistInfoSql = UserAssistInfoSql.queryUserAssistInfoSql();
                    queryUserAssistInfoSql.append(" and ID = '" + userAssistInfo.getId() + "'");
                    UserAssistInfo result = JDBCUtils.getInstance(conn,UserAssistInfo.class,queryUserAssistInfoSql.toString());
                    if(StringUtil.isNotEmpty(result)){
                        throw new RuntimeException("编号为"+userAssistInfo.getCode()+",姓名为"+userAssistInfo.getName()+"的用户已经添加过！");
                    }

                    userAssistInfo.setVersion(new Timestamp(new Date().getTime()));
                    userAssistInfo.setMomdatastate("0");
                    userAssistInfo.setMomlsabandon("0");
                    userAssistInfo.setMomcreateedit_createdby(curSession.getUserName());
                    userAssistInfo.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
                    userAssistInfo.setWorkshopid(curSession.getSysOrgId());

                    ps.setObject(1,userAssistInfo.getId());
                    ps.setObject(2,userAssistInfo.getCode());
                    ps.setObject(3,userAssistInfo.getName());
                    ps.setObject(4,userAssistInfo.getRemark());
                    ps.setObject(5,userAssistInfo.getVersion());
                    ps.setObject(6,userAssistInfo.getWorkshopid());
                    ps.setObject(7,userAssistInfo.getMomdatastate());
                    ps.setObject(8,userAssistInfo.getMomlsabandon());
                    ps.setObject(9,userAssistInfo.getMomcreateedit_createdby());
                    ps.setObject(10,userAssistInfo.getMomcreateedit_createdon());
                    ps.setObject(11,userAssistInfo.getMomesignature());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

//            userAssistInfo.setVersion(new Timestamp(new Date().getTime()));
//            userAssistInfo.setMomdatastate("0");
//            userAssistInfo.setMomlsabandon("0");
//            userAssistInfo.setMomcreateedit_createdby(curSession.getUserName());
//            userAssistInfo.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
//            userAssistInfo.setWorkshopid(curSession.getSysOrgId());
//
//            StringBuilder sql = UserAssistInfoSql.saveUserAssistInfoSql();
//
//            int insertCount = JDBCUtils.update(conn,sql.toString(),userAssistInfo.getId(),userAssistInfo.getCode(),userAssistInfo.getName()
//                    ,userAssistInfo.getRemark(),userAssistInfo.getVersion(),userAssistInfo.getWorkshopid()
//                    ,userAssistInfo.getMomdatastate(),userAssistInfo.getMomlsabandon(),userAssistInfo.getMomcreateedit_createdby(),
//                    userAssistInfo.getMomcreateedit_createdon());
//            if(insertCount == 0){
//                throw new RuntimeException("新增人员辅助信息Sql异常！");
//            }
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject queryUserAssistInfoList(QueryUserVo queryUserVo) {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryUserAssistInfoSql = UserAssistInfoSql.queryUserAssistInfoSql();
            StringBuilder queryUserAssistInfoCountSql = UserAssistInfoSql.queryUserAssistInfoCountSql();
            if(StringUtils.isNotEmpty(queryUserVo.getCode())){
                queryUserAssistInfoSql.append(" and ry.CODE like '%" + queryUserVo.getCode() + "%'");

                queryUserAssistInfoCountSql.append(" and CODE like '%" + queryUserVo.getCode() + "%'");
            }
            if(StringUtils.isNotEmpty(queryUserVo.getName())){
                queryUserAssistInfoSql.append(" and ry.NAME like '%" + queryUserVo.getName() + "%' ");

                queryUserAssistInfoCountSql.append(" and NAME like '%" + queryUserVo.getName() + "%' ");
            }
//            if(StringUtils.isNotEmpty(queryUserVo.getSearchValue())){
//                queryUserAssistInfoSql.append(" and ( CODE like '%" + queryUserVo.getSearchValue() + "%'");
//                queryUserAssistInfoSql.append(" or NAME like '%" + queryUserVo.getSearchValue() + "%' ) ");
//
//                queryUserAssistInfoCountSql.append(" and ( CODE like '%" + queryUserVo.getSearchValue() + "%'");
//                queryUserAssistInfoCountSql.append(" or NAME like '%" + queryUserVo.getSearchValue() + "%' ) ");
//            }

            List<UserAssistInfo> userList = JDBCUtils.getForList(conn,UserAssistInfo.class, StringUtils.getPageSqlByOracle(queryUserAssistInfoSql.toString(), queryUserVo.getLimitlength(), queryUserVo.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryUserAssistInfoCountSql.toString());

            JS.put("data", userList);
            JS.put("count", count);

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;

    }

    public JSONObject queryUserAssistInfo(UserAssistInfo param) {

        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryUserAssistInfoSql = UserAssistInfoSql.queryUserAssistInfoSql();
            queryUserAssistInfoSql.append(" and ry.ID = '" + param.getId() + "'");
            UserAssistInfo userAssistInfo = JDBCUtils.getInstance(conn,UserAssistInfo.class,queryUserAssistInfoSql.toString());

            //查询焊工资质
            StringBuilder queryHgzzSql = UserAssistInfoSql.queryHgzzSql();
            queryHgzzSql.append(" and MOMUSERID = '" + param.getId() + "'");
            List<WelderQualification> welderList = JDBCUtils.getForList(conn,WelderQualification.class,queryHgzzSql.toString());
            userAssistInfo.setWelderList(welderList);

            //查询质检资质
            StringBuilder queryZjzzSql = UserAssistInfoSql.queryZjzzSql();
            queryZjzzSql.append(" and MOMUSERID = '" + param.getId() + "'");
            List<InspectionQualification> inspectionList = JDBCUtils.getForList(conn,InspectionQualification.class,queryZjzzSql.toString());
            userAssistInfo.setInspectionList(inspectionList);

            JS.put("data", userAssistInfo);
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject updateUserAssistInfo(UserAssistInfo userAssistInfo) {
        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            //更新车间和工种、仓库
            StringBuilder updateUserAssistInfoSql = UserAssistInfoSql.updateUserAssistInfoSql();
            int updateUserAssistInfoCount = JDBCUtils.update(conn,updateUserAssistInfoSql.toString(),userAssistInfo.getMomfactoryid(),userAssistInfo.getMomfactoryshortname()
                    ,userAssistInfo.getMomtypeworkid(),userAssistInfo.getMomtypeworkname(),userAssistInfo.getMomwarehouseid()
                    ,userAssistInfo.getMomwarehousename(),userAssistInfo.getMomesignature(),userAssistInfo.getId());
            if(updateUserAssistInfoCount == 0){
                throw new RuntimeException("更新人员辅助信息Sql异常！");
            }

            //更新焊工资质
            updateHgzz(userAssistInfo,conn,sdf,curSession);

            //更新质检资质
            updateZjzz(userAssistInfo,conn,sdf,curSession);

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject updateBatchUserAssistInfo(UserAssistInfo userAssistInfo) {

        CafSession curSession = CAFContext.current.getCurrentSession();
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            String ids = userAssistInfo.getIds();
            String[] idsArray = ids.split(",");
            for(String id:idsArray){
                userAssistInfo.setId(id);
                //更新车间和工种、仓库
                if(idsArray.length>1){
                    StringBuilder updateUserAssistInfoSql = UserAssistInfoSql.updateBathUserAssistInfoSql();
                    int updateUserAssistInfoCount = JDBCUtils.update(conn,updateUserAssistInfoSql.toString(),userAssistInfo.getMomfactoryid(),userAssistInfo.getMomfactoryshortname()
                            ,userAssistInfo.getMomtypeworkid(),userAssistInfo.getMomtypeworkname(),userAssistInfo.getMomwarehouseid()
                            ,userAssistInfo.getMomwarehousename(),userAssistInfo.getId());
                    if(updateUserAssistInfoCount == 0){
                        throw new RuntimeException("更新人员辅助信息Sql异常！");
                    }
                }else{
                    StringBuilder updateUserAssistInfoSql = UserAssistInfoSql.updateUserAssistInfoSql();
                    int updateUserAssistInfoCount = JDBCUtils.update(conn,updateUserAssistInfoSql.toString(),userAssistInfo.getMomfactoryid(),userAssistInfo.getMomfactoryshortname()
                            ,userAssistInfo.getMomtypeworkid(),userAssistInfo.getMomtypeworkname(),userAssistInfo.getMomwarehouseid()
                            ,userAssistInfo.getMomwarehousename(),userAssistInfo.getMomesignature(),userAssistInfo.getId());
                    if(updateUserAssistInfoCount == 0){
                        throw new RuntimeException("更新人员辅助信息Sql异常！");
                    }
                }

                //更新焊工资质
                updateHgzz(userAssistInfo,conn,sdf,curSession);

                //更新质检资质
                updateZjzz(userAssistInfo,conn,sdf,curSession);

            }


        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }


    private void updateZjzz(UserAssistInfo userAssistInfo, Connection conn, SimpleDateFormat sdf,CafSession curSession) throws Exception {
        //判断质检资质数据是新增还是修改
        StringBuilder updateInspectionIds = new StringBuilder();
        List<InspectionQualification> addInspectionList = new ArrayList<>();
        List<InspectionQualification> updateInspectionList = new ArrayList<>();

        List<InspectionQualification> inspectionList = userAssistInfo.getInspectionList();
        for(InspectionQualification inspection : inspectionList) {

            if(StringUtils.isNotEmpty(inspection.getId())){
                updateInspectionList.add(inspection);
                updateInspectionIds.append(inspection.getId()).append(",");
            }else{
                addInspectionList.add(inspection);
            }

        }
        //删除已删除的数据
        StringBuilder deleteZjzzSql = UserAssistInfoSql.deleteZjzzSql();
        deleteZjzzSql.append(" where MOMUSERID=? ");
        if(StringUtils.isNotEmpty(updateInspectionIds)){
            deleteZjzzSql.append(" and ID not in (" + StringUtils.conversionDataForIn(updateInspectionIds.toString())+ ")");
        }
        JDBCUtils.update(conn,deleteZjzzSql.toString(),userAssistInfo.getId());

        //新增质检资质
        if(StringUtils.isNotEmpty(addInspectionList) && addInspectionList.size()>0){
            PreparedStatement ps = null;
            ps = conn.prepareStatement(UserAssistInfoSql.addZjzzSql().toString());
            for (InspectionQualification insert : addInspectionList) {
                Date momexpirationtime = null;
                if(StringUtils.isNotEmpty(insert.getMomexpirationtime())){
                    momexpirationtime = new Timestamp(sdf.parse(insert.getMomexpirationtime()).getTime());
                }

                insert.setId(UUID.randomUUID().toString());
                insert.setMomuserid(userAssistInfo.getId());
                insert.setVersion(new Timestamp(new Date().getTime()));
                insert.setMomdatastate("0");
                insert.setMomlsabandon("0");
                insert.setMomcreateedit_createdby(curSession.getUserName());
                insert.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
                insert.setWorkshopid(curSession.getSysOrgId());

                ps.setObject(1,insert.getId());
                ps.setObject(2,insert.getMomcertificatenumber());
                ps.setObject(3,insert.getMominspectiontype());
                ps.setObject(4,insert.getMomtyperank());
                ps.setObject(5,momexpirationtime);
                ps.setObject(6,insert.getMomuserid());
                ps.setObject(7,insert.getVersion());
                ps.setObject(8,insert.getWorkshopid());
                ps.setObject(9,insert.getMomdatastate());
                ps.setObject(10,insert.getMomlsabandon());
                ps.setObject(11,insert.getMomcreateedit_createdby());
                ps.setObject(12,insert.getMomcreateedit_createdon());
                ps.addBatch();
            }
            ps.executeBatch();
        }

        //修改质检资质
        if(StringUtils.isNotEmpty(updateInspectionList) && updateInspectionList.size()>0){
            PreparedStatement ps = null;
            ps = conn.prepareStatement(UserAssistInfoSql.updateZjzzSql().toString());
            for (InspectionQualification update : updateInspectionList) {
                Date momexpirationtime = null;
                if(StringUtils.isNotEmpty(update.getMomexpirationtime())){
                    momexpirationtime = new Timestamp(sdf.parse(update.getMomexpirationtime()).getTime());
                }
                ps.setObject(1,update.getMomcertificatenumber());
                ps.setObject(2,update.getMominspectiontype());
                ps.setObject(3,update.getMomtyperank());
                ps.setObject(4,momexpirationtime);
                ps.setObject(5,update.getId());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private void updateHgzz(UserAssistInfo userAssistInfo,Connection conn,SimpleDateFormat sdf,CafSession curSession) throws Exception {
        //判断焊工资质数据是新增还是修改
        StringBuilder updateWelderIds = new StringBuilder();
        List<WelderQualification> addWelderList = new ArrayList<>();
        List<WelderQualification> updateWelderList = new ArrayList<>();

        List<WelderQualification> welderList = userAssistInfo.getWelderList();
        for(WelderQualification welder : welderList) {

            if(StringUtils.isNotEmpty(welder.getId())){
                updateWelderList.add(welder);
                updateWelderIds.append(welder.getId()).append(",");
            }else{
                addWelderList.add(welder);
            }

        }
        //删除已删除的数据
        StringBuilder deleteHgzzSql = UserAssistInfoSql.deleteHgzzSql();
        deleteHgzzSql.append(" where MOMUSERID=? ");
        if(StringUtils.isNotEmpty(updateWelderIds)){
            deleteHgzzSql.append(" and ID not in (" + StringUtils.conversionDataForIn(updateWelderIds.toString())+ ")");
        }
        JDBCUtils.update(conn,deleteHgzzSql.toString(),userAssistInfo.getId());

        //新增焊工资质
        if(StringUtils.isNotEmpty(addWelderList) && addWelderList.size()>0){
            PreparedStatement ps = null;
            ps = conn.prepareStatement(UserAssistInfoSql.addHgzzSql().toString());
            for (WelderQualification insert : addWelderList) {
                Date momexpirationtime = null;
                if(StringUtils.isNotEmpty(insert.getMomexpirationtime())){
                    momexpirationtime = new Timestamp(sdf.parse(insert.getMomexpirationtime()).getTime());
                }

                insert.setId(UUID.randomUUID().toString());
                insert.setMomuserid(userAssistInfo.getId());
                insert.setVersion(new Timestamp(new Date().getTime()));
                insert.setMomdatastate("0");
                insert.setMomlsabandon("0");
                insert.setMomcreateedit_createdby(curSession.getUserName());
                insert.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
                insert.setWorkshopid(curSession.getSysOrgId());

                ps.setObject(1,insert.getId());
                ps.setObject(2,insert.getMomsteelsealnumber());
                ps.setObject(3,insert.getMomqualificationtype());
                ps.setObject(4,insert.getMomqualificationproject());
                ps.setObject(5,momexpirationtime);
                ps.setObject(6,insert.getMomuserid());
                ps.setObject(7,insert.getVersion());
                ps.setObject(8,insert.getWorkshopid());
                ps.setObject(9,insert.getMomdatastate());
                ps.setObject(10,insert.getMomlsabandon());
                ps.setObject(11,insert.getMomcreateedit_createdby());
                ps.setObject(12,insert.getMomcreateedit_createdon());
                ps.addBatch();
            }
            ps.executeBatch();
        }

        //修改焊工资质
        if(StringUtils.isNotEmpty(updateWelderList) && updateWelderList.size()>0){
            PreparedStatement ps = null;
            ps = conn.prepareStatement(UserAssistInfoSql.updateHgzzSql().toString());
            for (WelderQualification update : updateWelderList) {
                Date momexpirationtime = null;
                if(StringUtils.isNotEmpty(update.getMomexpirationtime())){
                    momexpirationtime = new Timestamp(sdf.parse(update.getMomexpirationtime()).getTime());
                }
                ps.setObject(1,update.getMomsteelsealnumber());
                ps.setObject(2,update.getMomqualificationtype());
                ps.setObject(3,update.getMomqualificationproject());
                ps.setObject(4,momexpirationtime);
                ps.setObject(5,update.getId());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public JSONObject queryFactoryList(QueryFactoryVo queryFactoryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryFactorySql = UserAssistInfoSql.queryFactorySql();
            StringBuilder queryFactoryCountSql = UserAssistInfoSql.queryFactoryCountSql();
            if(StringUtils.isNotEmpty(queryFactoryVo.getSearchValue())){
                queryFactorySql.append(" and ( MOMFACTORYCODE like '%" + queryFactoryVo.getSearchValue() + "%'");
                queryFactorySql.append(" or MOMFACTORYSHORTNAME like '%" + queryFactoryVo.getSearchValue() + "%' ) ");

                queryFactoryCountSql.append(" and ( MOMFACTORYCODE like '%" + queryFactoryVo.getSearchValue() + "%'");
                queryFactoryCountSql.append(" or MOMFACTORYSHORTNAME like '%" + queryFactoryVo.getSearchValue() + "%' ) ");
            }

//            List<Factory> userList = JDBCUtils.getForList(conn, Factory.class, StringUtils.getPageSqlByOracle(queryFactorySql.toString()
//                    , queryFactoryVo.getLimitlength(), queryFactoryVo.getStartpage()).toString());
            List<Factory> userList = JDBCUtils.getForList(conn, Factory.class, queryFactorySql.toString());
//            BigDecimal count = JDBCUtils.getValue(conn, queryFactoryCountSql.toString());

            JS.put("data", userList);
//            JS.put("count", count);

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject queryTypeWorkList(QueryTypeWorkVo queryTypeWorkVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryTypeWorkSql = UserAssistInfoSql.queryTypeWorkSql();
            StringBuilder queryTypeWorkCountSql = UserAssistInfoSql.queryTypeWorkCountSql();
            if(StringUtils.isNotEmpty(queryTypeWorkVo.getSearchValue())){
                queryTypeWorkSql.append(" and ( MOMTYPEWORKCODE like '%" + queryTypeWorkVo.getSearchValue() + "%'");
                queryTypeWorkSql.append(" or MOMTYPEWORKNAME like '%" + queryTypeWorkVo.getSearchValue() + "%' ) ");

                queryTypeWorkCountSql.append(" and ( MOMTYPEWORKCODE like '%" + queryTypeWorkVo.getSearchValue() + "%'");
                queryTypeWorkCountSql.append(" or MOMTYPEWORKNAME like '%" + queryTypeWorkVo.getSearchValue() + "%' ) ");
            }

            List<TypeWork> userList = JDBCUtils.getForList(conn, TypeWork.class, queryTypeWorkSql.toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryTypeWorkCountSql.toString());
//            List<TypeWork> userList = JDBCUtils.getForList(conn, TypeWork.class, StringUtils.getPageSqlByOracle(queryTypeWorkSql.toString()
//                    , queryTypeWorkVo.getLimitlength(), queryTypeWorkVo.getStartpage()).toString());
//            BigDecimal count = JDBCUtils.getValue(conn, queryTypeWorkCountSql.toString());

            JS.put("data", userList);
//            JS.put("count", count);

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject deleteUserAssistInfo(UserAssistInfo userAssistInfo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder deleteUserAssistInfoSql = UserAssistInfoSql.deleteUserAssistInfoSql();
            deleteUserAssistInfoSql.append("  where ID in (" +StringUtils.conversionDataForIn(userAssistInfo.getId())+")");
            int deleteUserAssistInfoCount = JDBCUtils.update(conn,deleteUserAssistInfoSql.toString());
            if(deleteUserAssistInfoCount == 0){
                throw new RuntimeException("删除人员辅助信息Sql异常！");
            }

            //删除焊工资质
            StringBuilder deleteHgzzSql = UserAssistInfoSql.deleteHgzzSql();
            deleteHgzzSql.append("  where MOMUSERID in (" +StringUtils.conversionDataForIn(userAssistInfo.getId())+")");
            JDBCUtils.update(conn,deleteHgzzSql.toString());
            //删除质检资质
            StringBuilder deleteZjzzSql = UserAssistInfoSql.deleteZjzzSql();
            deleteZjzzSql.append("  where MOMUSERID in (" +StringUtils.conversionDataForIn(userAssistInfo.getId())+")");
            JDBCUtils.update(conn,deleteZjzzSql.toString());

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject queryWareHouseList() {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder queryWareHouseSql = UserAssistInfoSql.queryWareHouseSql();

            List<WareHouse> wareHouseList = JDBCUtils.getForList(conn, WareHouse.class, queryWareHouseSql.toString());

            JS.put("data", wareHouseList);

        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject uploadSignatureTest(Attachment fileDrawing) {
        JSONObject JS = new JSONObject();
        JS.put("info", "文件上传成功!");
        JS.put("status", 200);

        String parentFileName = "eSignature";
        String momAttachment = "momAttachment";
//        Connection conn = null;
        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);

            String previewPath = "";
            Integer res = 0;

            try {
                DataHandler dataHandler = fileDrawing.getDataHandler();
                ContentDisposition contentDisposition = fileDrawing.getContentDisposition();
                String filename = contentDisposition.getFilename();
                InputStream in = dataHandler.getInputStream();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                String uuId = UUID.randomUUID().toString();
                String realFileName = uuId.replaceAll("-", "") + "_" + filename;
                byte[] buffer = new byte[1024];
                int len;
                while ((len = in.read(buffer)) > -1) {
                    baos.write(buffer, 0, len);
                }
                baos.flush();
                InputStream stream = new ByteArrayInputStream(baos.toByteArray());
                previewPath = writeFile(momAttachment, parentFileName, stream, realFileName);

                previewPath = writeFile(momAttachment, parentFileName, stream, realFileName);
                JS.put("data", previewPath);

            } catch (IOException e) {
                throw new RuntimeException("读写文件有误.");
            }
//            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", "获取数据失败!");
            JS.put("status", 500);
            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
        } finally {
//            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject uploadSignature(Attachment fileDrawing) {
        JSONObject JS = new JSONObject();
        JS.put("info", "文件上传成功!");
        JS.put("status", 200);

        String parentFileName = "eSignature";
        String momAttachment = "momAttachment";
//        Connection conn = null;
        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);

            String previewPath = "";
            Integer res = 0;

            try {
                DataHandler dataHandler = fileDrawing.getDataHandler();
                ContentDisposition contentDisposition = fileDrawing.getContentDisposition();
                String filename = getCorrectFilename(contentDisposition);
                InputStream in = dataHandler.getInputStream();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                String uuId = UUID.randomUUID().toString();
                String realFileName = uuId.replaceAll("-", "") + "_" + filename;
                byte[] buffer = new byte[1024];
                int len;
                while ((len = in.read(buffer)) > -1) {
                    baos.write(buffer, 0, len);
                }
                baos.flush();
//                InputStream stream = new ByteArrayInputStream(baos.toByteArray());
//                previewPath = writeFile(momAttachment, parentFileName, stream, realFileName);
                InputStream stream1 = new ByteArrayInputStream(baos.toByteArray());
                InputStream stream2 = new ByteArrayInputStream(baos.toByteArray());
                InetAddress addr = getLocalHostExactAddress();
                if ("10.81.132.30".equals(addr.getHostAddress())) {
                    uploadPLT("10.81.132.33", stream1, filename, realFileName);
                } else if ("10.81.132.33".equals(addr.getHostAddress())) {
                    uploadPLT("10.81.132.30", stream1, filename, realFileName);
                }

                previewPath = writeFile(momAttachment, parentFileName, stream2, realFileName);
                JS.put("data", previewPath);

            } catch (IOException e) {
                throw new RuntimeException("读写文件有误.");
            }
//            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", "获取数据失败!");
            JS.put("status", 500);
            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
        } finally {
//            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }


    public String writeFile(String momAttachment, String parentFileName, InputStream in, String realFileName) throws IOException {


        String serverPath = System.getProperty("server.runtime.path.name", "");
        String basePath = new File(serverPath).getParentFile().getAbsolutePath() + "/web/" + momAttachment + "/" + parentFileName + "/";

        File file = new File(basePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        // 使用File构造函数确保中文文件名编码正确
        File targetFile = new File(file, realFileName);
        try (InputStream i = in;
             OutputStream out = new FileOutputStream(targetFile)) {
            IOUtils.copy(i, out);
        } catch (IOException e) {
            //logger.error(e.getMessage());
            throw e;
        }
        return "/" + momAttachment + "/" + parentFileName + "/" + realFileName;
    }

    private void uploadPLT(String ip, InputStream in, String fileName, String realFileName) {
        JSONObject JS = new JSONObject();
        Map<String, Object> params = new HashMap<>();
        params.put("files", createIs(in, fileName));
        long timestamp = new java.util.Date().getTime() / 1000L;
        String url = "http://" + ip + ":5200/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/uploadSignatureToOther?realFileName=" + realFileName;
        try {
            HttpResponse res = HttpRequest
                    .post(url)
                    .header("X-Timestamp", String.valueOf(timestamp))
                    .header("Authorization", "Bearer 4f7dd869-292a-25d8-3f8e-de8c29822159")
                    .header("X-ECC-Current-Tenant", "921184")
                    .header("Accept-Language", "zh-CHS")
                    .header(Header.CONTENT_TYPE.getValue(), ContentType.MULTIPART.getValue())
                    .form(params)
                    .setConnectionTimeout(60000)
                    .execute();
        } catch (Exception e) {

        }
    }

    public void uploadSignatureToOther(Attachment fileDrawing, String realFileName) {

        String parentFileName = "eSignature";
        String momAttachment = "momAttachment";
        try {
            writeFileReturnStr(fileDrawing, momAttachment, parentFileName, realFileName);
        } catch (IOException e) {
            throw new RuntimeException("读写文件有误.");
        }
    }

    public String writeFileReturnStr(Attachment fileDrawing, String momAttachment, String parentFileName, String realFileName) throws IOException {
        DataHandler dataHandler = fileDrawing.getDataHandler();
        ContentDisposition contentDisposition = fileDrawing.getContentDisposition();
        String filename = contentDisposition.getFilename();

        String serverPath = System.getProperty("server.runtime.path.name", "");
        String basePath = new File(serverPath).getParentFile().getAbsolutePath() + "/web/" + momAttachment + "/" + parentFileName + "/";

        File file = new File(basePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        // 使用File构造函数确保中文文件名编码正确
        File targetFile = new File(file, realFileName);
        try (InputStream in = dataHandler.getInputStream();
             OutputStream out = new FileOutputStream(targetFile)) {
            IOUtils.copy(in, out);
        } catch (IOException e) {
            //logger.error(e.getMessage());
            throw e;
        }
        return "/" + momAttachment + "/" + parentFileName + "/" + realFileName;
    }


    private InputStreamResource createIs(InputStream in, String fileName) {
        InputStreamResource isr = null;
        isr = new InputStreamResource(in, fileName);
        return isr;

    }

    /**
     * 获取正确的文件名，处理中文编码问题
     * @param contentDisposition ContentDisposition对象
     * @return 正确编码的文件名
     */
    private String getCorrectFilename(ContentDisposition contentDisposition) {
        if (contentDisposition == null) {
            return "";
        }
        
        String filename = contentDisposition.getFilename();
        if (filename == null || filename.isEmpty()) {
            return "";
        }
        
        try {
            // 尝试从filename*参数获取UTF-8编码的文件名（RFC 5987格式）
            String filenameStar = contentDisposition.getParameter("filename*");
            if (filenameStar != null && !filenameStar.isEmpty()) {
                // 格式可能是: UTF-8''encoded-filename 或 UTF-8'zh-CN'encoded-filename
                if (filenameStar.startsWith("UTF-8''") || filenameStar.startsWith("utf-8''")) {
                    String encodedName = filenameStar.substring(7);
                    return URLDecoder.decode(encodedName, StandardCharsets.UTF_8.name());
                } else if (filenameStar.contains("'")) {
                    // 格式: UTF-8'zh-CN'encoded-filename
                    int lastQuoteIndex = filenameStar.lastIndexOf("'");
                    if (lastQuoteIndex > 0 && lastQuoteIndex < filenameStar.length() - 1) {
                        String encodedName = filenameStar.substring(lastQuoteIndex + 1);
                        return URLDecoder.decode(encodedName, StandardCharsets.UTF_8.name());
                    }
                }
            }
            
            // 如果filename包含URL编码的字符，尝试解码
            if (filename.contains("%")) {
                try {
                    return URLDecoder.decode(filename, StandardCharsets.UTF_8.name());
                } catch (Exception e) {
                    // 如果解码失败，继续尝试其他方法
                }
            }
            
            // 尝试从ISO-8859-1转换为UTF-8（常见情况）
            // 当ContentDisposition.getFilename()返回ISO-8859-1编码的字符串时，
            // 需要先将其转换为字节数组（使用ISO-8859-1），然后再用UTF-8解码
            try {
                byte[] bytes = filename.getBytes(StandardCharsets.ISO_8859_1);
                String utf8Filename = new String(bytes, StandardCharsets.UTF_8);
                // 如果转换后的字符串包含中文字符，说明转换成功
                if (utf8Filename.matches(".*[\\u4e00-\\u9fa5].*")) {
                    return utf8Filename;
                }
            } catch (Exception e) {
                // 转换失败，使用原始文件名
            }
            
            // 如果以上方法都失败，返回原始文件名
            return filename;
        } catch (Exception e) {
            logger.error("处理文件名编码时发生错误: " + e.getMessage(), e);
            return filename;
        }
    }
}
