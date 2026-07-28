package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.service.impl;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.svc.document.storage.entity.GspDocContent;
import com.inspur.edp.svc.document.storage.proxy.DocStorageProxyService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.PartPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.bean.QualityCertificate;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.service.QualityCertificateService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.sql.QualityCertificateSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.QualityCertificate.vo.QueryCertificateVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.core.session.CafSession;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.core.Response;
import java.io.*;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.*;

@Service
public class QualityCertificateServiceImpl implements QualityCertificateService {

    private Logger logger = LoggerFactory.getLogger(QualityCertificateServiceImpl.class);

    public JSONObject queryDataList(QueryCertificateVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        JS.put("data",null);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder queryQualityCertificateSql = QualityCertificateSql.queryQualityCertificateSql();
            if(StringUtils.isNotEmpty(queryVo.getMompartorderplanid())){
                queryQualityCertificateSql.append(" and MOMPARTORDERPLANID = '" + queryVo.getMompartorderplanid() + "'");
            }
            List<QualityCertificate> dataList = JDBCUtils.getForList(conn, QualityCertificate.class, queryQualityCertificateSql.toString());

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

    public JSONObject addQualityCertificate(QualityCertificate param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            CafSession curSession = CAFContext.current.getCurrentSession();
            WorkShop workShop = BaseUtil.getWokShopIdBySysId(conn,curSession.getSysOrgId());

            StringBuilder sql = QualityCertificateSql.addQualityCertificateSql();

            if(StringUtils.isNotEmpty(param.getMomfileid())){
                param.setMomisgeneratefile("1");
                param.setMomgenerator(curSession.getUserName());
                param.setMomgenerationdate(new Timestamp(new Date().getTime()));
            }

            JDBCUtils.update(conn,sql.toString(), UUID.randomUUID().toString(),new Timestamp(new Date().getTime()),"0","0",curSession.getUserName(),new Timestamp(new Date().getTime())
                    ,workShop.getMOMWORKSHOPLD(),param.getMompartorderplanid(),param.getMomprojectname(),param.getMomjobnumber(),param.getMompartdrawingno(),param.getMompartdrawingname(),param.getMomcomponentdrawingno()
                    ,param.getMomitem(),param.getMomisgeneratefile(),param.getMomgenerator(),param.getMomgenerationdate(),param.getMomfileid(),param.getMomfinaluser(),param.getMomorderingunit(),param.getMomserialnumber());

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

    public JSONObject updateQualityCertificate(QualityCertificate param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = QualityCertificateSql.updateQualityCertificateSql();
            JDBCUtils.update(conn,sql.toString(), param.getMomisgeneratefile(),param.getMomgenerator(),new Timestamp(new Date().getTime())
                    ,param.getMomfileid(),param.getId());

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

    public JSONObject queryPartPlanList(QueryCertificateVo param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            StringBuilder sql = new StringBuilder("select DISTINCT max(dor.id) as dispatchorderid,sc.ID,sc.MOMPROJECTNAME,sc.MOMJOBNUMBER,sc.MOMPARTSDRAWINGNUMBER,sc.MOMPARTSDRAWINGNAME,sc.MOMPROJECTPLAN from DGMOMPTDGMOMGLCLFSCGL sc " +
                    " LEFT JOIN DGMOMPTDISPATCHORDER dor on sc.id = dor.PARTORDERPLANID and dor.HASDELETED = '0'   where sc.HASDELETED = '0' ");
            StringBuilder queryCountSql = new StringBuilder(" select count(1) from DGMOMPTDGMOMGLCLFSCGL sc where sc.HASDELETED = '0'");
            if (StringUtils.isNotEmpty(param.getMomjobnumber())) {
                sql.append(" and UPPER(sc.MOMJOBNUMBER) like UPPER('%" + param.getMomjobnumber() + "%')");
                queryCountSql.append(" and UPPER(sc.MOMJOBNUMBER) like UPPER('%" + param.getMomjobnumber() + "%')");
            }
            if (StringUtils.isNotEmpty(param.getMompartsdrawingnumber())) {
                sql.append(" and UPPER(sc.MOMPARTSDRAWINGNUMBER) like UPPER('%" + param.getMompartsdrawingnumber() + "%')");
                queryCountSql.append(" and UPPER(sc.MOMPARTSDRAWINGNUMBER) like UPPER('%" + param.getMompartsdrawingnumber() + "%')");
            }
            if (StringUtils.isNotEmpty(param.getMomprojectplan())) {
                sql.append(" and UPPER(sc.MOMPROJECTPLAN) like UPPER('%" + param.getMomprojectplan() + "%')");
                queryCountSql.append(" and UPPER(sc.MOMPROJECTPLAN) like UPPER('%" + param.getMomprojectplan() + "%')");
            }
            sql.append(" GROUP BY sc.id,sc.MOMPROJECTNAME,sc.MOMJOBNUMBER,sc.MOMPARTSDRAWINGNUMBER,sc.MOMPARTSDRAWINGNAME,sc.MOMPROJECTPLAN  order by MOMPROJECTPLAN asc ");

            List<PartPlan> dataList = JDBCUtils.getForList(conn,PartPlan.class, StringUtils.getPageSqlByOracle(
                    sql.toString(), param.getLimitlength(), param.getStartpage()).toString());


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
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    DocStorageProxyService docStorageService = SpringBeanUtils.getBean(DocStorageProxyService.class);

    public ResponseEntity<String> mergeFile(QueryCertificateVo param, HttpServletResponse response) {

        PDDocument mergedDoc = new PDDocument();
        List<PDDocument> srcDocs = new ArrayList<>(); // 存储所有打开的源文档
        try{

            Connection conn = null;
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //根据部件id查询项目信息
            StringBuilder queryQualityCertificateSql = QualityCertificateSql.queryQualityCertificateSql();
            queryQualityCertificateSql.append(" and MOMPARTORDERPLANID = '" + param.getMompartorderplanid() + "'");
            List<QualityCertificate> fileList = JDBCUtils.getForList(conn,QualityCertificate.class,queryQualityCertificateSql.toString());

            for(QualityCertificate certificate:fileList){
                GspDocContent docContent = docStorageService.getDocContent(certificate.getMomfileid(), "mom-attachments");
                if (docContent == null || docContent.getFileContent() == null || StringUtils.isBlank(docContent.getFileName())) {
                    throw new RuntimeException("未找到文件!");
                }
                byte[] fileContent = docContent.getFileContent();
//                try (PDDocument srcDoc = PDDocument.load(new ByteArrayInputStream(fileContent))) {
//                    for (PDPage page : srcDoc.getPages()) {
//                        mergedDoc.importPage(page);
//                    }
//                    // 3. 转换为 Base64
//                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
//                    mergedDoc.save(outputStream);
//                }
                PDDocument srcDoc = PDDocument.load(new ByteArrayInputStream(fileContent));
                srcDocs.add(srcDoc); // 防止被 GC 回收
            }
            // 2. 合并页面（此时原文档仍处于打开状态）
            for (PDDocument srcDoc : srcDocs) {
                for (PDPage page : srcDoc.getPages()) {
                    mergedDoc.importPage(page);
                }
            }

            // 3. 转换为 Base64
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            mergedDoc.save(outputStream);
            String base64Pdf = Base64.getEncoder().encodeToString(outputStream.toByteArray());

            // 4. 返回 Base64 字符串
            return ResponseEntity.ok(base64Pdf);
        } catch (Exception e) {
            throw new RuntimeException("合并预览失败: " + e.getMessage(), e);
        }finally {
            try{
                mergedDoc.close();
            }catch (Exception e){
                e.printStackTrace();
            }

        }
}


//    public ResponseEntity<String> mergeFile(QueryCertificateVo param, HttpServletResponse response){
//        JSONObject JS = new JSONObject();
//        JS.put("info", "操作成功!");
//        JS.put("status", 200);
////        PDDocument mergedDoc = new PDDocument();
//        // 设置响应头（强制下载）
//        HttpHeaders headers = new HttpHeaders();
////        byte[] mergedPdfBytes = new byte[0];
//        String base64Pdf = "";
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//
//            //根据部件id查询项目信息
//            StringBuilder queryQualityCertificateSql = QualityCertificateSql.queryQualityCertificateSql();
//            queryQualityCertificateSql.append(" and MOMPARTORDERPLANID = '" + param.getMompartorderplanid() + "'");
//            List<QualityCertificate> fileList = JDBCUtils.getForList(conn,QualityCertificate.class,queryQualityCertificateSql.toString());
//
//            try (PDDocument mergedDoc = new PDDocument()) {
//                for(QualityCertificate certificate:fileList){
//                    GspDocContent docContent = docStorageService.getDocContent(certificate.getMomfileid(), "mom-attachments");
//                    if (docContent == null || docContent.getFileContent() == null || StringUtils.isBlank(docContent.getFileName())) {
//                        throw new RuntimeException("未找到文件!");
//                    }
//                    byte[] fileContent = docContent.getFileContent();
//                    try (PDDocument srcDoc = PDDocument.load(new ByteArrayInputStream(fileContent))) {
//                        for (PDPage page : srcDoc.getPages()) {
//                            mergedDoc.addPage(page);
//                        }
//                    }
//                }
//                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();;
//                mergedDoc.save(outputStream);
////            mergedPdfBytes = outputStream.toByteArray();
//
//                base64Pdf = Base64.getEncoder().encodeToString(outputStream.toByteArray());
//
//            }
//
////            headers.setContentType(MediaType.TEXT_PLAIN);
////            headers.setContentDispositionFormData("attachment", "merged.pdf");
////            headers.setContentLength(mergedPdfBytes.length);
//
////                Response.ResponseBuilder responseBuilder = Response.ok(PDDocument.load(mergedDoc.));
////                docStorageService.uploadDoc(docStorageService.getm)
//            conn.commit();
//
//        } catch (RuntimeException e) {
//            JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 500);
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//        } catch (Exception e) {
//            JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 500);
//            JS.put("status", 500);
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//        } finally {
//            try {
//                // 关闭文档（重要！释放资源）
////                mergedDoc.close();
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//            // 通常不关闭 outputStream，由调用者管理
//            JDBCUtils.closeResource(conn, null, null);
//        }
////        return JS;
//        return ResponseEntity.ok()
//                .contentType(MediaType.TEXT_PLAIN)
//                .body(base64Pdf);
//    }

    public JSONObject confirmMergeFile(PartPlan param) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String sql = "update DGMOMPTDGMOMGLCLFSCGL set ISGENERATEFILE = ? ,QUALITYCERTIFICATEID = ? where ID = ? ";
            JDBCUtils.update(conn,sql,"1",param.getQualitycertificateid(),param.getId());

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
            JS.put("status", 500);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    public JSONObject addQualityCertificateApproval(QualityCertificate param, HttpServletRequest request) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //新增报检撤回审批表数据
            param.setId(UUID.randomUUID().toString());
            //插入报检撤回审批数据
            int updataCount = JDBCUtils.update(conn, QualityCertificateSql.addQualityCertificateApprovalSql().toString(), param.getId(), new Timestamp(new Date().getTime()),  param.getMompartorderplanid()
                    , param.getMomprojectname(), param.getMomjobnumber(),param.getMompartdrawingno(),param.getMompartdrawingname(),param.getQualitycertificateid());
            if (updataCount == 0) {
                JS.put("status", 500);
                JS.put("info", "新增质量证明书审批数据失败!");
                throw new RuntimeException("新增质量证明书审批失败!");
            }
            conn.commit();
            //调用提交审批接口
            Map<String, Object> map = new HashMap<>();
            map.put("bizDefKey", "554d9e68-4b84-455a-bac1-e57ebef1942c");
            map.put("dataId", param.getId());
            submitForApproval(JSONUtils.map2Json(map), request);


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

    /**
     * 派工单变更日志
     *
     * @param
     * @throws UnsupportedEncodingException
     */
    public String submitForApproval(String info, HttpServletRequest request) throws Exception {
        System.out.println(info);
        request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String caf_web_session = "";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("caf_web_session".equals(cookie.getName())) {
                    caf_web_session = cookie.getValue();
                }
                // 获取 Cookie 的名称和值
                String name = cookie.getName();
                String value = cookie.getValue();
                System.out.println("<p>名称: " + name + ", 值: " + value + "</p>");
            }
        }

        String url = "http://" + IpConfig.getRealIp() + ":5200/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/startProcess";
//        String url = "http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/startProcess";
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("Accept-Language", "zh-CHS")
                .header("Connection", "keep-alive")
                .header("Accept-Encoding", "gzip,deflate,br")
                .header("Accept", "*/*")
                .header("Cookie", "caf_web_session=" + caf_web_session)
                .body(info)
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        System.out.println("审批提交结果===" + data);
        logger.error("审批提交结果===" + data);
        String code = data.getString("code");
        return code;
    }
}
