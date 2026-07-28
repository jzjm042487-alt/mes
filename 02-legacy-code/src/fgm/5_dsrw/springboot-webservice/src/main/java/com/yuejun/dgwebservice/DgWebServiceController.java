package com.yuejun.dgwebservice;

import com.alibaba.fastjson2.JSONObject;
import com.yuejun.dgwebservice.service.impl.DgWebServiceImpl;
import com.yuejun.domain.service.DgMomFgmProcessRouteService;
import com.yuejun.domain.service.WarehouseAcquisitionService;
import com.yuejun.util.JsonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/esbService/esbDgHttpApi")
public class DgWebServiceController {
    @Autowired
    private DgWebServiceImpl dgWebServiceImpl;
    @Autowired
    private WarehouseAcquisitionService warehouseAcquisitionService;
    @Autowired
    private DgMomFgmProcessRouteService dgMomFgmProcessRouteService;


    /**
     * 同步零件清单       14002100000001,
     * 同步工艺文件汇总    14002100000010,
     * 同步工艺流转卡      14002100000002,
     * 同步管子工艺数据    14002100000008
     * 材料定额表         14002100000003
     * @param request
     * @return
     */
    @PostMapping(value = "/syncComponentList")
    public String syncComponentList(HttpServletRequest request){
        try {
            //直接从HttpServletRequest的Reader流中获取RequestBody
            BufferedReader reader = request.getReader();
            StringBuilder builder = new StringBuilder();
            String line = reader.readLine();
            while(line != null){
                builder.append(line);
                line = reader.readLine();
            }
            reader.close();
            String reqBody = builder.toString();
            System.out.println("===================================" + reqBody);
            System.out.println("===================================" + reqBody);
            Map<String,Object> mapParam = new HashMap<>();
            Map map1 = JsonUtils.readJson2Object(reqBody, mapParam.getClass());
            Map map2 = (Map) map1.get("Envelope");
            Map map3 = (Map) map2.get("Body");
            Map map4 = (Map) map3.get("esbServiceOperation");
            Map map5 = (Map) map4.get("arg0");
            Map map6 = (Map) map5.get("Service");
            Map map7 = (Map) map6.get("Data");
            Map map8 = (Map) map7.get("Request");
            String requestParam = map8.get("arg0").toString();
            Map map10 =  (Map) map6.get("Route");
            String serviceID = map10.get("ServiceID").toString();
            if(serviceID.equals("14002100000001")){
                //同步零件清单-14002100000001
                System.out.println("======================:同步零件清单14002100000001"+new Date());
                System.out.println("======================:同步零件清单14002100000001"+new Date());
                return dgWebServiceImpl.syncComponentList(requestParam);
            }else if (serviceID.equals("14002100000010")){
                //同步工艺文件汇总-14002100000010
                System.out.println("======================:同步工艺文件汇总14002100000010"+new Date());
                System.out.println("======================:同步工艺文件汇总14002100000010"+new Date());
                return dgWebServiceImpl.syncCraftDocumentList(requestParam);
            }else if (serviceID.equals("14002100000002")){
                //同步工艺流转卡-14002100000002
                System.out.println("======================:同步工艺流转卡14002100000002"+new Date());
                System.out.println("======================:同步工艺流转卡14002100000002"+new Date());
                return dgWebServiceImpl.syncCraftFlowCart(requestParam);
            }else if (serviceID.equals("14002100000008")){
                //同步管子工艺数据-14002100000008
                System.out.println("======================:同步管子工艺数据14002100000008"+new Date());
                System.out.println("======================:同步管子工艺数据114002100000008"+new Date());
                return dgWebServiceImpl.syncPipeCraftData(requestParam);
            }else if (serviceID.equals("14002100000009")){
                //同步管子工艺流程卡-14002100000009
                System.out.println("======================:同步管子工艺流程卡14002100000009"+new Date());
                System.out.println("======================:同步管子工艺流程卡14002100000009"+new Date());
                return dgWebServiceImpl.syncPipeCraftCard(requestParam);
            }else if (serviceID.equals("14002100000003")){
                //材料定额表数据写入
                System.out.println("======================:材料定额表数据写入14002100000003"+new Date());
                System.out.println("======================:材料定额表数据写入14002100000003"+new Date());
                return dgWebServiceImpl.materialQuotaData(requestParam);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 生成工艺路线明细
     * @param
     * @return
     */
    @PostMapping(value = "/generateGylxmx/{ssbjguid}")
    public JSONObject receivingWarehouseData(@PathVariable("ssbjguid") String ssbjguid){
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("info", "操作成功!");
        jsonobject.put("code", 200);
        try {
            dgMomFgmProcessRouteService.toGenerateProcessRouteMX(ssbjguid,null);
            dgMomFgmProcessRouteService.toGenerateProcessRouteMX103(ssbjguid, null);//103专用
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("info", "操作失败!");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }


//    /**
//     * 同步工艺文件汇总
//     * @param request
//     * @return
//     */
//    @PostMapping(value = "/syncCraftDocumentList")
//    public String syncCraftDocumentList(HttpServletRequest request){
//        try {
//            //直接从HttpServletRequest的Reader流中获取RequestBody
//            BufferedReader reader = request.getReader();
//            StringBuilder builder = new StringBuilder();
//            String line = reader.readLine();
//            while(line != null){
//                builder.append(line);
//                line = reader.readLine();
//            }
//            reader.close();
//            String reqBody = builder.toString();
//            System.out.println("===================================" + reqBody);
//            System.out.println("===================================" + reqBody);
//            Map<String,Object> mapParam = new HashMap<>();
//            Map map1 = JsonUtils.readJson2Object(reqBody, mapParam.getClass());
//            Map map2 = (Map) map1.get("Envelope");
//            Map map3 = (Map) map2.get("Body");
//            Map map4 = (Map) map3.get("esbServiceOperation");
//            Map map5 = (Map) map4.get("arg0");
//            Map map6 = (Map) map5.get("Service");
//            Map map7 = (Map) map6.get("Data");
//            Map map8 = (Map) map7.get("Request");
//            String requestParam = map8.get("arg0").toString();
//            return dgWebServiceImpl.syncCraftDocumentList(requestParam);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }



//    /**
//     * 同步工艺流转卡
//     * @param request
//     * @return
//     */
//    @PostMapping(value = "/syncCraftFlowCart")
//    public String syncCraftFlowCart(HttpServletRequest request){
//        try {
//            //直接从HttpServletRequest的Reader流中获取RequestBody
//            BufferedReader reader = request.getReader();
//            StringBuilder builder = new StringBuilder();
//            String line = reader.readLine();
//            while(line != null){
//                builder.append(line);
//                line = reader.readLine();
//            }
//            reader.close();
//            String reqBody = builder.toString();
//            System.out.println("===================================" + reqBody);
//            System.out.println("===================================" + reqBody);
//            Map<String,Object> mapParam = new HashMap<>();
//            Map map1 = JsonUtils.readJson2Object(reqBody, mapParam.getClass());
//            Map map2 = (Map) map1.get("Envelope");
//            Map map3 = (Map) map2.get("Body");
//            Map map4 = (Map) map3.get("esbServiceOperation");
//            Map map5 = (Map) map4.get("arg0");
//            Map map6 = (Map) map5.get("Service");
//            Map map7 = (Map) map6.get("Data");
//            Map map8 = (Map) map7.get("Request");
//            String requestParam = map8.get("arg0").toString();
//            return dgWebServiceImpl.syncCraftFlowCart(requestParam);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }

//
//    /**
//     * 同步焊材信息
//     * @param request
//     * @return
//     */
//    @PostMapping(value = "/syncWeldingMaterial")
//    public String syncWeldingMaterial(HttpServletRequest request){
//        try {
//            //直接从HttpServletRequest的Reader流中获取RequestBody
//            BufferedReader reader = request.getReader();
//            StringBuilder builder = new StringBuilder();
//            String line = reader.readLine();
//            while(line != null){
//                builder.append(line);
//                line = reader.readLine();
//            }
//            reader.close();
//            String reqBody = builder.toString();
//            System.out.println("===================================" + reqBody);
//            System.out.println("===================================" + reqBody);
//            Map<String,Object> mapParam = new HashMap<>();
//            Map map1 = JsonUtils.readJson2Object(reqBody, mapParam.getClass());
//            Map map2 = (Map) map1.get("Envelope");
//            Map map3 = (Map) map2.get("Body");
//            Map map4 = (Map) map3.get("esbServiceOperation");
//            Map map5 = (Map) map4.get("arg0");
//            Map map6 = (Map) map5.get("Service");
//            Map map7 = (Map) map6.get("Data");
//            Map map8 = (Map) map7.get("Request");
//            String requestParam = map8.get("arg0").toString();
//            return dgWebServiceImpl.syncWeldingMaterial(requestParam);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }


//    /**
//     * 同步领料出库信息
//     * @param request
//     * @return
//     */
//    @PostMapping(value = "/syncAcquisitionOfWarehouse")
//    public String syncAcquisitionOfWarehouse(HttpServletRequest request){
//        try {
//            //直接从HttpServletRequest的Reader流中获取RequestBody
//            BufferedReader reader = request.getReader();
//            StringBuilder builder = new StringBuilder();
//            String line = reader.readLine();
//            while(line != null){
//                builder.append(line);
//                line = reader.readLine();
//            }
//            reader.close();
//            String reqBody = builder.toString();
//            System.out.println("===================================" + reqBody);
//            System.out.println("===================================" + reqBody);
//            Map<String,Object> mapParam = new HashMap<>();
//            Map map1 = JsonUtils.readJson2Object(reqBody, mapParam.getClass());
//            Map map2 = (Map) map1.get("Envelope");
//            Map map3 = (Map) map2.get("Body");
//            Map map4 = (Map) map3.get("esbServiceOperation");
//            Map map5 = (Map) map4.get("arg0");
//            Map map6 = (Map) map5.get("Service");
//            Map map7 = (Map) map6.get("Data");
//            Map map8 = (Map) map7.get("Request");
//            String requestParam = map8.get("arg0").toString();
//            return dgWebServiceImpl.syncAcquisitionOfWarehouse(requestParam);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }

//    /**
//     * 同步管子工艺数据
//     * @param request
//     * @return
//     */
//    @PostMapping(value = "/syncPipeCraftData")
//    public String syncPipeCraftData(HttpServletRequest request){
//        try {
//            //直接从HttpServletRequest的Reader流中获取RequestBody
//            BufferedReader reader = request.getReader();
//            StringBuilder builder = new StringBuilder();
//            String line = reader.readLine();
//            while(line != null){
//                builder.append(line);
//                line = reader.readLine();
//            }
//            reader.close();
//            String reqBody = builder.toString();
//            System.out.println("===================================" + reqBody);
//            System.out.println("===================================" + reqBody);
//            Map<String,Object> mapParam = new HashMap<>();
//            Map map1 = JsonUtils.readJson2Object(reqBody, mapParam.getClass());
//            Map map2 = (Map) map1.get("Envelope");
//            Map map3 = (Map) map2.get("Body");
//            Map map4 = (Map) map3.get("esbServiceOperation");
//            Map map5 = (Map) map4.get("arg0");
//            Map map6 = (Map) map5.get("Service");
//            Map map7 = (Map) map6.get("Data");
//            Map map8 = (Map) map7.get("Request");
//            String requestParam = map8.get("arg0").toString();
//            return dgWebServiceImpl.syncPipeCraftData(requestParam);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null;
//    }



//    /**
//     * 京东数据===接收仓储数据
//     * @param
//     * @return
//     */
//    @PostMapping(value = "/receivingWarehouseData")
//    public JSONObject receivingWarehouseData(@RequestBody JSONObject jsonObject){
//        JSONObject jsonobject = new JSONObject();
//        jsonobject.put("info", "数据推送成功!");
//        jsonobject.put("code", 200);
//        try {
//            warehouseAcquisitionService.syncAcquisitionOfWarehouseInfo111(jsonObject);
//        } catch (Exception e) {
//            e.printStackTrace();
//            jsonobject.put("info", "数据推送失败!");
//            jsonobject.put("code", 500);
//        }
//        return jsonobject;
//    }


}