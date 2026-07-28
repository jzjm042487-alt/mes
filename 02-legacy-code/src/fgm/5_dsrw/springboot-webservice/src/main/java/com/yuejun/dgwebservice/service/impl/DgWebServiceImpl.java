package com.yuejun.dgwebservice.service.impl;

import com.yuejun.dgwebservice.bean.*;
import com.yuejun.dgwebservice.service.DgWebService;
import com.yuejun.domain.service.*;
import com.yuejun.util.JsonUtils;
import com.yuejun.util.XmlParseUtil;
import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import java.util.*;
import java.util.stream.Collectors;

/**
 * webService统一入口
 * @author fgm
 * @create 2022-06-22 10:11
 */
@Service
public class DgWebServiceImpl implements DgWebService {

    @Autowired
    private SyncWeldingMaterialService syncWeldingMaterialService;
    @Autowired
    private ComponentListService componentListService;
    @Autowired
    private CraftDocumentListService craftDocumentListService;
    @Autowired
    private CraftFlowCartService craftFlowCartService;
    @Autowired
    private WarehouseAcquisitionService warehouseAcquisitionService;
    @Autowired
    private PipeProcessDataService pipeProcessDataService;
    @Autowired
    private MaterialQuotaService materialQuotaService;

    @Autowired
    private DgMomPipeProcessTempService pipeProcessTempService;

    private static final Logger logger = Logger.getLogger(DgWebServiceImpl.class);
    /**
     * 焊缝焊材信息同步
     * @param requestParam
     * @return
     */
    @Override
    public String syncWeldingMaterial(String requestParam) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        try {
            List<WeldingMaterialList> allData = new ArrayList<>();
            logger.info("焊材汇总接口->请求参数打印：requestParam = " + requestParam);
            Request<WeldingMaterialList> request = new Request<WeldingMaterialList>();
            request = XmlParseUtil.convertXmlStrToObject(request, WeldingMaterialList.class, requestParam);
            if (request != null) {
                allData = parseParamP(request);
                resultMap.put("status", "success");
                resultMap.put("info", "焊材汇总接口->请求成功!");
            } else {
                resultMap.put("status", "success");
                resultMap.put("info", "焊材汇总接口->请求成功,但无数据被解析!");
            }
            if (!allData.isEmpty()) {
                //同步焊缝焊材信息;
                syncWeldingMaterialService.syncWeldingMaterial(allData);
            }
        } catch (Exception e2) {
            logger.error("异常信息："+e2.getMessage());
            e2.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "焊材汇总接口->数据传输失败,debug信息：" + e2.getMessage());
        }
        return JsonUtils.map2Json(resultMap);
    }

    /**
     * 零件清单同步
     * @param requestParam
     * @return
     */
    @Override
    public String syncComponentList(String requestParam) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        try {
            List<ComponentList> allData = new ArrayList<>();
            logger.info("零件清单接口->请求参数打印：requestParam = " + requestParam);
            Request<ComponentList> request = new Request<ComponentList>();
            request = XmlParseUtil.convertXmlStrToObject(request, ComponentList.class, requestParam);
            if (request != null) {
                allData = parseParam(request);
                resultMap.put("status", "success");
                resultMap.put("info", "零件清单接口->请求成功!");
            } else {
                resultMap.put("status", "success");
                resultMap.put("info", "零件清单接口->请求成功,但无数据被解析!");
            }
            if (!allData.isEmpty()) {
                //零件清单同步
                componentListService.syncComponentList(allData);
            }
        } catch (Exception e2) {
            logger.error("异常信息："+e2.getMessage());
            e2.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "零件清单接口->数据传输失败,debug信息：" + e2.getMessage());
        }
        return JsonUtils.map2Json(resultMap);
    }

    /**
     * 同步领料出库信息
     * @param requestParam
     * @return
     */
    public String syncAcquisitionOfWarehouse(String requestParam) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        try {
            requestParam = "<Request>"+requestParam+"</Request>";
            System.out.println("========================================================================");
            System.out.println(requestParam);
            System.out.println("========================================================================");
            logger.info("领料出库接口->请求参数打印：requestParam = " + requestParam);
            warehouseAcquisitionService.syncAcquisitionOfWarehouseInfo(requestParam);
            resultMap.put("status", "success");
            resultMap.put("info", "领料出库接口->请求成功!");
        } catch (RuntimeException e2) {
            logger.error("异常信息："+e2.getLocalizedMessage());
            e2.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "领料出库接口->数据传输失败,debug信息：" + e2.getMessage());
        } catch (Exception e2) {
            logger.error("异常信息："+e2.getMessage());
            e2.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "领料出库接口->数据传输失败,debug信息：" + e2.getMessage());
        }
        return JsonUtils.map2Json(resultMap);
    }

    /**
     * 工艺文件汇总
     * @param requestParam
     * @return
     */
    @Override
    public String syncCraftDocumentList(String requestParam) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        try {
            List<CraftDocumentList> allData = new ArrayList<>();
            logger.info("工艺文件汇总接口->请求参数打印：requestParam = " + requestParam);
            Request<CraftDocumentList> request = new Request<CraftDocumentList>();
            request = XmlParseUtil.convertXmlStrToObject(request, CraftDocumentList.class, requestParam);
            if (request != null) {
                allData = parseParam(request);
                resultMap.put("status", "success");
                resultMap.put("info", "工艺文件汇总接口->请求成功!");
            } else {
                resultMap.put("status", "success");
                resultMap.put("info", "工艺文件汇总接口->请求成功,但无数据被解析!");
            }
            if (!allData.isEmpty()) {
                //工艺文件汇总同步
                craftDocumentListService.syncCraftDocumentList(allData);
            }
        } catch (Exception e2) {
            logger.error("异常信息："+e2.getMessage());
            e2.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "工艺文件汇总接口->数据传输失败,debug信息：" + e2.getMessage());
        }
        return JsonUtils.map2Json(resultMap);
    }

    /**
     * 工艺流程卡
     * @param requestParam
     * @return
     */
    @Override
    public String syncCraftFlowCart(String requestParam) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        try {
            List<CraftFlowCart> allData = new ArrayList<>();
            logger.info("工艺流程卡->请求参数打印：requestParam = " + requestParam);
            Request<CraftFlowCart> request = new Request<CraftFlowCart>();
            request = XmlParseUtil.convertXmlStrToObject(request, CraftFlowCart.class, requestParam);
            if (request != null) {
                allData = parseParam(request);
                resultMap.put("status", "success");
                resultMap.put("info", "工艺流程卡接口->请求成功!");
            } else {
                resultMap.put("status", "success");
                resultMap.put("info", "工艺流程卡接口->请求成功,但无数据被解析!");
            }
            if (!allData.isEmpty()) {
                //同步工艺流程卡
                craftFlowCartService.syncCraftFlowCart(allData);
            }
        } catch (Exception e2) {
            logger.error("异常信息："+e2.getMessage());
            e2.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "工艺流程卡接口->数据传输失败,debug信息：" + e2.getMessage());
        }
        return JsonUtils.map2Json(resultMap);
    }


    /**
     * 同步管子工艺数据
     * @param requestParam
     * @return
     */
    public String syncPipeCraftData(String requestParam) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        try {
            List<PipeProcessData> allData = new ArrayList<>();
            logger.info("同步管子工艺数据->请求参数打印：requestParam = " + requestParam);
            Request<PipeProcessData> request = new Request<PipeProcessData>();
            request = XmlParseUtil.convertXmlStrToObject(request, PipeProcessData.class, requestParam);
            if (request != null) {
                allData = parseParam(request);
                resultMap.put("status", "success");
                resultMap.put("info", "管子工艺数据接口->请求成功!");
            } else {
                resultMap.put("status", "success");
                resultMap.put("info", "管子工艺数据接口->请求成功,但无数据被解析!");
            }
            if (!allData.isEmpty()) {
                //同步管子工艺数据
                pipeProcessDataService.syncPipeCraftData(allData);
            }
        } catch (Exception e2) {
            logger.error("异常信息："+e2.getMessage());
            e2.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "管子工艺数据接口->数据传输失败,debug信息：" + e2.getMessage());
        }
        return JsonUtils.map2Json(resultMap);
    }

    /**
     * 材料定额数据同步
     * @param requestParam
     * @return
     */
    public String materialQuotaData(String requestParam) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        try {
            List<MaterialQuotaData> allData = new ArrayList<>();
            logger.info("材料定额表数据->请求参数打印：requestParam = " + requestParam);
            Request<MaterialQuotaData> request = new Request<MaterialQuotaData>();
            request = XmlParseUtil.convertXmlStrToObject(request, MaterialQuotaData.class, requestParam);
            if (request != null) {
                allData = parseParam(request);
                resultMap.put("status", "success");
                resultMap.put("info", "材料定额表数据->请求成功!");
            } else {
                resultMap.put("status", "success");
                resultMap.put("info", "材料定额表数据->请求成功,但无数据被解析!");
            }
            if (!allData.isEmpty()) {
                //材料定额数据
                materialQuotaService.syncMaterialQuota(allData);
            }
        } catch (Exception e2) {
            logger.error("异常信息："+e2.getMessage());
            e2.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "材料定额表数据->数据传输失败,debug信息：" + e2.getMessage());
        }
        return JsonUtils.map2Json(resultMap);
    }




    /**
     * 参数解析 xml -> bean
     * @param request
     * @return
     * @param <T>
     */
    public <T extends Base> List<T> parseParam(Request<T> request) {
        List<T> allData = new ArrayList<>();
        List<FILE<T>> fileList = request.getFILE();
        if (!CollectionUtils.isEmpty(fileList)) {
            Request<T> finalRequest = request;
            fileList.forEach(fl->{
                List<T> materialLists = fl.getROW();
                if (!CollectionUtils.isEmpty(materialLists)) {
                    allData.addAll(materialLists.stream().map(ml -> setBaseProperty(ml, fl, finalRequest.getBJGUID())).collect(Collectors.toList()));
                }
            });
        }
        return allData;
    }

    public <T extends Base> T setBaseProperty(Base ml, FILE<T> fl, String bjguid) {
        ml.setBJGUID(bjguid);
        ml.setGID(UUID.randomUUID().toString());
        BeanUtils.copyProperties(fl,ml);
        return (T)ml;
    }



    /**
     * 参数解析 xml -> bean
     * @param request
     * @return
     * @param <T>
     */
    public <T extends BaseP> List<T> parseParamP(Request<T> request) {
        List<T> allData = new ArrayList<>();
        List<FILE<T>> fileList = request.getFILE();
        if (!CollectionUtils.isEmpty(fileList)) {
            Request<T> finalRequest = request;
            fileList.forEach(fl->{
                List<T> materialLists = fl.getROW();
                if (!CollectionUtils.isEmpty(materialLists)) {
                    allData.addAll(materialLists.stream().map(ml -> setBasePropertyP(ml, fl, finalRequest.getBJGUID())).collect(Collectors.toList()));
                }
            });
        }
        return allData;
    }

    public <T extends BaseP> T setBasePropertyP(BaseP ml, FILE<T> fl, String bjguid) {
        ml.setBJGUID(bjguid);
        ml.setID(UUID.randomUUID().toString());
        BeanUtils.copyProperties(fl,ml);
        return (T)ml;
    }

    public String syncPipeCraftCard(String requestParam) {
        Map<String, Object> resultMap = new HashMap();

        try {
            List<DgMomPipeProcessTemp> allData = new ArrayList();
            logger.info("同步管子工艺流程卡->请求参数打印：requestParam = " + requestParam);
            Request<DgMomPipeProcessTemp> request = new Request();
            request = (Request)XmlParseUtil.convertXmlStrToObject(request, DgMomPipeProcessTemp.class, requestParam);
            if (request != null) {
                allData = parseParamP(request);
                resultMap.put("status", "success");
                resultMap.put("info", "同步管子工艺流程卡接口->请求成功!");
            } else {
                resultMap.put("status", "success");
                resultMap.put("info", "同步管子工艺流程卡接口->请求成功,但无数据被解析!");
            }
            if (!((List)allData).isEmpty()) {
                pipeProcessTempService.syncPipeCraftCard((List)allData);
            }
        } catch (Exception var5) {
            logger.error("异常信息：" + var5.getMessage());
            var5.printStackTrace();
            resultMap.put("status", "failed");
            resultMap.put("info", "同步管子工艺流程卡接口->数据传输失败,debug信息：" + var5.getMessage());
        }
        return JsonUtils.map2Json(resultMap);
    }


}
