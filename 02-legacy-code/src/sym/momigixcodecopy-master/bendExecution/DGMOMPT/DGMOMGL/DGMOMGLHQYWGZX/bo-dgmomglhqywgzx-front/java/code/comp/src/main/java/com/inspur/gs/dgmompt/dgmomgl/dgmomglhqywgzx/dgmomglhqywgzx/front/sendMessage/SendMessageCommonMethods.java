package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.sendMessage;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo.BasicInformationVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.rpc.api.service.RpcClient;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import io.iec.edp.caf.sysmanager.api.data.user.UserExtend;
import io.iec.edp.caf.sysmanager.api.manager.user.UserExtendManager;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @name SendMessageCommonMethods
 * @title null.java
 * @Date 2025:04:02 15:10:54
 **/
public class SendMessageCommonMethods {
    private static final String BASE_URL = "http://localhost:5200/api/runtime/wf/v1.0/processInstances/";
    private static final String ZYDF_URL = "https://moa.dongfang.com/bot/dum-e/api/v0/bot/enterprise/921184/text?api_key=057c77da-9e77-4cf3-862a-c91ff8186cac";

    public static final String GJGZ_BZID_104 = "a8861cab-05b2-40c2-ae56-469c6229be88";
    public static final String GJGZ_BZID_103 = "9909dfe6-bf86-4513-81aa-a6cab176a11b";
    public static final String GJGZ_BZID_106 = "3325533a-c4a0-4222-ac12-c48214b33096";
    public static final String LJK_BZID_104 = "91bf704c-6300-4148-a942-298cb86ba108";
    public static final String LJK_BZID_103 = "42f5dbed-b832-4c27-af3a-fa5c7e0e50d5";
    public static final String LJK_BZID_106 = "89d99162-935f-40ad-956c-0f3959d9de80";
    public static final String GJGZ_EMPLOYEE_104_SQL = "select\n" +
            "    MOMEMPLOYEEID ID\n" +
            " from DGMOMPTABOUTUSERS\n" +
            " where MOMDATASTATE = 0\n" +
            "  and PARENTID IN(%s)";
    private static UserExtendManager userManager = SpringBeanUtils.getBean(UserExtendManager.class);
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    public String getCurrentActivityInfoURL(String processInstanceId) {
        // 构建请求的URL
        return BASE_URL + processInstanceId + "/currentActivityInfo";
    }

    public List<String> getCurrentActivityInfoPhones(String processInstanceId) {
        RpcClient rpcClient = SpringBeanUtils.getBean(RpcClient.class);
        String url = getCurrentActivityInfoURL(processInstanceId);
        UserExtendManager userManager = SpringBeanUtils.getBean(UserExtendManager.class);
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        String cookies = requestAttributes.getRequest().getHeader("Cookie");
        String str = HttpRequest.get(url).header("Cookie", cookies).execute().body();
//        ExecutionResponse response = rpcClient.invoke(ExecutionResponse.class, "com.inspur.edp.wf.runtime.api.RuntimeExecutionService.getProcessInfoByPayload", "wf", params, null);
        JSONArray jsonArray = JSON.parseArray(str);
        if (jsonArray != null && !jsonArray.isEmpty()) {
            JSONObject jsonObject = jsonArray.getJSONObject(0);
            Object participants = jsonObject.get("participants");
            if (participants != null) {
                String[] userIds = participants.toString().split(",");
                List<String> list = new ArrayList<>();
                for (String userId : userIds) {
                    UserExtend user = userManager.getExtendByUserId(userId);
                    list.add(user.getMobilePhone());
                }
                return list;
            }
        }
        return Collections.emptyList();
    }

    public void sendMessageToZYDFByPhones(List<String> phones, String msg, Map<String, Object> urls) {
        if (!CollectionUtils.isEmpty(phones)) {
            Map<String, Object> map = new HashMap<>();
            map.put("text", msg);
            map.put("phones", phones);
            map.put("urls", urls);
            try {
                LogUtil.error(String.format("消息发送到智云app的参数信息----------------手机号：【%s】,发送消息：【%s】", JSON.toJSONString(phones), JSON.toJSONString(msg)));
                String body = HttpRequest
                        .post(ZYDF_URL)
                        .header("Content-Type", "application/json")
//                        .timeout(100000)
                        .body(JSONObject.toJSONString(map))
                        .execute()
                        .body();
                LogUtil.error(String.format("消息发送到智云app返回结果----------------%s", body));
            } catch (Exception e) {
                LogUtil.error(String.format("消息发送失败: %s", e.getMessage()));
            }
        }
    }


    /**
     * 根据当前登录人所在车间权限给相关车间下班组发送消息
     *
     * @param flag 1：工具工装 2：零件库
     * @param msg
     * @param urls
     */
    public void sendMessageToZYDFByPhonesByCJQX(String flag, String msg, Map<String, Object> urls) {
        String factoryId = new CommonMethods().getDefaultFactoryId();
        LogUtil.error(String.format("==============================当前操作用户权限信息==============================%s", factoryId));
        String bzIds = "";
        if (factoryId.contains(EntityIdEnum.WORK_SHOP_ID_103.getMetaId())) {
            bzIds = bzIds + "'" + ("1".equals(flag) ? GJGZ_BZID_103 : LJK_BZID_103) + "',";
        }
        if (factoryId.contains(EntityIdEnum.WORK_SHOP_ID_104.getMetaId())) {
            bzIds = bzIds + "'" + ("1".equals(flag) ? GJGZ_BZID_104 : LJK_BZID_104) + "',";
        }
        if (factoryId.contains(EntityIdEnum.WORK_SHOP_ID_106.getMetaId())) {
            bzIds = bzIds + "'" + ("1".equals(flag) ? GJGZ_BZID_106 : LJK_BZID_106) + "',";
        }
        bzIds = bzIds.length() > 0 ? bzIds.substring(0, bzIds.length() - 1) : "";
        LogUtil.error(String.format("=================================班组ID==============================%s", bzIds));
        List<BasicInformationVo> mainDataList = getBqlExecuter().executeSelectStatement(String.format(GJGZ_EMPLOYEE_104_SQL, bzIds), new BaseConvertToList<BasicInformationVo>() {
        });
        if (!CollectionUtils.isEmpty(mainDataList)) {
            List<String> userIds = mainDataList.stream().map(e -> e.getID()).collect(Collectors.toList());
            SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
            List<String> phoneList = userListToPhoneList(userIds);
            sendMessageCommonMethods.sendMessageToZYDFByPhones(phoneList, msg, urls);
        }
    }

    private List<String> userListToPhoneList(List<String> userIds) {
        List<String> list = new ArrayList<>();
        for (String userId : userIds) {
            UserExtend user = userManager.getExtendByUserId(userId);
            if (user != null && user.getMobilePhone() != null) {
                list.add(user.getMobilePhone());
            }
        }
        return list;
    }
}
