package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.front.gcjmhqygzzxwhs_frm.voactions;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import lombok.SneakyThrows;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/**
 * 推送工作中心数据到scada
 */
public class pushDataVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;

    public pushDataVOAction(String mainId) {

        this.mainId = mainId;
    }

    @SneakyThrows
    @Override
    public void execute() {
        IEntityData data = this.getLcp().retrieve(mainId).getData();
        Map<String,Object> res = new HashMap<>();
        Map<String, String> map = new HashMap<>();
        map.put("Code", data.getValue("MomWorkCenterCode").toString());
        map.put("Name", data.getValue("MomWorkCenterName").toString());
        map.put("Type", data.getValue("MomWorkCenterType").toString().equals("0") ? "机器人工作中心" : "人工工作中心");
        String area = ((AssociationInfo) data.getValue("MomMomAssociatedArea")).getValue("MomMomAssociatedArea_MomAreaName").toString();
        map.put("Area", area);
        res.put("workcenters",map);
        String code = pushData(res);
        if (!code.equals("100")) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "数据保存成功，推送数据失败！", null,
                    ExceptionLevel.Warning, true);
        }
    }

    /**
     * 推送数据到scada 103
     *
     * @param map
     * @throws UnsupportedEncodingException
     */
    public String pushData(Map<String, Object> map) throws UnsupportedEncodingException {
        //esb
        String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.103.PostWorkCenterInfo";
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.mdc.103.PostWorkCenterInfo")
                .body(JSONObject.toJSONString(map))
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        return code;
    }
}
