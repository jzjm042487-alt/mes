package com.yuejun.springboot.fgmjk.util;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;

/**
 * @author LJ
 * @date 2025/1/13$
 * @see
 */
@Slf4j
public class HttpUtil {
    //正式地址
    public static final String ESB_ZS = "http://10.81.201.80:9292";
    //测试地址
    public static final String ESB_CS = "http://10.81.132.3:9292";

    public static final String clientId = "com.dec.mfg.mom";

    public static final String sendMessageToUser = "https://sendmessage.dongfang.com/sendMessageToUser";

    //测试
    public static final String bwPublicQueryAPIOperationCode = "com.dec.mfg.mdc.103.bwPublicQueryAPI";//数采库存查询
    public static final String PostWarehouseInfoOrder = "com.dec.mfg.mdc.103.PostWarehouseInfoOrder";//更新货架数据
    public static final String PostMaterialPlanOrder = "com.dec.mfg.mdc.103.PostMaterialPlanOrder";//提交物料需求数据
    public static final String PostTaskCancelOrder = "com.dec.mfg.mdc.103.PostTaskCancelOrder";//数采撤销产线任务接口
    public static final String PostTranshippedOrder = "com.dec.mfg.mdc.103.PostTranshippedOrder";//立库转库任务下发
    public static final String PostTransferStateOrder = "com.dec.mfg.mdc.103.PostTransferStateOrder";//数采提交转跨状态接口
    public static final String TaskManager = "com.dec.mfg.mdc.dg106.TaskManager";
    public static final String cgmomxtzyhq = "com.dec.mfg.frm.api.cgmomxtzyhq";//焊培MOM系统资质获取
    public static final String cgmomshyjdj = "com.dec.mfg.frm.api.cgmomshyjdj";//焊培焊工施焊业绩
    public static final String SubmitAPI = "com.dec.mfg.mdc.dg103.SubmitAPI";
    public static final String saveWithPipeSurfaceDetails = "com.dec.mfg.wqis.api.saveWithPipeSurfaceDetails";
    public static final String uploadSingleFileAndReturnId = "com.dec.mfg.wqis.api.uploadSingleFileAndReturnId";//委托PDF上传接口
    public static final String receiveRayEntrustment = "com.dec.mfg.wqis.api.receiveRayEntrustment";//102射线委托新增接口
    public static final String updatePdfIdByEntrustId = "com.dec.mfg.wqis.api.updatePdfIdByEntrustId";//变更委托附件接口
    public static final String sendDispatchTask = "com.dec.mfg.wqis.api.sendDispatchTask";//102派工任务新增
    //正式
//    public static final String bwPublicQueryAPIOperationCode = "com.dec.mfg.mdc.dg103.bwPublicQueryAPI";
//    public static final String PostWarehouseInfoOrder = "com.dec.mfg.mdc.dg103.PostWarehouseInfoOrder";
//    public static final String PostMaterialPlanOrder = "com.dec.mfg.mdc.dg103.PostMaterialPlanOrder";
//    public static final String PostTaskCancelOrder="com.dec.mfg.mdc.dg103.PostTaskCancelOrder";
//    public static final String PostTranshippedOrder = "com.dec.mfg.mdc.dg103.PostTranshippedOrder";
//    public static final String PostTransferStateOrder = "com.dec.mfg.mdc.dg103.PostTransferStateOrder";
    public static final String RemainingQuantityUpdate = "com.dec.mfg.mdc.dg106.RemainingQuantityUpdate";
    public static final String PostInputWarehouseOrder = "com.dec.mfg.mdc.dg103.PostInputWarehouseOrder";
    public static final String hdmomxtzyhq = "com.dec.basic.nmis.hd.hdmomxtzyhq";//核电MOM系统资质获取
    public static final String gethgshyjdata = "com.dec.basic.nmis.hd.gethgshyjdata";//焊工施焊业绩对接
    public static final String hjjlsjts = "com.dec.basic.nmis.hd.hjjlsjts";//焊接记录数据推送
    public static final String bwPublicQueryAPIUrl = ESB_ZS + "/" + bwPublicQueryAPIOperationCode;
    public static final String initiatePlan = "com.dec.mfg.wqis.api.initiatePlan";
//    public static final String cgmomxtzyhq = "/api/xtjcdjzy/xtjcdjzy/v1.0/hgshyjdjzysgl_frm/service/cgmomxtzyhq";

    public static final String delegateIssue101 = "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/delegateIssue101";
    public static final String updateNextOrderStatusUrl = "/api/dgmompt/dgmomgl/v1.0/Material/updateNextOrderStatus";
    //MPM管屏任务统计api_id
    public static final String MPMApi_Id = "1877199093999079425";

    /**
     * post请求
     *
     * @param url
     * @param operationCode
     * @param map
     * @return
     * @throws Exception
     */
    public static String getData(String url, String operationCode, Map<String, Object> map) throws Exception {
        String str = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", clientId)
                .header("OperationCode", operationCode)
                .body(JSON.toJSONString(map), "application/json")
                .execute().body();
        log.info("数采集控返回数据:{}", str);
        com.alibaba.fastjson.JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("100".equals(code)) {
            return data.getString("data");
        } else {
            throw new RuntimeException(data.get("mesg").toString());
        }
    }

    public static void updateNextOrderStatus(String orderid) throws Exception {

        String url = "http://" + IpConfig.getRealIp() + ":5200" + updateNextOrderStatusUrl + "?orderid=" + orderid;
        log.info("更新派工单下序状态请求地址:{}", url);
        HttpResponse res = HttpRequest
                .post(url)
                .cookie("caf_web_session=" + caf_web_session())
                .body("", "application/json")
                .timeout(5000)
                .execute();
        log.info("更新派工单下序状态返回数据:{}", res);
        if (res.getStatus() != 200)
            throw new RuntimeException("请求更新派工单下序状态接口返回值异常");
        com.alibaba.fastjson.JSONObject data = JSON.parseObject(res.body());
        if (data.getInteger("status") != 200) {
            throw new RuntimeException("请求更新派工单下序状态接口返回值异常,异常信息:" + data.get("info"));
        }
    }

    public static String caf_web_session() {
        String caf_web_session = "";
        ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = servletRequestAttributes.getRequest();
        Cookie[] cookies = request.getCookies();
        if (cookies != null && cookies.length > 0) {
            for (Cookie value : cookies) {
                if ("caf_web_session".equals(value.getName())) {
                    caf_web_session = value.getValue();
                }
            }
        }
        return caf_web_session;
    }


    /**
     * 调用ESB接口(post通用)
     */
    public static <T> JSONObject callEsbByPost(String operationCode, T t) throws RuntimeException {

        String ip ;
        if(IpConfig.getRealIp().contains("10.81.132.33")||IpConfig.getRealIp().contains("10.81.132.30"))
            ip = ESB_ZS;
        else
            ip = ESB_CS;
        String url = ip + "/" + operationCode;
        log.error("调用ESB接口:{},参数:{}", url, JSON.toJSONString(t));
        String str = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", clientId)
                .header("OperationCode", operationCode)
                .body(JSON.toJSONString(t), "application/json")
                .timeout(10000)
                .execute().body();
        log.error("调ESB接口返回数据:{}", str);
        JSONObject data = JSON.parseObject(str);
       return data;
    }

    /**
     * 调用ESB接口(form表单上传文件通用)
     * @param operationCode 操作编码
     * @param fileName 文件名
     * @param fileBytes 文件字节数组
     * @return 响应结果
     */
    public static JSONObject callEsbByForm(String ip, String operationCode, String fileName, byte[] fileBytes) throws RuntimeException {
        if(StringUtils.isEmpty(ip)) {
            if (IpConfig.getRealIp().contains("10.81.132.33") || IpConfig.getRealIp().contains("10.81.132.30"))
                ip = ESB_ZS;
            else
                ip = ESB_CS;
        }
        String url = ip + "/" + operationCode;

        log.error("调用ESB表单接口:{},文件名:{}", url, fileName);
        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(new Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", clientId)
                .header("OperationCode", operationCode)
                .form("multipartFile", fileBytes, fileName)
                .timeout(5000)
                .execute();

        log.error("调ESB表单接口返回数据:{}", res.body());
        log.error("调ESB表单接口返回状态码:{}", res.getStatus());

        if (200 == res.getStatus()) {
            JSONObject data = JSON.parseObject(res.body());
            return data;
        }
        throw new RuntimeException("调用ESB表单接口失败，状态码: " + res.getStatus());
    }

}
