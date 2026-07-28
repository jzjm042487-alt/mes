package com.yuejun.plm.fgm;

import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ijpay.core.IJPayHttpResponse;
import com.ijpay.core.enums.RequestMethodEnum;
import com.ijpay.wxpay.WxPayApi;
import com.ijpay.wxpay.enums.WxDomainEnum;
import com.ijpay.wxpay.enums.v3.OtherApiEnum;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.service.*;
import com.yuejun.util.BaseRuntimeException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/esbService/esbDgHttpApi")
public class LjqdController {

    private static final Logger logger = LoggerFactory.getLogger(LjqdController.class);
    @Autowired
    private DgMomFgmPLMgyService dgMomFgmPLMgyService;
    @Autowired
    private DgMomFgmPLMwlService dgMomFgmPLMwlService;
    @Autowired
    private DgMomFgmPLMljqdService dgMomFgmPLMljqdService;

    @Autowired
    private SwYthService swYthService;


    @Autowired
    private DgMomLgPartPlanService dgMomLgPartPlanService;

    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;

    /**
     *
     * 接收物料表数据
     *
     */
    @PostMapping(value = "/receiveWlData")
    public JSONObject receiveWlData(@RequestBody DgMomFgmPLMwlPlus dgMomFgmPLMwlPlus) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("data", null);
        jsonobject.put("message", "数据接收成功");
        jsonobject.put("code", 200);
        try {
            if (dgMomFgmPLMwlPlus == null || dgMomFgmPLMwlPlus.getData() == null) {
                throw new RuntimeException("请求参数为空");
            }
            dgMomFgmPLMwlService.receiveWlData(dgMomFgmPLMwlPlus);
        } catch (RuntimeException e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }



    /**
     * 接收零件清单表数据
     */
    @PostMapping(value = "/receiveLjqdData")
    public JSONObject receiveLjqdData(@RequestBody DgMomFgmPLMljqdPlus dgMomFgmPLMljqdPlus) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("data", null);
        jsonobject.put("message", "数据接收成功");
        jsonobject.put("code", 200);
        try {
            if (dgMomFgmPLMljqdPlus == null || dgMomFgmPLMljqdPlus.getData() == null) {
                throw new RuntimeException("请求参数为空");
            }
            dgMomFgmPLMljqdService.receiveLjqdData(dgMomFgmPLMljqdPlus);
        } catch (RuntimeException e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }





    /**
     * 接收工艺路线数据
     */
    @PostMapping(value = "/receiveGyData")
    public JSONObject receiveGyData(@RequestBody DgMomFgmPLMgyPlus dgMomFgmPLMgyPlus) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("data", null);
        jsonobject.put("message", "数据接收成功");
        jsonobject.put("code", 200);
        try {
            if (dgMomFgmPLMgyPlus == null || dgMomFgmPLMgyPlus.getData() == null) {
                throw new RuntimeException("请求参数为空");
            }
            dgMomFgmPLMgyService.receiveGyData(dgMomFgmPLMgyPlus);
        } catch (RuntimeException e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }



    /**
     * 接收三维一体化数据
     */
    @PostMapping(value = "/receiveSwYthData")
    public JSONObject receiveSwYthData(@RequestBody SwYthPlus swYthPlus) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("data", null);
        jsonobject.put("message", "数据接收成功");
        jsonobject.put("code", 200);
        try {
            if (swYthPlus == null || swYthPlus.getData() == null) {
                throw new RuntimeException("请求参数为空");
            }
            logger.info("===================接收三维一体化数据===================="+JSONUtil.parseObj(swYthPlus));
            System.out.println("===================接收三维一体化数据===================="+JSONUtil.parseObj(swYthPlus));
            swYthService.saveSwYth(swYthPlus);
        } catch (RuntimeException e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }




    /**
     * 派工单报工
     */
    @PostMapping(value = "/pgdBg")
    public JSONObject pgdBg(@RequestBody ComponentList component) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("data", null);
        jsonobject.put("message", "操作成功！");
        jsonobject.put("code", 200);
        try {
            if (component == null) {
                throw new RuntimeException("请求参数为空");
            }
            dgMomFgmPLMwlService.pgdBg(component);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            jsonobject.put("message", "操作失败：" + e.getAlterErrMessage());
            jsonobject.put("code", 500);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("message", "操作失败：系统未知异常，联系管理员！！！");
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }


    @RequestMapping("/get")
    @ResponseBody
    public String v3Get() {
        // 获取平台证书列表
        try {
            IJPayHttpResponse response = WxPayApi.v3(
                    RequestMethodEnum.GET,
                    WxDomainEnum.CHINA.toString(),
                    OtherApiEnum.GET_CERTIFICATES.toString(),
                    "1707555465",
                    "5114E35BCA8DAB89B68BFE4FAF98F29115D1C73C",
                    null,
                    "C:/upload/files/wx_key.pem",
                    ""
            );
            //String serialNumber = response.getHeader("Wechatpay-Serial");
            String body = response.getBody();
            int status = response.getStatus();
            int isOk = 200;
            if (status == isOk) {
                JSONObject jsonObject = JSONObject.from(JSONUtil.parseObj(body));
                JSONArray dataArray = jsonObject.getJSONArray("data");
                // 默认认为只有一个平台证书
                JSONObject encryptObject = dataArray.getJSONObject(0);
            }
            return body;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }


    }








    /**
     * 根据  工号 + 部件号，获取部件订单正在使用的部件版本;
     * 如果查询不到，对方就按照最新版本做升版
     * 如果查询到了，安装MOM指定版本做升版
     */
    @PostMapping(value = "/getMaxNewData")
    public JSONObject getMaxNewData(@RequestBody DgMomLgPartPlan dgMomLgPartPlan) {
        JSONObject jsonobject = new JSONObject();
        jsonobject.put("data", null);
        jsonobject.put("message", "操作成功");
        jsonobject.put("code", 200);
        try {
            if (dgMomLgPartPlan != null && dgMomLgPartPlan.getMOMJOBNUMBER() != null && dgMomLgPartPlan.getMOMPARTSDRAWINGNUMBER() != null) {
                logger.info("===================根据工号+部件号，获取部件订单正在使用的部件版本===================="+JSONUtil.parseObj(dgMomLgPartPlan));
                System.out.println("===================根据工号+部件号，获取部件订单正在使用的部件版本===================="+JSONUtil.parseObj(dgMomLgPartPlan));
                jsonobject = dgMomLgPartPlanService.getMaxNewData(dgMomLgPartPlan,jsonobject);
            }else{
                throw new RuntimeException("请求参数为空");
            }
        } catch (RuntimeException e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        } catch (Exception e) {
            e.printStackTrace();
            jsonobject.put("message", "数据接收失败：" + e.getMessage());
            jsonobject.put("code", 500);
        }
        return jsonobject;
    }






    /**
     * 接收解析格式数据并回写弯管信息到零件清单正式表。
     * panedrawing 对应零件清单 SSBJGUID；不存在则跳过。
     * DrawingNum 对应 DRAWING+SEQNO（格式如 212N2251-3-6[5/6]）；找到则用 Bending_information 更新 BENDREGION。
     */
    @PostMapping(value = "/receiveLjqdBendInfo")
    public JSONObject receiveLjqdBendInfo(@RequestBody List<Map<String, Object>> params) {
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("message", "处理完成");
        result.put("data", null);
        int processed = 0;
        int updated = 0;
        int skipped = 0;
        try {
            if (params == null || params.isEmpty()) {
                result.put("message", "请求参数为空");
                return result;
            }
            for (Map<String, Object> item : params) {
                Object panedrawingObj = item.get("panedrawing");
                if (panedrawingObj == null || panedrawingObj.toString().trim().isEmpty()) {
                    skipped++;
                    continue;
                }
                //部件图号+部件版本  兼容 PLM和CAPP
                String ssbjguid = panedrawingObj.toString().trim();
                List<DgMomFgmComponent> listBySsbj = dgMomFgmComponentService.findComponentListBySsbjguid(ssbjguid);
                if (listBySsbj == null || listBySsbj.isEmpty()) {
                    logger.debug("【弯管信息】SSBJGUID 不存在，跳过: {}", ssbjguid);
                    skipped++;
                    continue;
                }
                Object drawingNumObj = item.get("DrawingNum");
                if (drawingNumObj == null || drawingNumObj.toString().trim().isEmpty()) {
                    skipped++;
                    continue;
                }
                String drawingNum = drawingNumObj.toString().trim();
                int bracket = drawingNum.indexOf('[');
                if (bracket <= 0 || bracket == drawingNum.length() - 1) {
                    logger.warn("【弯管信息】DrawingNum 格式异常，跳过: {}", drawingNum);
                    skipped++;
                    continue;
                }
                String drawing = drawingNum.substring(0, bracket).trim();
                String seqno = drawingNum.substring(bracket + 1).replace("]", "").trim();
                DgMomFgmComponent component = dgMomFgmComponentService.findComponentBySsbjguidAndDrawingNum(ssbjguid, drawing, seqno);
                if (component == null) {
                    logger.debug("【弯管信息】未找到零件，跳过: ssbjguid={}, drawing={}, seqno={}", ssbjguid, drawing, seqno);
                    skipped++;
                    continue;
                }
                Object bendingInfo = item.get("Bending_information");
                if (bendingInfo == null) {
                    skipped++;
                    continue;
                }
                String bendRegionJson = JSONUtil.toJsonStr(bendingInfo);
                boolean ok = dgMomFgmComponentService.updateBendregion(component.getID(), bendRegionJson);
                processed++;
                if (ok) {
                    updated++;
                    logger.info("【弯管信息】更新 BENDREGION: id={}, ssbjguid={}, drawingNum={}", component.getID(), ssbjguid, drawingNum);
                }
            }
            result.put("processed", processed);
            result.put("updated", updated);
            result.put("skipped", skipped);
            result.put("message", "处理完成，更新 " + updated + " 条，跳过 " + skipped + " 条");
        } catch (Exception e) {
            logger.error("【弯管信息】处理异常", e);
            result.put("code", 500);
            result.put("message", "处理失败：" + e.getMessage());
            result.put("processed", processed);
            result.put("updated", updated);
            result.put("skipped", skipped);
        }
        return result;
    }

    /**
     * 接收并打印请求参数（请求体为数组，格式同 解析.json）
     */
    @PostMapping(value = "/printLjqdParams")
    public JSONObject printLjqdParams(@RequestBody List<?> params) {
        JSONObject result = new JSONObject();
        result.put("code", 200);
        result.put("message", "已接收并打印请求参数");
        result.put("data", null);
        try {
            if (params != null) {
                logger.info("【零件清单/解析格式】请求参数为数组，长度: {}", params.size());
                String pretty = JSONUtil.toJsonPrettyStr(params);
                logger.info("【零件清单/解析格式】请求参数:\n{}", pretty);
                System.out.println("【零件清单/解析格式】请求参数(数组长度=" + params.size() + "):\n" + pretty);
            } else {
                logger.info("【零件清单/解析格式】请求参数为 null");
            }



        } catch (Exception e) {
            logger.warn("【零件清单/解析格式】请求参数打印异常，使用 toString: {}", params, e);
            System.out.println("【零件清单/解析格式】请求参数: " + params);
        }
        return result;
    }












}