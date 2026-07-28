package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.bzgllist_frm.voactions;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.utils.Sm3Tools;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.*;

/**
 * 101机加新增修改班组人员后同步至集控
 */
public class SynTeamPersonDataToJKVOAction extends AbstractFSAction<VoidActionResult> {

    public SynTeamPersonDataToJKVOAction() {

    }

    private static final String APP_KEY = "mom_q7n3xk2b9fwt";
    private static final String APP_SECRET = "A9cF27bD84eK31pQf6R2tB9xD3qL7mWs";
    private static final String ACCOUNT = "wms";
    private static final String CLIENT_ID = "com.dec.mfg.mom";

    //===================================同步班组人员信息======================================
    private static final String PLAN_SYNTEAMPERSON_CS_URL = "https://dg101jj-ead.35lz.com/scada/api/base/team-staff";
    private static final String PLAN_SYNTEAMPERSON_ZS_URL = "http://10.86.18.98:8080/scada/api/base/team-staff";
    private static final String SYNTEAMPERSON_OPERATION_CODE = "com.dec.mfg.scada.api.team_staff";
    private static final int HTTP_TIMEOUT = 5000;

    @Override
    public void execute() {
        ILcpFactory lcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp bzLcp = lcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
        String sql = " select\n" +
                "    ID\n" +
                "from DGMOMPTDGYJYLINEMANAGEMENT\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMLINENAME like '%机加%' ";
        EntityFilter filter = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        FilterCondition condition = new FilterCondition(0, "MomAssociatedFactory", ExpressCompareType.Equal, "27c506db-db09-4e6d-a44e-02eaa9eb41e6", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition condition1 = new FilterCondition(0, "MomProductionLine", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(condition);
        list.add(condition1);
        filter.addFilterConditions(list);
        List<IEntityData> teamList = bzLcp.query(filter);
        if (!CollectionUtils.isEmpty(teamList)) {
            List<Map<String, Object>> resList = new ArrayList<>();
            for (IEntityData teamData : teamList) {
                EntityFilter filter1 = new EntityFilter();
                FilterCondition userCondition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, teamData.getID(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter1.addFilterCondition(userCondition);
                List<IEntityData> aboutUsers = bzLcp.query("AboutUsers", filter1);
//                IEntityDataCollection aboutUsers = teamData.getChilds().get("AboutUsers");
                Map<String, Object> teamMap = new HashMap<>();
                teamMap.put("Id", teamData.getID());
                teamMap.put("Code", teamData.getValue("MomTeamCode"));
                teamMap.put("Name", teamData.getValue("MomTeamName"));
                teamMap.put("ProcessId", null);
                teamMap.put("ProcessName", null);
                teamMap.put("Status", "0");
                teamMap.put("Remark", null);
                if (!CollectionUtils.isEmpty(aboutUsers)) {
                    List<Map<String, Object>> personList = new ArrayList<>();
                    for (IEntityData user : aboutUsers) {
                        Object id = ((AssociationInfo) user.getValue("MomEmployeeID")).getValue("MomEmployeeID");
                        Object name = ((AssociationInfo) user.getValue("MomEmployeeID")).getValue("MomEmployeeID_Name");
                        Map<String, Object> personMap = new HashMap<>();
                        personMap.put("PersonID", id);
                        personMap.put("PersonName", name);
                        personList.add(personMap);
                    }
                    teamMap.put("TeamPerson", personList);
                    resList.add(teamMap);
                }
                synControlApi(resList);
            }
        }
    }

    private void synControlApi(List<Map<String, Object>> resList) {
        try {
            long timestamp = new Date().getTime() / 1000L;
            String accessToken = Sm3Tools.Sm3EncryptText(APP_KEY + APP_SECRET + timestamp);
            LogUtil.error(String.format("集控接口请求参数：url={%s}, timestamp={%s}, accessToken={%s}", PLAN_SYNTEAMPERSON_ZS_URL, timestamp, accessToken));
//            String responseStr = HttpRequest.post("http://30986959.r10.cpolar.top/scada/api/base/team-staff")
            String responseStr = HttpRequest.post(PLAN_SYNTEAMPERSON_ZS_URL)
                    .header("X-App-Key", APP_KEY)
//                    .header("X-Account", ACCOUNT)
                    .header("X-Access-Token", accessToken)
                    .header("X-Timestamp", String.valueOf(timestamp))
                    .header("ClientId", CLIENT_ID)
                    .header("OperationCode", SYNTEAMPERSON_OPERATION_CODE)
                    .body(JSONObject.toJSONString(resList))
//                    .timeout(HTTP_TIMEOUT)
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
