package com.yuejun.springboot.wjjk.productcatalog;

import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.PageUtil;
import cn.hutool.core.util.StrUtil;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.wjjk.productcatalog.dao.*;
import com.yuejun.springboot.wjjk.util.WJUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import cn.hutool.http.HttpRequest;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@Service
public class ProductCatalogServiceImpl {

    private static final Logger log = LoggerFactory.getLogger(ProductCatalogServiceImpl.class);

    public AjaxResult queryRawmaterialcatalog() {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String query = "SELECT  ITEMNO, ITEMNAME, ITEMTYPE, MRL, LENGTH, EXTERNALDIAMETER, THICKNESS, WEIGHT, JOBNUM, PARTDRAWNUM, DRAWINGNUM, FLAGPROCESSED, REMARK FROM RAWMATERIALCATALOG WHERE  ISPULL IS NULL  OR ISPULL ='0'";
            List<RawMaterialCatalog> rawMaterialCatalogList = JDBCUtils.getForLists(conn, RawMaterialCatalog.class, query, new Object[0]);
            List<RawMaterialCatalogDao> list = new ArrayList();
            Iterator var6 = rawMaterialCatalogList.iterator();

            while(var6.hasNext()) {
                RawMaterialCatalog rawMaterialCatalog = (RawMaterialCatalog)var6.next();
                RawMaterialCatalogDao dao = new RawMaterialCatalogDao();
                dao.setItemNo(rawMaterialCatalog.getID());
                dao.setBillSource(rawMaterialCatalog.getBILLSOURCE());
                dao.setItemName(rawMaterialCatalog.getITEMNAME());
                dao.setItemType(rawMaterialCatalog.getITEMTYPE());
                dao.setExternalDiameter(rawMaterialCatalog.getEXTERNALDIAMETER());
                dao.setJobNum(rawMaterialCatalog.getJOBNUM());
                dao.setPartdrawNum(rawMaterialCatalog.getPARTDRAWNUM());
                dao.setDrawingNum(rawMaterialCatalog.getDRAWINGNUM());
                dao.setFlagProcessed(rawMaterialCatalog.getFLAGPROCESSED());
                dao.setMrl(rawMaterialCatalog.getMRL());
                dao.setLength(rawMaterialCatalog.getLENGTH());
                dao.setThickness(rawMaterialCatalog.getTHICKNESS());
                dao.setWeight(rawMaterialCatalog.getWEIGHT());
                dao.setRemark(rawMaterialCatalog.getREMARK());
                list.add(dao);
            }

            js.put("RAWMATERIALCATALOG", list);
            conn.commit();
            log.info("查询原材料目录:{}", query);
            AjaxResult var15 = AjaxResult.success("查询原材料目录成功", js);
            return var15;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("查询原材料目录失败", var12.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryProductCatalog(QueryProductCatalogDao productCatalogDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer total = 0;
            StringBuilder queryProductCatalog = this.queryProductCatalogSql(productCatalogDao);
            log.info("查询产品目录:{}", queryProductCatalog);
            List<ProductCatalogDao> productCatalogDaoList = JDBCUtils.getForLists(conn, ProductCatalogDao.class, queryProductCatalog.toString(), new Object[0]);
            PageUtil.setFirstPageNo(1);
            List<ProductCatalogDao> page = ListUtil.page(productCatalogDao.getPageNumber(), productCatalogDao.getPageSize(), productCatalogDaoList);
            total = ObjectUtil.isEmpty(productCatalogDaoList) ? 0 : productCatalogDaoList.size();
            js.put("productCatalogDao", page);
            js.put("total", total);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("查询产品目录成功", js);
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var5 = AjaxResult.error("查询产品目录失败", var12.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult saveProductCatalog(ProductCatalogDao productCatalogDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (ObjectUtil.isNotEmpty(productCatalogDao)) {
                String id = "" + UUID.randomUUID();
                if (StrUtil.isNotEmpty(productCatalogDao.getID())) {
                    id = productCatalogDao.getID();
                    String delete = "DELETE FROM RAWMATERIALCATALOG WHERE ID='" + productCatalogDao.getID() + "'";
                    log.info("修改产品目录:{}", delete);
                    WJUtils.handleExceptions(JDBCUtils.update(conn, delete, new Object[0]), "修改产品目录");
                }

                this.insertProductCatalogSql(productCatalogDao, id, conn);
            }

            conn.commit();
            AjaxResult var10 = AjaxResult.success("保存产品目录成功");
            return var10;
        } catch (Exception var8) {
            JDBCUtils.dataRollback(conn);
            var8.printStackTrace();
            var4 = AjaxResult.error("保存产品目录失败", var8.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult deleteProductCatalog(String id) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (ObjectUtil.isNotEmpty(id)) {
                String delete = "DELETE FROM RAWMATERIALCATALOG WHERE ID='" + id + "'";
                log.info("删除产品目录:{}", delete);
                WJUtils.handleExceptions(JDBCUtils.update(conn, delete, new Object[0]), "删除产品目录");
            }

            conn.commit();
            AjaxResult var10 = AjaxResult.success("删除产品目录成功");
            return var10;
        } catch (Exception var8) {
            JDBCUtils.dataRollback(conn);
            var8.printStackTrace();
            var4 = AjaxResult.error("删除产品目录失败", var8.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult insertProductCatalogData() {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String queryLjfpdd = this.queryLjfpddDataSql();
            List<InsertProductCatalogDao> productCatalogList = JDBCUtils.getForLists(conn, InsertProductCatalogDao.class, queryLjfpdd, new Object[0]);
            Iterator var5 = productCatalogList.iterator();

            while(var5.hasNext()) {
                InsertProductCatalogDao productCatalog = (InsertProductCatalogDao)var5.next();
                this.insertProductCatalogSql(productCatalog, conn);
                this.updateLjfpddztSql(productCatalog, conn);
            }

            conn.commit();
            AjaxResult var13 = AjaxResult.success("插入产品目录数据成功", js);
            return var13;
        } catch (Exception var10) {
            JDBCUtils.dataRollback(conn);
            var10.printStackTrace();
            var4 = AjaxResult.error("插入产品目录数据失败", var10.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult dataPush() {
        Connection conn = null;

        AjaxResult var6;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String token = "";
            JSONObject jsonBody = new JSONObject();
            JSONObject loginInfo = this.getLoginInfo(jsonBody);
            String code = loginInfo.getString("code");
            if ("200".equals(code)) {
                token = loginInfo.getString("token");
                if (token != null) {
                    List<RawMaterialCatalogDao> list = this.queryAndUpdateRawMaterialCatalog(conn);
                    String jsonData = JSON.toJSONString(list);
                    JSONObject pullInfo = this.getPullInfo(token, jsonData);
                    String pullInfoCode = pullInfo.getString("code");
                    if ("200".equals(pullInfoCode)) {
                        conn.commit();
                        AjaxResult var10 = AjaxResult.success("同步成功!");
                        return var10;
                    }

                    throw new Exception(pullInfo.getString("msg"));
                }

                var6 = AjaxResult.error("获取Token为空!");
                return var6;
            }

            var6 = AjaxResult.error("登录认证失败!");
        } catch (Exception var14) {
            JDBCUtils.dataRollback(conn);
            var14.printStackTrace();
            AjaxResult var3 = AjaxResult.error("同步失败!", var14.getMessage());
            return var3;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var6;
    }

    private JSONObject getPullInfo(String token, String jsonData) {
        String str2 = ((HttpRequest)((HttpRequest)((HttpRequest)HttpRequest.post("http://10.81.132.3:9292/com.dec.mfg.asw.dai_102.item").header("ClientId", "com.dec.mfg.asw")).header("OperationCode", "com.dec.mfg.asw.dai_102.item")).header("Authorization", "Bearer " + token)).body(jsonData).execute().body();
        return JSON.parseObject(str2);
    }

    private @NotNull List<RawMaterialCatalogDao> queryAndUpdateRawMaterialCatalog(Connection conn) {
        String query = "SELECT ID, ITEMNO, ITEMNAME, ITEMTYPE, MRL, LENGTH, EXTERNALDIAMETER, THICKNESS, WEIGHT, JOBNUM, PARTDRAWNUM, DRAWINGNUM, FLAGPROCESSED, REMARK FROM RAWMATERIALCATALOG WHERE  ISPULL IS NULL  OR ISPULL ='0'";
        List<RawMaterialCatalog> rawMaterialCatalogList = JDBCUtils.getForLists(conn, RawMaterialCatalog.class, query, new Object[0]);
        List<RawMaterialCatalogDao> list = new ArrayList();
        if (ObjectUtil.isNotEmpty(rawMaterialCatalogList)) {
            Iterator var5 = rawMaterialCatalogList.iterator();

            while(var5.hasNext()) {
                RawMaterialCatalog rawMaterialCatalog = (RawMaterialCatalog)var5.next();
                RawMaterialCatalogDao dao = new RawMaterialCatalogDao();
                dao.setItemNo(rawMaterialCatalog.getID());
                dao.setBillSource(rawMaterialCatalog.getBILLSOURCE());
                dao.setItemName(rawMaterialCatalog.getITEMNAME());
                dao.setItemType(rawMaterialCatalog.getITEMTYPE());
                dao.setExternalDiameter(rawMaterialCatalog.getEXTERNALDIAMETER());
                dao.setJobNum(rawMaterialCatalog.getJOBNUM());
                dao.setPartdrawNum(rawMaterialCatalog.getPARTDRAWNUM());
                dao.setDrawingNum(rawMaterialCatalog.getDRAWINGNUM());
                dao.setFlagProcessed(rawMaterialCatalog.getFLAGPROCESSED());
                dao.setMrl(rawMaterialCatalog.getMRL());
                dao.setLength(rawMaterialCatalog.getLENGTH());
                dao.setThickness(rawMaterialCatalog.getTHICKNESS());
                dao.setWeight(rawMaterialCatalog.getWEIGHT());
                dao.setRemark(rawMaterialCatalog.getREMARK());
                list.add(dao);
                String update = "UPDATE  RAWMATERIALCATALOG  SET ISPULL='1'  WHERE ID='" + rawMaterialCatalog.getID() + "'";
                WJUtils.handleExceptions(JDBCUtils.update(conn, update, new Object[0]), "推送数据状态修改失败");
            }
        }

        return list;
    }

    private JSONObject getLoginInfo(JSONObject jsonBody) {
        jsonBody.put("username", "test");
        jsonBody.put("password", "test123");
        String url = "http://10.81.132.3:9292/com.dec.mfg.asw.dai_102.login";
        String str = ((HttpRequest)((HttpRequest)HttpRequest.post(url).header("ClientId", "com.dec.mfg.asw")).header("OperationCode", "com.dec.mfg.asw.dai_102.login")).body(jsonBody.toString()).execute().body();
        return JSON.parseObject(str);
    }

    private StringBuilder queryProductCatalogSql(QueryProductCatalogDao productCatalogDao) {
        String query = "SELECT ID,ITEMNO, ITEMNAME, ITEMTYPE, MRL, LENGTH, EXTERNALDIAMETER, THICKNESS, WEIGHT, JOBNUM, PARTDRAWNUM, DRAWINGNUM, FLAGPROCESSED, REMARK, LEFTCHAMFER,LEFTINSIDEBORING,LEFTNECKING,LEFTPOLISH,LEFTWELD, RIGHTCHAMFER,RIGHTLNSIDEBORING,RIGHTNECKING,RIGHTPOLISH,RIGHTWELD FROM RAWMATERIALCATALOG WHERE 1=1";
        StringBuilder queryProductCatalog = new StringBuilder(query);
        WJUtils.appendCondition(queryProductCatalog, "ITEMNO", productCatalogDao.getITEMNO());
        WJUtils.appendConditions(queryProductCatalog, "ITEMTYPE", productCatalogDao.getITEMTYPE());
        WJUtils.appendCondition(queryProductCatalog, "JOBNUM", productCatalogDao.getJOBNUM());
        WJUtils.appendCondition(queryProductCatalog, "PARTDRAWNUM", productCatalogDao.getPARTDRAWNUM());
        return queryProductCatalog;
    }

    private void insertProductCatalogSql(ProductCatalogDao productCatalogDao, String id, Connection conn) {
        String insert = "INSERT INTO RAWMATERIALCATALOG (ID,ISPULL, ITEMNO, ITEMNAME, ITEMTYPE, MRL, LENGTH , EXTERNALDIAMETER, THICKNESS, WEIGHT, PARTDRAWNUM, DRAWINGNUM, JOBNUM, FLAGPROCESSED, REMARK,LEFTCHAMFER,LEFTINSIDEBORING, LEFTNECKING,LEFTPOLISH, LEFTWELD, RIGHTCHAMFER,RIGHTLNSIDEBORING, RIGHTNECKING, RIGHTPOLISH,RIGHTWELD)  VALUES('" + id + "','0',";
        StringBuilder save = new StringBuilder(insert);
        WJUtils.appendConditions(save, productCatalogDao.getITEMNO());
        WJUtils.appendConditions(save, productCatalogDao.getITEMNAME());
        String ITEMTYPE = ObjectUtil.isEmpty(productCatalogDao.getITEMTYPE()) ? "0" : productCatalogDao.getITEMTYPE().toString();
        WJUtils.appendConditions(save, ITEMTYPE);
        WJUtils.appendConditions(save, productCatalogDao.getMRL());
        WJUtils.appendConditions(save, productCatalogDao.getLENGTH());
        WJUtils.appendConditions(save, productCatalogDao.getEXTERNALDIAMETER());
        WJUtils.appendConditions(save, productCatalogDao.getTHICKNESS());
        WJUtils.appendConditions(save, productCatalogDao.getWEIGHT());
        WJUtils.appendConditions(save, productCatalogDao.getPARTDRAWNUM());
        WJUtils.appendConditions(save, productCatalogDao.getDRAWINGNUM());
        WJUtils.appendConditions(save, productCatalogDao.getJOBNUM());
        String FLAGPROCESSED = ObjectUtil.isEmpty(productCatalogDao.getFLAGPROCESSED()) ? "0" : productCatalogDao.getFLAGPROCESSED().toString();
        WJUtils.appendConditions(save, FLAGPROCESSED);
        WJUtils.appendConditions(save, productCatalogDao.getREMARK());
        WJUtils.appendConditions(save, productCatalogDao.getLEFTCHAMFER());
        WJUtils.appendConditions(save, productCatalogDao.getLEFTINSIDEBORING());
        WJUtils.appendConditions(save, productCatalogDao.getLEFTNECKING());
        WJUtils.appendConditions(save, productCatalogDao.getLEFTPOLISH());
        WJUtils.appendConditions(save, productCatalogDao.getLEFTWELD());
        WJUtils.appendConditions(save, productCatalogDao.getRIGHTCHAMFER());
        WJUtils.appendConditions(save, productCatalogDao.getRIGHTLNSIDEBORING());
        WJUtils.appendConditions(save, productCatalogDao.getRIGHTNECKING());
        WJUtils.appendConditions(save, productCatalogDao.getRIGHTPOLISH());
        WJUtils.appendConditions(save, productCatalogDao.getRIGHTWELD());
        String saveProductCatalog = save.substring(0, save.lastIndexOf(",")) + ")" + save.substring(save.lastIndexOf(",") + 1);
        log.info("新增产品目录:{}", saveProductCatalog);
        WJUtils.handleExceptions(JDBCUtils.update(conn, saveProductCatalog, new Object[0]), "新增产品目录");
    }

    private String queryLjfpddDataSql() {
        String queryLjfpdd = "SELECT ljfp.ID,ljfp.BATCHNO as ITEMNO,ljfp.LJLB as ITEMNAME,ljfp.MATERIAL as MRL,  to_char(ljfp.LENGTHNUM) as LENGTH,to_char(ljfp.OUTDIAMETER) as EXTERNALDIAMETER, to_char(ljfp.WALLTHICKNESS ) as THICKNESS,scgl.MOMJOBNUMBER as JOBNUM,scgl.MOMPARTSDRAWINGNAME as PARTDRAWNUM, ljfp.LEFTCHAMFER ,ljfp.LEFTINSIDEBORING,ljfp.LEFTNECKING,ljfp.LEFTPOLISH,ljfp.LEFTWELD, ljfp.RIGHTCHAMFER,ljfp.RIGHTNECKING,ljfp.RIGHTPOLISH,ljfp.RIGHTWELD,ljfp.RIGHTLNSIDEBORING , CASE        WHEN ljfp.LJLB = '管段' THEN '21'         WHEN ljfp.LJLB = '管圈' THEN '22'         ELSE '其他'  END AS ITEMTYPE FROM DGMOMPTCOMPONENTBATCHORDER ljfp LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON ljfp.PARTORDERPLANID = scgl.ID WHERE  ljfp.LJLB in('管段','管圈')  AND ljfp.GENERATEPRODUCTLIST ='0'";
        log.info("查询零件分批订单数据:{}", queryLjfpdd);
        return queryLjfpdd;
    }

    private void updateLjfpddztSql(InsertProductCatalogDao productCatalog, Connection conn) {
        String update = "UPDATE DGMOMPTCOMPONENTBATCHORDER  SET GENERATEPRODUCTLIST='1'  WHERE ID='" + productCatalog.getID() + "'";
        log.info("修改生成产品目录状态:{}", update);
        WJUtils.handleExceptions(JDBCUtils.update(conn, update, new Object[0]), "修改生成产品目录状态");
    }

    private void insertProductCatalogSql(InsertProductCatalogDao productCatalog, Connection conn) {
        String insert = "INSERT INTO RAWMATERIALCATALOG (ID, ITEMNO, ITEMNAME, ITEMTYPE, MRL, LENGTH , EXTERNALDIAMETER, THICKNESS, WEIGHT, PARTDRAWNUM, DRAWINGNUM, JOBNUM, FLAGPROCESSED, REMARK,LEFTCHAMFER,LEFTINSIDEBORING, LEFTNECKING,LEFTPOLISH, LEFTWELD, RIGHTCHAMFER,RIGHTLNSIDEBORING, RIGHTNECKING, RIGHTPOLISH,RIGHTWELD)  VALUES('" + UUID.randomUUID() + "',";
        StringBuilder save = new StringBuilder(insert);
        WJUtils.appendConditions(save, productCatalog.getID());
        WJUtils.appendConditions(save, productCatalog.getITEMNAME());
        String ITEMTYPE = ObjectUtil.isEmpty(productCatalog.getITEMTYPE()) ? "0" : productCatalog.getITEMTYPE().toString();
        WJUtils.appendConditions(save, ITEMTYPE);
        WJUtils.appendConditions(save, productCatalog.getMRL());
        WJUtils.appendConditions(save, productCatalog.getLENGTH());
        WJUtils.appendConditions(save, productCatalog.getEXTERNALDIAMETER());
        WJUtils.appendConditions(save, productCatalog.getTHICKNESS());
        WJUtils.appendConditions(save, productCatalog.getWEIGHT());
        WJUtils.appendConditions(save, productCatalog.getPARTDRAWNUM());
        WJUtils.appendConditions(save, productCatalog.getDRAWINGNUM());
        WJUtils.appendConditions(save, productCatalog.getJOBNUM());
        WJUtils.appendConditions(save, "0");
        WJUtils.appendConditions(save, productCatalog.getREMARK());
        WJUtils.appendConditions(save, productCatalog.getLEFTCHAMFER());
        WJUtils.appendConditions(save, productCatalog.getLEFTINSIDEBORING());
        WJUtils.appendConditions(save, productCatalog.getLEFTNECKING());
        WJUtils.appendConditions(save, productCatalog.getLEFTPOLISH());
        WJUtils.appendConditions(save, productCatalog.getLEFTWELD());
        WJUtils.appendConditions(save, productCatalog.getRIGHTCHAMFER());
        WJUtils.appendConditions(save, productCatalog.getRIGHTLNSIDEBORING());
        WJUtils.appendConditions(save, productCatalog.getRIGHTNECKING());
        WJUtils.appendConditions(save, productCatalog.getRIGHTPOLISH());
        WJUtils.appendConditions(save, productCatalog.getRIGHTWELD());
        String saveProductCatalog = save.substring(0, save.lastIndexOf(",")) + ")" + save.substring(save.lastIndexOf(",") + 1);
        log.info("插入产品目录数据:{}", saveProductCatalog);
        WJUtils.handleExceptions(JDBCUtils.update(conn, saveProductCatalog, new Object[0]), "插入产品目录数据");
    }
}



