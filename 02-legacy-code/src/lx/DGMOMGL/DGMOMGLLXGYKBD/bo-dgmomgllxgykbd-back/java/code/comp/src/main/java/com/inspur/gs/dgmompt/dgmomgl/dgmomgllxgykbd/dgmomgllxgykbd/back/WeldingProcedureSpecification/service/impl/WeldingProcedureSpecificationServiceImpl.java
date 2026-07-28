package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.service.impl;

import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.bean.WeldingProcedureSpecification;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.bean.WeldingProcedureSpecificationDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.service.WeldingProcedureSpecificationService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.sql.WeldingProcedureSpecificationSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo.WeldingParamsReqVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo.WeldingParamsRespVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo.WeldingProcedureSpecificationVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo.WpsVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.activation.DataHandler;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WeldingProcedureSpecificationServiceImpl implements WeldingProcedureSpecificationService {

    public JSONObject dataImport(MultipartBody multipartBody) {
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
                ;
                Map<Object, List<List<Object>>> listValuesMap = ExcelUtil.readDataFromExcels(workbook, 1);
                analyseData(conn, listValuesMap,curSession,workShop);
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

    private void analyseData(Connection conn, Map<Object, List<List<Object>>> listValuesMap,CafSession curSession,WorkShop workShop) throws Exception {

        List<List<Object>> dataList = listValuesMap.get(0);
//        dataList = dataList.stream().filter(vo -> vo.size() == 27 ).collect(Collectors.toList());
        int index = 2;
        for(List<Object> data:dataList){
            if(StringUtil.isNotEmpty(data) && data.size() < 20){
                throw new RuntimeException("第" + index + "行数据请填写完整!");
            }
            index++;
        }

        Map<String, List<List<Object>>> dataMap = dataList.stream()
                .collect(Collectors.groupingBy(innerList -> innerList.get(0) + "-" + innerList.get(1)));

        List<WeldingProcedureSpecification> wpsList = new ArrayList<>();
        List<WeldingProcedureSpecificationDetail> detailList = new ArrayList<>();
        for (String key : dataMap.keySet()) {
            List<List<Object>> wpsData = dataMap.get(key);
            int i = 0;
            String  id = UUID.randomUUID().toString();
            for (List<Object> columnValue : wpsData) {
                System.out.println(columnValue.size());
                if(StringUtil.isEmpty(columnValue)){
                    break;
                }
                if(StringUtil.isEmpty(columnValue.get(0))){
                    break;
                }
                if(StringUtil.isEmpty(columnValue.get(2))){
                    break;
                }
                WeldingProcedureSpecification wps = new WeldingProcedureSpecification();
                if(i == 0){

                    //查询当前WPS号及版本号数据是否存在
                    StringBuilder queryWpsSql = WeldingProcedureSpecificationSql.queryWpsSql();
                    queryWpsSql.append(" and WPSNUMBER = '" + (String) columnValue.get(0) + "'");
                    queryWpsSql.append(" and VERSIONNUMBER = '" + (String) columnValue.get(1) + "'");
                    WeldingProcedureSpecification result = JDBCUtils.getInstance(conn,WeldingProcedureSpecification.class,queryWpsSql.toString());
                    if(StringUtil.isEmpty(result)){
                        wps = new WeldingProcedureSpecification();
                        wps.setId(id);
                        wps.setWpsnumber((String) columnValue.get(0));
                        wps.setVersionnumber((String) columnValue.get(1));

                        wpsList.add(wps);
                    }else{
                        id = result.getId();
                        //删除原先明细
                        StringBuilder deleteWpsDetailSql = WeldingProcedureSpecificationSql.deleteWpsDetailSql();
                        deleteWpsDetailSql.append(" where PARENTID  = '" + id + "'");
                        JDBCUtils.update(conn,deleteWpsDetailSql.toString());

                        //更新主表的更新人和更新时间
                        StringBuilder updateWpsSql = WeldingProcedureSpecificationSql.updateWpsSql();
                        JDBCUtils.update(conn,updateWpsSql.toString(),new Timestamp(new Date().getTime()),curSession.getUserName(),id);
                    }
                }

                WeldingProcedureSpecificationDetail wpsDetail = new WeldingProcedureSpecificationDetail();
                wpsDetail.setId(UUID.randomUUID().toString());
                wpsDetail.setParentid(id);
                wpsDetail.setMinyltemperaturerequirement((String) columnValue.get(2));
                wpsDetail.setMaxyltemperature((String) columnValue.get(3));
                wpsDetail.setMaxcjtemperature((String) columnValue.get(4));
                wpsDetail.setBasemetalthickness((String) columnValue.get(5));
                wpsDetail.setMaxhrtemperature((String) columnValue.get(6));
                wpsDetail.setMaxhrtime((String) columnValue.get(7));
                wpsDetail.setProtectivegas((String) columnValue.get(8));
                wpsDetail.setMaxgasflowrate((String) columnValue.get(9));
                wpsDetail.setWeldlayer((String) columnValue.get(10));
                wpsDetail.setWeldingmethod((String) columnValue.get(11));
                wpsDetail.setWeldingfillermetaltype((String) columnValue.get(12));
                wpsDetail.setFluxesfillermetaltype((String) columnValue.get(13));
                wpsDetail.setFillermetaldiameter((String) columnValue.get(14));
                wpsDetail.setCurrentpolarity((String) columnValue.get(15));
                wpsDetail.setMaxcurrent((String) columnValue.get(16));
                wpsDetail.setMaxvoltage((String) columnValue.get(17));
                wpsDetail.setMaxweldingspeed((String) columnValue.get(18));
                wpsDetail.setMaxlineenergy((String) columnValue.get(19));

                detailList.add(wpsDetail);
                i++;

            }
        }
        //插入数据
        getInsertWpsData(conn,wpsList,detailList,curSession,workShop);
    }

    private void getInsertWpsData(Connection conn,List<WeldingProcedureSpecification> wpsList, List<WeldingProcedureSpecificationDetail> detailList,
                                  CafSession curSession,WorkShop workShop) throws Exception {

        PreparedStatement ps = null;
        ps = conn.prepareStatement(WeldingProcedureSpecificationSql.addWpsSql().toString());
        for (WeldingProcedureSpecification insert : wpsList) {
            ps.setObject(1, insert.getId());
            ps.setObject(2, new Timestamp(new Date().getTime()));
            ps.setObject(3, "0");
            ps.setObject(4, "0");
            ps.setObject(5, curSession.getUserName());
            ps.setObject(6, new Timestamp(new Date().getTime()));
            ps.setObject(7, workShop.getMOMWORKSHOPLD());
            ps.setObject(8, insert.getWpsnumber());
            ps.setObject(9, insert.getVersionnumber());

            ps.addBatch();
        }
        ps.executeBatch();

        ps = conn.prepareStatement(WeldingProcedureSpecificationSql.addWpsDetailSql().toString());
        for (WeldingProcedureSpecificationDetail insert : detailList) {
            ps.setObject(1, insert.getId());
            ps.setObject(2, insert.getParentid());
            ps.setObject(3, "0");
            ps.setObject(4, "0");
            ps.setObject(5, curSession.getUserName());
            ps.setObject(6, new Timestamp(new Date().getTime()));
            ps.setObject(7, workShop.getMOMWORKSHOPLD());
            ps.setObject(8, insert.getMinyltemperaturerequirement());
            ps.setObject(9, insert.getMinyltemperature());
            ps.setObject(10, insert.getMaxcjtemperature());
            ps.setObject(11, insert.getBasemetalthickness());
            ps.setObject(12, insert.getMinhrtemperature());
            ps.setObject(13, insert.getMaxhrtemperature());
            ps.setObject(14, insert.getMinhrtime());
            ps.setObject(15, insert.getMaxhrtime());
            ps.setObject(16, insert.getProtectivegas());
            ps.setObject(17, insert.getMingasflowrate());
            ps.setObject(18, insert.getMaxgasflowrate());
            ps.setObject(19, insert.getWeldlayer());
            ps.setObject(20, insert.getWeldingmethod());
            ps.setObject(21, insert.getWeldingfillermetaltype());
            ps.setObject(22, insert.getFluxesfillermetaltype());
            ps.setObject(23, insert.getFillermetaldiameter());
            ps.setObject(24, insert.getCurrentpolarity());
            ps.setObject(25, insert.getMincurrent());
            ps.setObject(26, insert.getMaxcurrent());
            ps.setObject(27, insert.getMinvoltage());
            ps.setObject(28, insert.getMaxvoltage());
            ps.setObject(29, insert.getMinweldingspeed());
            ps.setObject(30, insert.getMaxweldingspeed());
            ps.setObject(31, insert.getMinlineenergy());
            ps.setObject(32, insert.getMaxlineenergy());
            ps.setObject(33, insert.getMaxyltemperature());

            ps.addBatch();
        }
        ps.executeBatch();
    }

    public JSONObject queryDataList(WeldingProcedureSpecificationVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryWpsSql = WeldingProcedureSpecificationSql.queryWpsSql();
            StringBuilder queryCountSql = WeldingProcedureSpecificationSql.queryCountSql();
            if(StringUtils.isNotEmpty(queryVo.getWpsnumber())){
                queryWpsSql.append(" and WPSNUMBER like '%" + queryVo.getWpsnumber() + "%'");
                queryCountSql.append(" and WPSNUMBER like '%" + queryVo.getWpsnumber() + "%'");
            }
            queryWpsSql.append(" order by WPSNUMBER,VERSIONNUMBER ");
            List<WeldingProcedureSpecification> dataList = JDBCUtils.getForList(conn,WeldingProcedureSpecification.class, StringUtils.getPageSqlByOracle(
                    queryWpsSql.toString(), queryVo.getLimitlength(), queryVo.getStartpage()).toString());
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

    public JSONObject queryDetailList(WeldingProcedureSpecificationVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryWpsDetailSql = WeldingProcedureSpecificationSql.queryWpsDetailSql();
            queryWpsDetailSql.append(" and PARENTID = '" + queryVo.getId() + "'");

            List<WeldingProcedureSpecificationDetail> dataList = JDBCUtils.getForList(conn,WeldingProcedureSpecificationDetail.class, queryWpsDetailSql.toString());
            JS.put("data", dataList);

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

    public JSONObject dataExport(WeldingProcedureSpecificationVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryWpsDetailSql = WeldingProcedureSpecificationSql.queryDataSql();
            if(StringUtil.isNotEmpty(queryVo.getIds())){
                queryWpsDetailSql.append(" and PARENTID IN (" + StringUtil.conversionDataForIn(queryVo.getIds()) + ")");
            }
            if(StringUtils.isNotEmpty(queryVo.getWpsnumber())){
                queryWpsDetailSql.append(" and w.WPSNUMBER like '%" + queryVo.getWpsnumber() + "%'");
            }
            List<WeldingProcedureSpecificationDetail> dataList = JDBCUtils.getForList(conn, WeldingProcedureSpecificationDetail.class, queryWpsDetailSql.toString());

            JS.put("data", dataList);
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

    @Override
    public void dataExport2(String ids, HttpServletResponse response) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryWpsDetailSql = WeldingProcedureSpecificationSql.queryDataSql();
            queryWpsDetailSql.append(" and PARENTID IN (" + StringUtil.conversionDataForIn(ids) + ")");

            List<WeldingProcedureSpecificationDetail> dataList = JDBCUtils.getForList(conn, WeldingProcedureSpecificationDetail.class, queryWpsDetailSql.toString());

            //            response = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getResponse();
//
//            // 设置响应头
//            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//            response.setCharacterEncoding("utf-8");
//            String fileName = URLEncoder.encode("焊接工艺规程（WPS）.xlsx", "UTF-8").replaceAll("\\+", "%20");
////            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName);
//            response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");
//            System.out.println("导出信息===" + JSONUtil.toJsonStr(dataList));
//
//            // 写入数据到响应输出流
//            EasyExcel.write(response.getOutputStream(), WpsVo.class).sheet("焊接工艺规程（WPS）").doWrite(dataList);
//
//            // 设置响应头（自动处理文件名编码）
//            IgixHttpUtils.setExcelResponse(
//                    response,
//                    "焊接工艺规程（WPS）.xlsx", // 文件名
//                    true // 自动关闭流
//            );
//
//            // 使用EasyExcel写入数据
//            ExcelWriter excelWriter = IgixHttpUtils.getExcelWriter(
//                    response.getOutputStream(),
//                    WpsVo.class // 数据模型类
//            );
//
//            excelWriter.write(dataList, EasyExcel.writerSheet("焊接工艺规程（WPS）").build());
//            excelWriter.finish();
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
//        return JS;
    }

    public JSONObject addFile(WeldingProcedureSpecification param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder addFileSql = WeldingProcedureSpecificationSql.addFileSql();
            JDBCUtils.update(conn,addFileSql.toString(),param.getFileid(),param.getId());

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

    public JSONObject deleteFile(WeldingProcedureSpecification param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder deleteFileSql = WeldingProcedureSpecificationSql.deleteFileSql();
            JDBCUtils.update(conn,deleteFileSql.toString(),param.getId());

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

    public JSONObject deleteWps(WeldingProcedureSpecificationVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder deleteWpsSql = WeldingProcedureSpecificationSql.deleteWpsSql();
            deleteWpsSql.append(" where ID in (" + StringUtil.conversionDataForIn(queryVo.getIds()) + ")");
            JDBCUtils.update(conn,deleteWpsSql.toString());

            StringBuilder deleteWpsDetailSql = WeldingProcedureSpecificationSql.deleteWpsDetailSql();
            deleteWpsDetailSql.append(" where PARENTID in (" + StringUtil.conversionDataForIn(queryVo.getIds()) + ")");
            JDBCUtils.update(conn,deleteWpsDetailSql.toString());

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

    public JSONObject queryWeldingInfo(WeldingProcedureSpecificationVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryWpsDetailSql = WeldingProcedureSpecificationSql.queryWeldingInfoSql();
            queryWpsDetailSql.append(" and w.wpsnumber = '" + queryVo.getWpsnumber() + "'");

            List<WeldingProcedureSpecificationDetail> dataList = JDBCUtils.getForList(conn,WeldingProcedureSpecificationDetail.class, queryWpsDetailSql.toString());
            JS.put("data", dataList);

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

    public JSONObject queryWeldingParams(WeldingParamsReqVo req) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data", null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder querySql = WeldingProcedureSpecificationSql.queryWeldingParamsSql();

            if (StringUtils.isNotEmpty(req.getWpsnumber())) {
                querySql.append(" AND D.WPSNUMBER = '").append(req.getWpsnumber()).append("'");
            }
            if (StringUtils.isNotEmpty(req.getWeldingfillermetaltype())) {
                querySql.append(" AND Z.WELDINGFILLERMETALTYPE = '").append(req.getWeldingfillermetaltype()).append("'");
            }
            if (StringUtils.isNotEmpty(req.getFillermetaldiameter())) {
                querySql.append(" AND Z.FILLERMETALDIAMETER = '").append(req.getFillermetaldiameter()).append("'");
            }

            List<WeldingParamsRespVo> dataList = JDBCUtils.getForList(conn, WeldingParamsRespVo.class, querySql.toString());
            JS.put("data", dataList);

            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
            e.printStackTrace();
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
}
