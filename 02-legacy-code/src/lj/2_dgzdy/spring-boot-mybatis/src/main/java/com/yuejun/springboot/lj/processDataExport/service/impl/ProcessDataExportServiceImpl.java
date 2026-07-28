package com.yuejun.springboot.lj.processDataExport.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.body.MultipartBody;
import cn.hutool.poi.excel.ExcelUtil;
import com.alibaba.fastjson.JSONObject;

import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.processDataExport.entity.ProcessData;
import com.yuejun.springboot.lj.processDataExport.entity.ProcessDataDetail;
import com.yuejun.springboot.lj.processDataExport.entity.dto.ProcessDataDto;
import com.yuejun.springboot.lj.processDataExport.service.ProcessDataExportService;

import com.yuejun.springboot.lj.processDataExport.sql.ProcessDataSql;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.activation.DataHandler;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

import static com.yuejun.springboot.lj.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Service
@Slf4j
public class ProcessDataExportServiceImpl implements ProcessDataExportService {
    JDBCUtils jdbcUtils = new JDBCUtils();

    public ProcessDataDto queryProcessData(Connection conn,ProcessDataDto dto) {


            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工艺数据导出首页数据开始,参数:{}", dto);
            for (int i=0;i<dto.getProcessDataList().size();i++) {
                ProcessData data = jdbcUtils.getInstance(conn,ProcessData.class, ProcessDataSql.getCompDataSql, dto.getProcessDataList().get(i).getMomCompDrawNo(),dto.getProcessDataList().get(i).getMomPartDrawNo());
                dto.getProcessDataList().get(i).setIds(data.getIds());
                dto.getProcessDataList().get(i).setMomSeqNos(data.getMomSeqNos());
                BigDecimal count=jdbcUtils.getValue(conn, ProcessDataSql.getProcessCountSql+" AND gy.MOMCOMPONENTGID in("+ StringUtils.conversionDataForIn(data.getIds()) +")");
                dto.getProcessDataList().get(i).setMomStatus((count==null||count.compareTo(BigDecimal.ZERO)==0)?"0":"1");
            }
            return dto;
    }

//    @Override
//    public JSONObject importProcessData(MultipartBody file) {
//        JSONObject JS = new JSONObject();
//        Connection conn = null;
//
//        try {
//            conn = jdbcUtils.getConnection();
//            conn.setAutoCommit(false);
//            List<Attachment> attachments = file.getAllAttachments();
//            for (Attachment attachment : attachments) {
//                DataHandler dataHandler = attachment.getDataHandler();
//                InputStream inputStream = dataHandler.getInputStream();
//                //文件名称
//                String fileName = dataHandler.getDataSource().getName();
//                //文件类型
//                String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
//                // 处理上传的文件
//                Workbook workbook;
//                if ("xls".equals(fileType)) {
//                    workbook = new HSSFWorkbook(inputStream);
//                } else if ("xlsx".equals(fileType)) {
//                    workbook = new XSSFWorkbook(inputStream);
//                } else {
//                    throw new RuntimeException("请选择,文件后缀（xls/xlsx）文件!");
//                }
//            }
//                Map<Object, List<List<Object>>> listValuesMap = ExcelUtil.readDataFromExcels(workbook, 0);
//            ProcessDataDto dto = new ProcessDataDto();
//            dto= queryProcessData(conn,dto);
//            JS.put("data", dto);
//            JS.put("info", "查询工艺数据导出数据成功!");
//            JS.put("status", 200);
//            conn.commit();
//        } catch (SQLException e) {
//            handleException(conn, JS, e, "数据库操作失败");
//        } catch (IllegalArgumentException e) {
//            handleException(conn, JS, e, "参数校验失败");
//        } catch (Exception e) {
//            handleException(conn, JS, e, "系统异常,异常信息");
//        } finally {
//            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工艺数据导出数据结束");
//            JDBCUtils.closeResource(conn, null, null);
//        }
//        return JS;
//    }

    @Override
    public JSONObject queryProcessDataDetail(ProcessDataDto dto) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工艺数据导出明细数据开始,参数:{}", dto);
            Map<String,List<ProcessDataDetail> > returnMap = new HashMap<>();
            for (int i=0;i<dto.getProcessDataList().size();i++) {
               if(StringUtils.isNotEmpty(dto.getProcessDataList().get(i).getIds())){
                   List<String> list = Arrays.asList(dto.getProcessDataList().get(i).getIds().split(","));
                   for (int j=0;j<list.size();j++) {
                       List<ProcessDataDetail> details = jdbcUtils.getForList(conn, ProcessDataDetail.class, ProcessDataSql.getProcessDataSql, list.get(j));
                      if(details!=null&&details.size()>0)
                       returnMap.put(dto.getProcessDataList().get(i).getMomPartDrawNo()
                       +"-"
                       +dto.getProcessDataList().get(i).getMomCompDrawNo()
                       +"-"
                       +dto.getProcessDataList().get(i).getMomSeqNos().split(",")[j], details
                       );
                   }
               }else {
                   throw new RuntimeException("查询工艺数据为空!");
               }
            }
            JS.put("data", returnMap);
            JS.put("info", "查询工艺数据导出明细数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工艺数据导出明细数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

}
