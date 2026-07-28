package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.entity.PartChangeInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.service.PartChangeInfoService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.sql.PartChangeInfoSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.vo.PartChangeInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.activation.DataHandler;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PartChangeInfoServiceImpl implements PartChangeInfoService {
    public JSONObject dataImport(MultipartBody multipartBody,String momPlanMonth) {
        JSONObject JS = new JSONObject();
        JS.put("info", "文件上传成功!");
        JS.put("status", 200);
        File files = null;
        FileInputStream fis = null;
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());

            SimpleDateFormat timeFormat = new SimpleDateFormat("yyyyMMddHHmmssSSS");

            List<Attachment> attachments = multipartBody.getAllAttachments();
            for (Attachment attachment : attachments) {
                DataHandler dataHandler = attachment.getDataHandler();
                InputStream inputStream = dataHandler.getInputStream();
                try {
                    inputStream.mark(0); // 尝试标记流位置
                    inputStream.reset(); // 尝试重置流
                } catch (IOException e) {
                    e.printStackTrace();
                }
                //文件名称
                String fileName = dataHandler.getDataSource().getName();
                //文件类型
                String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
                // 处理上传的文件
                Workbook workbook;
                if ("xls".equals(fileType)) {
                    workbook = new HSSFWorkbook(inputStream);
                } else if ("xlsx".equals(fileType)) {
                    workbook = new XSSFWorkbook(inputStream);
                } else {
                    throw new RuntimeException("请选择,文件后缀（xls/xlsx）文件!");
                }
                Map<Object, List<List<Object>>> listValuesMap = ExcelUtil.readDataFromExcels(workbook, 2);
                analyseData(conn, listValuesMap,curSession,workShop,momPlanMonth);
            }
            conn.commit();
        } catch (RuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            return JS;
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            JS.put("info", "文件上传失败，请联系管理员!");
            JS.put("status", 500);
            return JS;
        } finally {
            JDBCUtils.closeResource(conn, null, null);
            try {
                if (files != null) files.deleteOnExit();
                if (fis != null) fis.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return JS;
    }

    private void analyseData(Connection conn, Map<Object, List<List<Object>>> listValuesMap,CafSession curSession,WorkShop workShop,String momPlanMonth) throws Exception {

        List<PartChangeInfo> deleteList = new ArrayList<>();
        List<PartChangeInfo>  infoList = new ArrayList<>();
        List<List<Object>> dataList = listValuesMap.get(0);
        for(List<Object> data:dataList){
            int size = data.size();
            int number = 0;
            if(data.size()>3){
                number = (data.size() - 3)/2;
            }
            if(number >0){
                for(int i = 0;i<number;i++){
                    int addLength = 1;
                    if(i > 0){
                        addLength = addLength + i * 2;
                    }
                    if(StringUtil.isEmpty((String) data.get(2 + addLength))){
                        continue;
                    }
                    String mompartdrawingno = (String) data.get(2);
                    mompartdrawingno = mompartdrawingno.replace(" ","");
                    if(!mompartdrawingno.contains("MX")){
                        mompartdrawingno += "MX";
                    }
                    PartChangeInfo partChangeInfo = new PartChangeInfo();
                    partChangeInfo.setMomjobnumber((String) data.get(1));
                    partChangeInfo.setMompartdrawingno(mompartdrawingno);
                    partChangeInfo.setTempmodno((String) data.get(2 + addLength));
                    partChangeInfo.setAffectedprocess((String) data.get(3 + addLength));
                    partChangeInfo.setMomPlanMonth(momPlanMonth);
                    infoList.add(partChangeInfo);

                    List<PartChangeInfo> existList = JDBCUtils.getForList(conn,PartChangeInfo.class, PartChangeInfoSql.queryPartChangeInfoSql().toString(),(String) data.get(1),mompartdrawingno);
                    if(!existList.isEmpty()){
                        deleteList.addAll(existList);
                    }
                }
            }
        }
        //删除已有数据
        getDeleteData(conn,deleteList);
        //插入数据
        getInsertData(conn,infoList,curSession,workShop);
    }

    private void getDeleteData(Connection conn, List<PartChangeInfo> deleteList) throws Exception {
        if(!deleteList.isEmpty() && deleteList.size() > 0 ){
            String dataIds = deleteList.stream().map(PartChangeInfo::getId).collect(Collectors.joining(","));
            StringBuilder deleteSql = PartChangeInfoSql.deletePartChangeInfoSql();
            deleteSql.append(" where id in (" + StringUtil.conversionDataForIn(dataIds) + ")");
            int deleteCount = JDBCUtils.update(conn,deleteSql.toString());
            if (deleteCount == 0) {
                throw new RuntimeException("删除已有数据失败!");
            }
        }
    }

    private void getInsertData(Connection conn, List<PartChangeInfo> infoList,CafSession curSession,WorkShop workShop) throws SQLException {
        PreparedStatement ps = null;
        ps = conn.prepareStatement(PartChangeInfoSql.addPartChangeInfoSql().toString());
        for (PartChangeInfo insert : infoList) {
            ps.setObject(1, UUID.randomUUID().toString());
            ps.setObject(2, new Timestamp(new Date().getTime()));
            ps.setObject(3, "0");
            ps.setObject(4, "0");
            ps.setObject(5, curSession.getUserName());
            ps.setObject(6, new Timestamp(new Date().getTime()));
            ps.setObject(7, workShop.getMOMWORKSHOPLD());
            ps.setObject(8, insert.getMomjobnumber());
            ps.setObject(9, insert.getMompartdrawingno());
            ps.setObject(10, insert.getTempmodno());
            ps.setObject(11, insert.getAffectedprocess());
            ps.setObject(12, insert.getMomPlanMonth());

            ps.addBatch();
        }
        ps.executeBatch();
    }

    public JSONObject queryDataList(PartChangeInfoVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryDataSql = PartChangeInfoSql.queryDataSql();
            StringBuilder queryCountSql = PartChangeInfoSql.queryCountSql();
            if(StringUtils.isNotEmpty(queryVo.getMomjobnumber())){
                queryDataSql.append(" and MOMJOBNUMBER like '%" + queryVo.getMomjobnumber() + "%'");
                queryCountSql.append(" and MOMJOBNUMBER like '%" + queryVo.getMomjobnumber() + "%'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMompartdrawingno())){
                queryDataSql.append(" and MOMPARTDRAWINGNO like '%" + queryVo.getMompartdrawingno() + "%'");
                queryCountSql.append(" and MOMPARTDRAWINGNO like '%" + queryVo.getMompartdrawingno() + "%'");
            }
            if(StringUtils.isNotEmpty(queryVo.getMomPlanMonth())){
                queryDataSql.append(" and MOMPLANMONTH = '" + queryVo.getMomPlanMonth() + "'");
                queryCountSql.append(" and MOMPLANMONTH = '" + queryVo.getMomPlanMonth() + "'");
            }
            queryDataSql.append(" order by MOMPLANMONTH,MOMJOBNUMBER,MOMPARTDRAWINGNO ");
            List<PartChangeInfo> dataList = JDBCUtils.getForList(conn,PartChangeInfo.class, StringUtils.getPageSqlByOracle(
                    queryDataSql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());
            BigDecimal count = JDBCUtils.getValue(conn, queryCountSql.toString());

            JS.put("data", dataList);
            if(StringUtils.isEmpty(dataList) || dataList.size() == 0){
                JS.put("count", new BigDecimal(0));
            }else{
                JS.put("count", count);
            }

            conn.commit();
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
}
