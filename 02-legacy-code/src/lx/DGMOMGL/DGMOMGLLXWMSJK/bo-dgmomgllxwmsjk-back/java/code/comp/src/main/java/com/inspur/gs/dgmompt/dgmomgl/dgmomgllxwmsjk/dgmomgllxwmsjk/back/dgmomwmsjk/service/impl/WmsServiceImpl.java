package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.entity.ComponentBatchOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.entity.MaterSum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.entity.StockItem;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.service.WmsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.sql.WmsSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.utils.JSONUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.vo.QuerySetVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.vo.QueryStockItemVo;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WmsServiceImpl implements WmsService {

    private Logger logger = LoggerFactory.getLogger(WmsServiceImpl.class);

    private static String wmsLoginUrl = "http://10.81.132.3:9292/com.dec.mfg.asw.dai_102.login";
    private static String wmsStockItemUrl = "http://10.81.132.3:9292/com.dec.mfg.asw.dai_102.stockitem";
    private static String RAWAUTO = "RawAuto";
    private static String RAWMANUAL = "RawManual";
    private static String SEMIMANUAL = "SemiManual";
    private static String GPHQAUTO = "GphqAuto";
    private static String GPHQMANUAL = "GphqManual";
    private static String GPHHAUTO = "GphhAuto";




    public JSONObject queryStockItem(QueryStockItemVo queryStockItemVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //判断仓库编码是否为空
            if(StringUtil.isEmpty(queryStockItemVo.getWareCode())){
                throw new RuntimeException("仓库编码不能为空！");
            }

            String token = getToken();
            getStockItemList(conn,queryStockItemVo,JS,token);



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

    private void getStockItemList(Connection conn,QueryStockItemVo queryStockItemVo,JSONObject JS,String token) throws IOException {

        List<StockItem> dataList = new ArrayList<>();
        int count = 0;
        JS.put("data", dataList);
        JS.put("count", count);

        MediaType mediaType = MediaType.parse("application/json");
        OkHttpClient client = new OkHttpClient();
        //认证成功
        //调用查询接口
        Map<String,Object> paramMap1 = new HashMap<>();
        paramMap1.put("itemNo",queryStockItemVo.getItemNo());
        paramMap1.put("wareCode",queryStockItemVo.getWareCode());
        RequestBody body1 = RequestBody.create(mediaType, JSONUtils.map2Json(paramMap1));

        Request request = new Request.Builder()
                .url(wmsStockItemUrl + "?pageNum=" + queryStockItemVo.getStartpage() + "&pageSize=" + queryStockItemVo.getLimitlength())
                .method("POST", body1)
                .addHeader("Authorization", "Bearer "+token) // 添加认证参数
                .build();
        Response response = client.newCall(request).execute();
        String returnjson = response.body().string();
//        System.out.println(returnjson);
        Map<String,Object> returnMap = JSONUtils.readJson2Map(returnjson,Map.class,String.class,Object.class);
        if((Integer) returnMap.get("code") == 200){

            Map<String,Object> dataMap = (Map<String, Object>) returnMap.get("data");
            //总条数
            count = (int) dataMap.get("total");
            List<Map<String,Object>> stockItemList = (List<Map<String, Object>>) dataMap.get("list");
            for(Map stockItemMap:stockItemList){

                //根据itemCode查询其他字段信息
                StringBuilder sql = WmsSql.queryRawMaterialCatalogSql();
                sql.append(" WHERE ITEMNO = '" + stockItemMap.get("itemCode") + "'");
                StockItem result = JDBCUtils.getInstance(conn,StockItem.class,sql.toString());
                if(StringUtil.isEmpty(result)){
                    throw new RuntimeException("产品不存在！");
                }
                StockItem stockItem = new StockItem();
                stockItem.setItemId(new BigDecimal((Integer)stockItemMap.get("itemId")));
                stockItem.setItemName((String) stockItemMap.get("itemName"));
                stockItem.setItemCode((String) stockItemMap.get("itemCode"));
                stockItem.setWareCode((String) stockItemMap.get("wareCode"));
                stockItem.setCellCode((String) stockItemMap.get("cellCode"));
                stockItem.setQuantity(new BigDecimal((Integer)stockItemMap.get("quantity")));
                stockItem.setLength(String.valueOf((Double)stockItemMap.get("length")));

                stockItem.setExternalDiameter(result.getExternalDiameter());
                stockItem.setThickNess(result.getThickNess());
                stockItem.setMrl(result.getMrl());
                stockItem.setItemType(result.getItemType());
                if(result.getItemType().compareTo(new BigDecimal(21)) == 0 ||result.getItemType().compareTo(new BigDecimal(22)) == 0 ){
                    stockItem.setLength(result.getLength());
                    stockItem.setLeftChamfer(result.getLeftChamfer());
                    stockItem.setRightChamfer(result.getRightChamfer());
                    stockItem.setLeftinsideboring(result.getLeftinsideboring());
                    stockItem.setRightinsideboring(result.getRightinsideboring());
                    stockItem.setLeftpolish(result.getLeftpolish());
                    stockItem.setRightpolish(result.getRightpolish());
                    stockItem.setLeftweld(result.getLeftweld());
                    stockItem.setRightweld(result.getRightweld());
                    stockItem.setLeftnecking(result.getLeftnecking());
                    stockItem.setRightnecking(result.getRightnecking());
                }
                dataList.add(stockItem);
            }

        }else{
            throw new RuntimeException((String) returnMap.get("msg") + queryStockItemVo.getItemNo() );
        }

        JS.put("data",dataList);
        JS.put("count",count);
    }

    private String getToken() throws IOException {
        //调用认证接口
        OkHttpClient client = new OkHttpClient();
        MediaType mediaType = MediaType.parse("application/json");
        Map<String,Object> paramMap = new HashMap<>();
        paramMap.put("username","test");
        paramMap.put("password","test123");
        RequestBody body = RequestBody.create(mediaType, JSONUtils.map2Json(paramMap));
        Request request = new Request.Builder()
                .url(wmsLoginUrl)
                .method("POST", body)
                .build();
        Response response = client.newCall(request).execute();
        String returnjson = response.body().string();
        System.out.println(returnjson);
        Map<String,Object> returnMap = JSONUtils.readJson2Map(returnjson,Map.class,String.class,Object.class);
        Integer code = (Integer) returnMap.get("code");
        if(code == 200){
            return (String) returnMap.get("token");
        }else{
            throw new RuntimeException((String) returnMap.get("msg"));
        }
    }

    public JSONObject queryProductCatalog(QueryStockItemVo queryStockItemVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //根据itemCode查询其他字段信息
            StringBuilder sql = WmsSql.queryRawMaterialCatalogSql();
            if(StringUtil.isNotEmpty(queryStockItemVo.getSearchValue())){
                sql.append(" WHERE ITEMNO like '%" + queryStockItemVo.getSearchValue() + "%'");
            }
            List<StockItem> dataList = JDBCUtils.getForList(conn,StockItem.class,sql.toString());
            JS.put("data",dataList);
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

    public JSONObject queryRawMaterialSet(QuerySetVo querySetVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        JS.put("data", new ArrayList<>());
        JS.put("count", 0);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

//            //查询材料汇总表钢管信息
//            List<MaterSum> materSumList = JDBCUtils.getForList(conn,MaterSum.class,WmsSql.queryMaterSumSql(querySetVo.getPartplanid()).toString());
//            if(StringUtil.isEmpty(materSumList) || materSumList.size() == 0){
//                throw new RuntimeException("该部件计划材料汇总数据不存在！");
//            }
            //查询对应原料料表的数据
            List<MaterSum> materSumList = JDBCUtils.getForList(conn,MaterSum.class,WmsSql.queryRawMaterialSql(querySetVo.getPartplanid()).toString());
            if(StringUtil.isEmpty(materSumList) || materSumList.size() == 0){
                throw new RuntimeException("该部件计划还未导入原材料数据！");
            }
            String token = getToken();
            //查询对应库存
            for(MaterSum sum:materSumList){

                //根据材质规格到原材料信息表查询itemno RAWMATERIALCATALOG
//            51x9
                String mommrlspec = sum.getMommrlspec().replace("X","x");
                int index = mommrlspec.indexOf("x");
                String momdiameter = mommrlspec.substring(0, index);
                String momwallthickness = mommrlspec.substring(index + 1, mommrlspec.length());
                String queryRawInfoSql = "select ITEMNO from RAWMATERIALCATALOG where MRL = '" + sum.getMommrlraw() +"' " +
                        " and EXTERNALDIAMETER = '" + momdiameter + "' and THICKNESS = '" + momwallthickness + "' " +
                        " and ITEMNAME = '钢管' ";
                String itemNo = JDBCUtils.getValue(conn,queryRawInfoSql);
                if(StringUtil.isEmpty(itemNo)){
                    throw new RuntimeException("材质为"+sum.getMommrlraw()+",规格为"+mommrlspec+"的钢管在原材料信息表中不存在！");
                }
                sum.setMommrlcode(itemNo);

                List<StockItem> allSockItemList = new ArrayList<>();
                QueryStockItemVo queryStockItemVo = new QueryStockItemVo();
                queryStockItemVo.setItemNo(itemNo);
                queryStockItemVo.setStartpage(1);
                queryStockItemVo.setLimitlength(50);

                queryStockItemVo.setWareCode(RAWAUTO);
                JSONObject rawAutoDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,rawAutoDataMap,token);
                List<StockItem> rawAutoList = (List<StockItem>) rawAutoDataMap.get("data");
                allSockItemList.addAll(rawAutoList);

                queryStockItemVo.setWareCode(RAWMANUAL);
                JSONObject rawManualDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,rawManualDataMap,token);
                List<StockItem> rawManualDataMapList = (List<StockItem>) rawManualDataMap.get("data");
                allSockItemList.addAll(rawManualDataMapList);

                BigDecimal stockLength = new BigDecimal(0);
                if(StringUtil.isNotEmpty(allSockItemList) && allSockItemList.size() >0){
                    //计算库存总长度
                    for(StockItem stockItem:allSockItemList){
                        BigDecimal quantity = stockItem.getQuantity();
                        BigDecimal length = new BigDecimal(stockItem.getLength());

                        stockLength = stockLength.add(quantity.multiply(length));
                    }
                }

                sum.setStockLength(stockLength);
                sum.setMommrlname("钢管");
                sum.setDw("mm");

                if(stockLength.compareTo(sum.getQuota()) >= 0 ){
                    sum.setIsComplete("1");
                }else{
                    sum.setIsComplete("0");
                }
            }

            JS.put("data", materSumList);
            JS.put("count", materSumList.size());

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

    public JSONObject queryProcessedSet(QuerySetVo querySetVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        JS.put("data", new ArrayList<>());
        JS.put("count", 0);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String token = getToken();

            //查询该部件计划排料主表对应的生产订单分批
            List<ComponentBatchOrder> orderList = JDBCUtils.getForList(conn,ComponentBatchOrder.class,WmsSql.queryComponentBatchOrderSql(querySetVo.getPartplanid()).toString());
            for(ComponentBatchOrder order:orderList){

                //查询五个库位的库存
                List<StockItem> allSockItemList = new ArrayList<>();
                QueryStockItemVo queryStockItemVo = new QueryStockItemVo();
                queryStockItemVo.setItemNo(order.getId());
                queryStockItemVo.setStartpage(1);
                queryStockItemVo.setLimitlength(50);

                queryStockItemVo.setWareCode(RAWMANUAL);
                JSONObject rawManualDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,rawManualDataMap,token);
                List<StockItem> rawManualList = (List<StockItem>) rawManualDataMap.get("data");
                allSockItemList.addAll(rawManualList);

                queryStockItemVo.setWareCode(SEMIMANUAL);
                JSONObject semiManualDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,semiManualDataMap,token);
                List<StockItem> semiManualList = (List<StockItem>) semiManualDataMap.get("data");
                allSockItemList.addAll(semiManualList);

                queryStockItemVo.setWareCode(GPHQAUTO);
                JSONObject gphqAutoDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,gphqAutoDataMap,token);
                List<StockItem> gphqAutoList = (List<StockItem>) gphqAutoDataMap.get("data");
                allSockItemList.addAll(gphqAutoList);

                queryStockItemVo.setWareCode(GPHQMANUAL);
                JSONObject gphqManualDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,gphqManualDataMap,token);
                List<StockItem> gphqManualList = (List<StockItem>) gphqManualDataMap.get("data");
                allSockItemList.addAll(gphqManualList);

                queryStockItemVo.setWareCode(GPHHAUTO);
                JSONObject gphhAutoDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,gphhAutoDataMap,token);
                List<StockItem> gphhAutoList = (List<StockItem>) gphhAutoDataMap.get("data");
                allSockItemList.addAll(gphhAutoList);

                BigDecimal stockQuantity = new BigDecimal(0);
                if(StringUtil.isNotEmpty(allSockItemList) && allSockItemList.size() >0){
                    //计算库存总长度
                    for(StockItem stockItem:allSockItemList){
                        BigDecimal quantity = stockItem.getQuantity();

                        stockQuantity = stockQuantity.add(quantity);
                    }
                }

                if(stockQuantity.compareTo(order.getQty()) >= 0 ){
                    order.setIsComplete("1");
                }else{
                    order.setIsComplete("0");
                }

                order.setStockQuantity(stockQuantity);
            }

            JS.put("data", orderList);
            JS.put("count", orderList.size());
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

    public JSONObject queryAllStockItem(QueryStockItemVo queryStockItemVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        int count = 0;
        JS.put("data", new ArrayList<>());
        JS.put("count", count);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String token = getToken();
            //查询所有库位的库存
            List<StockItem> allSockItemList = new ArrayList<>();
            queryStockItemVo.setStartpage(1);
            queryStockItemVo.setLimitlength(50);

            //判断仓库编码是否为空
            if(StringUtil.isEmpty(queryStockItemVo.getWareCode())){
                queryStockItemVo.setWareCode(RAWAUTO);
                JSONObject rawAutoDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,rawAutoDataMap,token);
                List<StockItem> rawAutoList = (List<StockItem>) rawAutoDataMap.get("data");
                allSockItemList.addAll(rawAutoList);

                queryStockItemVo.setWareCode(RAWMANUAL);
                JSONObject rawManualDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,rawManualDataMap,token);
                List<StockItem> rawManualList = (List<StockItem>) rawManualDataMap.get("data");
                allSockItemList.addAll(rawManualList);

//                queryStockItemVo.setWareCode(SEMIMANUAL);
//                JSONObject semiManualDataMap = new JSONObject();
//                getStockItemList(conn,queryStockItemVo,semiManualDataMap,token);
//                List<StockItem> semiManualList = (List<StockItem>) semiManualDataMap.get("data");
//                allSockItemList.addAll(semiManualList);
//
//                queryStockItemVo.setWareCode(GPHQAUTO);
//                JSONObject gphqAutoDataMap = new JSONObject();
//                getStockItemList(conn,queryStockItemVo,gphqAutoDataMap,token);
//                List<StockItem> gphqAutoList = (List<StockItem>) gphqAutoDataMap.get("data");
//                allSockItemList.addAll(gphqAutoList);
//
//                queryStockItemVo.setWareCode(GPHQMANUAL);
//                JSONObject gphqManualDataMap = new JSONObject();
//                getStockItemList(conn,queryStockItemVo,gphqManualDataMap,token);
//                List<StockItem> gphqManualList = (List<StockItem>) gphqManualDataMap.get("data");
//                allSockItemList.addAll(gphqManualList);
//
//                queryStockItemVo.setWareCode(GPHHAUTO);
//                JSONObject gphhAutoDataMap = new JSONObject();
//                getStockItemList(conn,queryStockItemVo,gphhAutoDataMap,token);
//                List<StockItem> gphhAutoList = (List<StockItem>) gphhAutoDataMap.get("data");
//                allSockItemList.addAll(gphhAutoList);


            }else{
                JSONObject dataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,dataMap,token);
                List<StockItem> dataList = (List<StockItem>) dataMap.get("data");
                allSockItemList.addAll(dataList);
            }

            JS.put("data", allSockItemList);
            JS.put("count", allSockItemList.size());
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

    public JSONObject queryMaterialListSet(QuerySetVo querySetVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "操作成功!");
        JS.put("status", 200);
        JS.put("data", new ArrayList<>());
        JS.put("count", 0);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            Map<String,List<StockItem>> itemStockMap = new HashMap<>();

            //查询对应原料料表的数据
            List<MaterSum> materSumList = JDBCUtils.getForList(conn,MaterSum.class,WmsSql.queryMaterialListSql(querySetVo.getPartplanid()).toString());
            if(StringUtil.isEmpty(materSumList) || materSumList.size() == 0){
                throw new RuntimeException("该部件计划还未导入原材料数据！");
            }
            String token = getToken();
            //查询对应库存
            for(MaterSum sum:materSumList){

                //根据材质规格到原材料信息表查询itemno
                String mommrlspec = sum.getMommrlspec().replace("X","x");
                int index = mommrlspec.indexOf("x");
                String momdiameter = mommrlspec.substring(0, index);
                String momwallthickness = mommrlspec.substring(index + 1, mommrlspec.length());
                String queryRawInfoSql = "select ITEMNO from RAWMATERIALCATALOG where MRL = '" + sum.getMommrlraw() +"' " +
                        " and EXTERNALDIAMETER = '" + momdiameter + "' and THICKNESS = '" + momwallthickness + "' " +
                        " and ITEMNAME = '钢管' ";
                String itemNo = JDBCUtils.getValue(conn,queryRawInfoSql);
                if(StringUtil.isEmpty(itemNo)){
                    throw new RuntimeException("材质为"+sum.getMommrlraw()+",规格为"+mommrlspec+"的钢管在原材料信息表中不存在！");
                }
                sum.setMommrlcode(itemNo);

                List<StockItem> allSockItemList = new ArrayList<>();
                allSockItemList = itemStockMap.get(itemNo);
                if(StringUtil.isEmpty(allSockItemList)){

                    allSockItemList = new ArrayList<>();

                    QueryStockItemVo queryStockItemVo = new QueryStockItemVo();
                    queryStockItemVo.setItemNo(itemNo);
                    queryStockItemVo.setStartpage(1);
                    queryStockItemVo.setLimitlength(50);

                    queryStockItemVo.setWareCode(RAWAUTO);
                    JSONObject rawAutoDataMap = new JSONObject();
                    getStockItemList(conn,queryStockItemVo,rawAutoDataMap,token);
                    List<StockItem> rawAutoList = (List<StockItem>) rawAutoDataMap.get("data");
                    allSockItemList.addAll(rawAutoList);

                    queryStockItemVo.setWareCode(RAWMANUAL);
                    JSONObject rawManualDataMap = new JSONObject();
                    getStockItemList(conn,queryStockItemVo,rawManualDataMap,token);
                    List<StockItem> rawManualDataMapList = (List<StockItem>) rawManualDataMap.get("data");
                    allSockItemList.addAll(rawManualDataMapList);

                    itemStockMap.put(itemNo,allSockItemList);
                }
                BigDecimal quantity = new BigDecimal(0);
                //按照长度分组
                if(StringUtil.isNotEmpty(allSockItemList) && allSockItemList.size()>0){
                    Map<String, List<StockItem>> stockItemListMap = allSockItemList.stream().collect(Collectors.groupingBy(o -> new BigDecimal(o.getLength()).stripTrailingZeros().toPlainString()));
                    List<StockItem> stockItemList = stockItemListMap.get(new BigDecimal(sum.getMomlength()).stripTrailingZeros().toPlainString());
                    if(StringUtil.isNotEmpty(stockItemList) && stockItemList.size()>0){
                        quantity = stockItemList.stream().map(StockItem::getQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);
                    }
                }
                sum.setQuantity(quantity);

                if(quantity.compareTo(sum.getMomrootnumber()) >= 0 ){
                    sum.setIsComplete("1");
                }else{
                    sum.setIsComplete("0");
                }
            }

            JS.put("data", materSumList);
            JS.put("count", materSumList.size());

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

    public JSONObject queryAllStockItemByLength(QueryStockItemVo queryStockItemVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询成功!");
        JS.put("status", 200);
        int count = 0;
        JS.put("data", new ArrayList<>());
        JS.put("count", count);
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String token = getToken();
            //查询所有库位的库存
            List<StockItem> allSockItemList = new ArrayList<>();
            queryStockItemVo.setStartpage(1);
            queryStockItemVo.setLimitlength(50);

            //判断仓库编码是否为空
            if(StringUtil.isEmpty(queryStockItemVo.getWareCode())){
                queryStockItemVo.setWareCode(RAWAUTO);
                JSONObject rawAutoDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,rawAutoDataMap,token);
                List<StockItem> rawAutoList = (List<StockItem>) rawAutoDataMap.get("data");
                allSockItemList.addAll(rawAutoList);

                queryStockItemVo.setWareCode(RAWMANUAL);
                JSONObject rawManualDataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,rawManualDataMap,token);
                List<StockItem> rawManualList = (List<StockItem>) rawManualDataMap.get("data");
                allSockItemList.addAll(rawManualList);

//                queryStockItemVo.setWareCode(SEMIMANUAL);
//                JSONObject semiManualDataMap = new JSONObject();
//                getStockItemList(conn,queryStockItemVo,semiManualDataMap,token);
//                List<StockItem> semiManualList = (List<StockItem>) semiManualDataMap.get("data");
//                allSockItemList.addAll(semiManualList);
//
//                queryStockItemVo.setWareCode(GPHQAUTO);
//                JSONObject gphqAutoDataMap = new JSONObject();
//                getStockItemList(conn,queryStockItemVo,gphqAutoDataMap,token);
//                List<StockItem> gphqAutoList = (List<StockItem>) gphqAutoDataMap.get("data");
//                allSockItemList.addAll(gphqAutoList);
//
//                queryStockItemVo.setWareCode(GPHQMANUAL);
//                JSONObject gphqManualDataMap = new JSONObject();
//                getStockItemList(conn,queryStockItemVo,gphqManualDataMap,token);
//                List<StockItem> gphqManualList = (List<StockItem>) gphqManualDataMap.get("data");
//                allSockItemList.addAll(gphqManualList);
//
//                queryStockItemVo.setWareCode(GPHHAUTO);
//                JSONObject gphhAutoDataMap = new JSONObject();
//                getStockItemList(conn,queryStockItemVo,gphhAutoDataMap,token);
//                List<StockItem> gphhAutoList = (List<StockItem>) gphhAutoDataMap.get("data");
//                allSockItemList.addAll(gphhAutoList);


            }else{
                JSONObject dataMap = new JSONObject();
                getStockItemList(conn,queryStockItemVo,dataMap,token);
                List<StockItem> dataList = (List<StockItem>) dataMap.get("data");
                allSockItemList.addAll(dataList);
            }

            List<StockItem> stockItemList = new ArrayList<>();
            //按照长度分组
            if(StringUtil.isNotEmpty(allSockItemList) && allSockItemList.size()>0){
                Map<String, List<StockItem>> stockItemListMap = allSockItemList.stream().collect(Collectors.groupingBy(o -> new BigDecimal(o.getLength()).stripTrailingZeros().toPlainString()));
                stockItemList = stockItemListMap.get(new BigDecimal(queryStockItemVo.getMomlength()).stripTrailingZeros().toPlainString());
            }

            JS.put("data", stockItemList);
            if(StringUtil.isNotEmpty(stockItemList)){
                JS.put("count", stockItemList.size());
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
}
