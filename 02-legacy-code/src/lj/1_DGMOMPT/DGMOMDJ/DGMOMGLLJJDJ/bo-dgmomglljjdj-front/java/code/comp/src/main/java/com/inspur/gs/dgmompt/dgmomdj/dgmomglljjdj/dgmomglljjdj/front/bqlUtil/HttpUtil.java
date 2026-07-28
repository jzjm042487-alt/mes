package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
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

    //测试
    public static final String bwPublicQueryAPIOperationCode = "com.dec.mfg.mdc.103.bwPublicQueryAPI";//数采库存查询
    public static final String PostWarehouseInfoOrder = "com.dec.mfg.mdc.103.PostWarehouseInfoOrder";//更新货架数据
    public static final String PostMaterialPlanOrder = "com.dec.mfg.mdc.103.PostMaterialPlanOrder";//提交物料需求数据
    public static final String PostTaskCancelOrder= "com.dec.mfg.mdc.103.PostTaskCancelOrder";//数采撤销产线任务接口
    public static final String PostTranshippedOrder = "com.dec.mfg.mdc.103.PostTranshippedOrder";//立库转库任务下发
    public static final String PostTransferStateOrder = "com.dec.mfg.mdc.103.PostTransferStateOrder";//数采提交转跨状态接口
    public static final String TaskManager = "com.dec.mfg.mdc.dg106.TaskManager";
    public static final String cgmomxtzyhq="com.dec.mfg.frm.api.cgmomxtzyhq";
    public static final String SubmitAPI="com.dec.mfg.mdc.dg103.SubmitAPI";
    //正式
//    public static final String bwPublicQueryAPIOperationCode = "com.dec.mfg.mdc.dg103.bwPublicQueryAPI";
//    public static final String PostWarehouseInfoOrder = "com.dec.mfg.mdc.dg103.PostWarehouseInfoOrder";
//    public static final String PostMaterialPlanOrder = "com.dec.mfg.mdc.dg103.PostMaterialPlanOrder";
//    public static final String PostTaskCancelOrder="com.dec.mfg.mdc.dg103.PostTaskCancelOrder";
//    public static final String PostTranshippedOrder = "com.dec.mfg.mdc.dg103.PostTranshippedOrder";
//    public static final String PostTransferStateOrder = "com.dec.mfg.mdc.dg103.PostTransferStateOrder";
    public static final String RemainingQuantityUpdate="com.dec.mfg.mdc.dg106.RemainingQuantityUpdate";
    public static final String PostInputWarehouseOrder="com.dec.mfg.mdc.dg103.PostInputWarehouseOrder";
    public static final String bwPublicQueryAPIUrl = ESB_ZS+"/"+bwPublicQueryAPIOperationCode;

//    public static final String cgmomxtzyhq = "/api/xtjcdjzy/xtjcdjzy/v1.0/hgshyjdjzysgl_frm/service/cgmomxtzyhq";


    public static final String updateNextOrderStatusUrl="/api/dgmompt/dgmomgl/v1.0/Material/updateNextOrderStatus";
    //MPM管屏任务统计api_id
    public static final String MPMApi_Id = "1877199093999079425";

    /**
     * post请求
     * @param url
     * @param operationCode
     * @param map
     * @return
     * @throws Exception
     */
    public static String getData(String url,String operationCode, Map<String,Object> map) throws Exception{
        String str = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", clientId)
                .header("OperationCode", operationCode)
                .body(JSON.toJSONString(map), "application/json")
                .execute().body();
        log.info("数采集控返回数据:{}",str);
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("100".equals(code)) {
           return data.getString("data");
        } else {
            throw new RuntimeException(data.get("mesg").toString());
        }
    }

    public static String caf_web_session(){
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
}
