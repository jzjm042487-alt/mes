package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.service.impl;




import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity.ProcessData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity.ProcessDataDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity.dto.ProcessDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.service.ProcessDataExportService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.sql.ProcessDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.ExcelUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


import lombok.extern.slf4j.Slf4j;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;


import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import javax.activation.DataHandler;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;


/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Service
@Slf4j
public class ProcessDataExportServiceImpl implements ProcessDataExportService {
    JDBCUtils jdbcUtils = new JDBCUtils();

    public ProcessDataDto queryProcessData(Connection conn, ProcessDataDto dto) {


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

    @Override
    public JSONObject importProcessData(MultipartBody file) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            ProcessDataDto dto = getProcessDataDto(file);
            dto= queryProcessData(conn,dto);
            JS.put("data", dto);
            JS.put("info", "查询工艺数据导出数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工艺数据导出数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @NotNull
    private ProcessDataDto getProcessDataDto(MultipartBody file) throws IOException {
        ProcessDataDto dto = new ProcessDataDto();
        List<ProcessData> processDataList = new ArrayList<>();
        List<Attachment> attachments = file.getAllAttachments();
        for (Attachment attachment : attachments) {
            DataHandler dataHandler = attachment.getDataHandler();
            InputStream inputStream = dataHandler.getInputStream();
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

            Map<Object, List<List<Object>>> listValuesMap = ExcelUtil.readDataFromExcels(workbook, 0);
            if (StringUtil.isEmpty(listValuesMap) || listValuesMap.size() > 1) {
                throw new RuntimeException("上传的文件sheet页不能大于1个");
            }
            List<List<Object>> list= listValuesMap.get(0);
            int i=0;
            for (List<Object> columnValue : list) {
                if(i>0) {
                    if (StringUtil.isEmpty(columnValue.get(0)))
                        throw new RuntimeException("第" + (i + 1) + "行,部件图号为空");
                    if (StringUtil.isEmpty(columnValue.get(1)))
                        throw new RuntimeException("第" + (i + 1) + "行,零件图号为空");
                    ProcessData data = new ProcessData();
                    data.setMomPartDrawNo(columnValue.get(0).toString());
                    data.setMomCompDrawNo(columnValue.get(1).toString());
                    processDataList.add(data);
                }
                    i++;
            }
        }
        dto.setProcessDataList(processDataList);
        return dto;
    }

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
