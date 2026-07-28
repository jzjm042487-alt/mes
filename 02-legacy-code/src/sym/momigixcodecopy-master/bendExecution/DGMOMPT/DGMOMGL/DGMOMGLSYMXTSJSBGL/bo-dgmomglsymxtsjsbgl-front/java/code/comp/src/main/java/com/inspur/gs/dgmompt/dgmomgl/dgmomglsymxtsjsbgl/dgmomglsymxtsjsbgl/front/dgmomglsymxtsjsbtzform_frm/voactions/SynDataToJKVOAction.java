package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.front.dgmomglsymxtsjsbtzform_frm.voactions;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.front.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.front.utils.Sm3Tools;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.sysmanager.api.data.user.User;

import java.util.*;

/**
 * 101机加新增修改设备后同步至集控
 */
public class SynDataToJKVOAction extends AbstractFSAction<VoidActionResult> {

    public SynDataToJKVOAction() {

    }

    private static final String APP_KEY = "mom_q7n3xk2b9fwt";
    private static final String APP_SECRET = "A9cF27bD84eK31pQf6R2tB9xD3qL7mWs";
    private static final String ACCOUNT = "wms";
    private static final String CLIENT_ID = "com.dec.mfg.mom";

    //===================================同步人员信息======================================
    private static final String PLAN_SYNPERSON_CS_URL = "https://dg101jj-ead.35lz.com/scada/api/base/equ-user";
    private static final String PLAN_SYNPERSON_ZS_URL = "http://10.81.201.80:9292/com.dec.mfg.scada.api.equ_user";
    private static final String SYNPERSON_OPERATION_CODE = "com.dec.mfg.scada.api.equ_user";
    private static final int HTTP_TIMEOUT = 5000;

    @Override
    public void execute() {
        String sql = " select\n" +
                "    ID\n" +
                "from DGMOMPTDGYJYLINEMANAGEMENT\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMLINENAME like '%机加%' ";
        EntityFilter filter = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        FilterCondition condition = new FilterCondition(0, "MomWorkshop", ExpressCompareType.Equal, "27c506db-db09-4e6d-a44e-02eaa9eb41e6", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition1 = new FilterCondition(0, "Momproductionine", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(condition);
        list.add(condition1);
        filter.addFilterConditions(list);
        List<IEntityData> dataList = this.getLcp().query(filter);
        if (!CollectionUtils.isEmpty(dataList)) {
            List<Map<String, Object>> mainList = new ArrayList<>();
            Map<String, Object> map = new HashMap<>();
            map.put("Class", "device");
            List<Map<String, Object>> reslist = new ArrayList<>();
            for (IEntityData data : dataList) {
                Object id = data.getValue("ID");
                Object code = data.getValue("MomEquipmentNumber");
                Object name = data.getValue("MomEquipmentName");
                Object processingArea = data.getValue("ProcessingArea");
                Object momTypeName = data.getValue("MomTypeName");
                Map<String, Object> deviceMap = new HashMap<>();
                deviceMap.put("Id", id);
                deviceMap.put("Code", code);
                deviceMap.put("Name", name == null ? "机加设备" : name);
                deviceMap.put("Type", momTypeName);
                deviceMap.put("Area", processingArea == null ? null : (processingArea.equals("0") ? "1" : "0"));
                deviceMap.put("Status", "0");
                deviceMap.put("Remark", null);
                reslist.add(deviceMap);
            }
            map.put("Data", reslist);
            mainList.add(map);
            synControlApi(mainList);
        }
    }

    private void synControlApi(List<Map<String, Object>> list) {
        try {
            long timestamp = new Date().getTime() / 1000L;
            String accessToken = Sm3Tools.Sm3EncryptText(APP_KEY + APP_SECRET + timestamp);
            LogUtil.error(String.format("集控接口请求参数：url={%s}, timestamp={%s}, accessToken={%s}", PLAN_SYNPERSON_ZS_URL, timestamp, accessToken));
//            String responseStr = HttpRequest.post("http://30986959.r10.cpolar.top/scada/api/base/equ-user")
            String responseStr = HttpRequest.post(PLAN_SYNPERSON_ZS_URL)
                    .header("X-App-Key", APP_KEY)
//                    .header("X-Account", ACCOUNT)
                    .header("X-Access-Token", accessToken)
                    .header("X-Timestamp", String.valueOf(timestamp))
                    .header("ClientId", CLIENT_ID)
                    .header("OperationCode", SYNPERSON_OPERATION_CODE)
                    .body(JSONObject.toJSONString(list))
                    .timeout(HTTP_TIMEOUT)
                    .execute()
                    .body();
            if (responseStr == null) {
                throw new Exception("集控接口响应为空");
            }
            JSONObject response = JSON.parseObject(responseStr);
            LogUtil.error("集控接口响应：{}", response);
            String code = response.getString("code");
            if (!"0".equals(code)) {
                throw new Exception(String.format("集控接口调用失败：%s", response.toJSONString()));
            }
        } catch (Exception e) {
            LogUtil.error(String.format("集控接口调用异常：%s", e.getMessage()));
        }
    }
}
