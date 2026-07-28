package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo.MainListDataVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.vo.TeamGroupUserInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.digitalTwin.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.digitalTwin.LayoutReportStatisticsServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.digitalTwin.UnitStatistics;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.sysmanager.api.data.user.User;
import io.iec.edp.caf.sysmanager.api.manager.user.UserManager;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * @Author sym
 * @name PublicStatisticsMethods
 * @title PublicStatisticsMethods.java
 * @Date 2024:01:22 16:45:30
 **/
public class PublicStatisticsMethods extends BaseService {

    private static final PublicStatisticsMethods singleton = new PublicStatisticsMethods();

    private PublicStatisticsMethods() {
    }

    public static PublicStatisticsMethods getInstance() {
        return singleton;
    }

    /**
     * 部件统计接口
     *
     * @param componentOrderIds
     * @return
     */
    public String postPartStatistics(List<String> componentOrderIds) {
        List<UnitStatistics> partsList = new ArrayList<>();
        for (String componentOrderId : componentOrderIds) {
            String partIdSql = new ReportingWorkSql().getPartIdSql(componentOrderId.contains("/") ? componentOrderId.split("/")[0] : componentOrderId);
            List<String> refIds = Arrays.asList(EntityIdEnum.COMPONENTORDERMETAID.getMetaId(), EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
            //部件订单id
            Object o = getBqlExecuter().executeScalar(partIdSql, refIds);
            if (o == null) {
                return "500";
            }
            String componentOrderSql = new ReportingWorkSql().getComponentOrderSql(o.toString());
            //部件订单下所有零件订单
            List<DynamicResultRow> count = getBqlExecuter().executeSelectStatement(componentOrderSql, refIds);
            componentOrderSql = componentOrderSql + " AND ORDERSTATUS = 2 ";
            //部件订单下已完成的零件订单
            List<DynamicResultRow> count1 = getBqlExecuter().executeSelectStatement(componentOrderSql, refIds);
            String dispatcherOrderSql = new ReportingWorkSql().getDispatcherOrderSql(o.toString());
            List<DynamicResultRow> count2 = getBqlExecuter().executeSelectStatement(dispatcherOrderSql, refIds);
            if (count.size() > 0 && count1.size() > 0 && count1.size() == count.size()) {
                //部件统计接口
                UnitStatistics unitStatistics = new UnitStatistics();
                unitStatistics.setLine_id(componentOrderId.contains("/") ? componentOrderId.split("/")[1] : "");
                unitStatistics.setPlan(1);
                unitStatistics.setReal(1);
                unitStatistics.setOutput(count2.size());
                LocalDate currentDate = LocalDate.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
                String currentYearMonth = currentDate.format(formatter);
                unitStatistics.setYearmonth(currentYearMonth);
                partsList.add(unitStatistics);
            }
        }
        if (!CollectionUtil.isEmpty(partsList)) {
            try {
                LayoutReportStatisticsServiceImpl.getInstance().postUnitStatistics(partsList);
            } catch (Exception e) {
                e.printStackTrace();
                return "500";
            }
        }
        return "200";
    }

    /**
     * 封装数据
     *
     * @param dispatcherOrderId
     * @param reportingWorkers
     * @return
     */
    public List<Object> encapsulatingData(String dispatcherOrderId, List<String> reportingWorkers) {
        List<Object> res = new ArrayList<>();
        HashMap<String, String> map = new HashMap<>();
        map.put("dispatchorderid", dispatcherOrderId);
        String str = formatReportingWorker(reportingWorkers);
        map.put("reportingworker", str);
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());
        map.put("reportworktime", date);
        res.add(map);
        return res;
    }

    /**
     * 格式化人员
     *
     * @param reportingWorkers
     * @return
     */
    public String formatReportingWorker(List<String> reportingWorkers) {
        if (reportingWorkers.size() == 0) {
            return "";
        }
        String res = "";
        for (String s : reportingWorkers) {
            if (s.length() < 36) {
                res += s + ",";
            } else {
                UserManager userManager = SpringBeanUtils.getBean(UserManager.class);
                User user = userManager.getUser(s);
                if (user == null) {
                    continue;
                } else {
                    res += user.getName() + ",";
                }
            }
        }
        return res.substring(0, res.length() - 1);
    }

    /**
     * 报工信息同步给光明（报表用）
     *
     * @param
     * @throws UnsupportedEncodingException
     */
    public String pushReportWorkDataToGM(List<Object> list) throws UnsupportedEncodingException {
        String url = "http://localhost:5200/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/recordsDispatchOrderReportWorkPersonnelandTime";
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("Accept-Language", "zh-CHS")
                .header("X-ECC-Current-Tenant", "921184")
                .header("Connection", "keep-alive")
                .header("Accept-Encoding", "gzip,deflate,br")
                .header("Accept", "*/*")
                .body(JSONObject.toJSONString(list))
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        return code;
    }

    public List<TeamGroupUserInfoVo> getTeamGroupUserInfo() {
        String userId = CAFContext.current.getCurrentSession().getUserId();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String sql = getTeamGroupUserInfoSql(userId);
        List<TeamGroupUserInfoVo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<TeamGroupUserInfoVo>() {
        });
        return result;
    }

    private String getTeamGroupUserInfoSql(String userId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " b.ID TEAMID, " +
                " b.MOMTEAMNAME, " +
                " a.MOMEMPLOYEEID USERID, " +
                " u.NAME_CHS USERNAME " +
                " FROM " +
                " DGMOMPTDGMOMGLHQYBZGL b  " +
                " LEFT JOIN DGMOMPTABOUTUSERS a ON b.ID = a.PARENTID  " +
                " LEFT JOIN GSPUSER u ON a.MOMEMPLOYEEID = u.ID  " +
                " WHERE " +
                " b.MOMDATASTATE = 0 " +
                " AND a.MOMDATASTATE = 0 " +
                " AND a.MOMEMPLOYEEID = '" + userId + "' ");
        return sb.toString();
    }



}
