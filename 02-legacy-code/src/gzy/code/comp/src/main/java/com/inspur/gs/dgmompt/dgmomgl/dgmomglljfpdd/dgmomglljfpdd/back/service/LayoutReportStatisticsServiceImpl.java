package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service;

import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.ApsReport;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.ComponentFinish;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.InterfaceConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.UnitStatistics;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils.HttpClientUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.utils.UrlConstant;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: ComponentOrderServiceImpl
 * @projectName code
 * @Description
 * @date 2023年06月19日 16:52
 */
public class LayoutReportStatisticsServiceImpl extends BaseService {

    private Logger logger = LoggerFactory.getLogger(LayoutReportStatisticsServiceImpl.class);
    private static final LayoutReportStatisticsServiceImpl singleton = new LayoutReportStatisticsServiceImpl();

    private LayoutReportStatisticsServiceImpl() {
    }

    public static LayoutReportStatisticsServiceImpl getInstance() {
        return singleton;
    }

    /**
     * 部件：
     * 排料统计、完工统计
     *
     * @param unitStatistics
     */
    public void postUnitStatistics(List<UnitStatistics> unitStatistics) {
        logger.error("部件完成统计开始...");
        if (CollectionUtils.isEmpty(unitStatistics)) {
            logger.error("部件完成统计结束...");
            return;
        }
        HttpClientUtils.post(getUrlByCode(UrlConstant.POST_COMPONENT), createHeaders(UrlConstant.ClientId, UrlConstant.POST_COMPONENT), unitStatistics);
        logger.error("部件完成统计结束...");
    }

    /**
     * APS零件排产完成统计
     *
     * @param apsReports
     */
    public void apsReportStatistics(List<ApsReport> apsReports) {
        logger.error("APS部件完成统计开始...");
        if (CollectionUtils.isEmpty(apsReports)) {
            logger.error("APS部件完成统计完成...");
            return;
        }
        HttpClientUtils.post(getUrlByCode(UrlConstant.POST_ORDER_FULT_RATE), createHeaders(UrlConstant.ClientId, UrlConstant.POST_ORDER_FULT_RATE), apsReports);
        logger.error("部件完成统计完成...");
    }

    /**
     * 零件：
     * 排料统计、完工统计(排料统计:plan:排料数,real:0;完工统计:plan:0,real:完工数)
     * {
     * "line_id":"",//工作站ID（长管线、短管线、大管线）
     * "yearmonth":"2023-01",//月份(1-12月)在生产零件统计真实月份（下计划时间）
     * "plan":1000,//零件计划量：APS下发作为统计零件
     * "real":800,//零件完成量(1-12月)：有待讨论，集控零件全部报工后返回完成零件数量
     * "type":"长管"//管子类型（长管、短管、大管
     * }
     *
     * @param componentLayoutReportData
     */
    public void postPartStatistics(List<ComponentFinish> componentLayoutReportData) {
        logger.error("零件完成统计开始...");
        if (CollectionUtils.isEmpty(componentLayoutReportData)) {
            return;
        }
        List<ComponentFinish> req = new ArrayList<>();
        Map<String, List<ComponentFinish>> group = componentLayoutReportData.stream().filter(x -> !StringUtils.isEmpty(x.getLine_id()) && !StringUtils.isEmpty(x.getYearmonth())).collect(Collectors.groupingBy(x -> x.getLine_id() + ";" + x.getYearmonth()));
        group.forEach((k, v) -> {
            ComponentFinish componentFinish = new ComponentFinish();
            ComponentFinish one = v.get(0);
            BeanUtils.copyProperties(one, componentFinish);
            String[] split = k.split(";");

            componentFinish.setLine_id(split[0]);
            componentFinish.setYearmonth(split[1]);

            componentFinish.setPlan(v.stream().filter(x->x.getPlan() != null).mapToInt(ComponentFinish::getPlan).sum());
            componentFinish.setReal(v.stream().filter(x->x.getReal() != null).mapToInt(ComponentFinish::getReal).sum());
            req.add(componentFinish);
        });

        HttpClientUtils.post(getUrlByCode(UrlConstant.POST_PART_STATISTICS), createHeaders(UrlConstant.ClientId, UrlConstant.POST_PART_STATISTICS), req);
        logger.error("零件完成统计结束...");
    }

    private Map<String, String> createHeaders(String clientId, String operationCode) {
        Map<String, String> headers = new HashMap<>();
        headers.put("ClientId", clientId);
        headers.put("OperationCode", operationCode);
        return headers;
    }

    public String getUrlByCode(String urlCode) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String bql = "select a.id id, a.code code, a.host host, a.remark remark, a.uri uri from InterfaceConfig.InterfaceConfig a where a.CODE = @code";
            List<InterfaceConfig> resultList = getBqlExecuter().executeSelectStatement(bql, Arrays.asList("fbef3944-3047-42f3-83ae-f79e0f656ba6"), new BaseConvertToList<InterfaceConfig>() {
            }, new IDbParameter[]{getBqlExecuter().makeInParam("code", urlCode)});
            if (resultList.size() == 1) {
                InterfaceConfig interfaceConfig = resultList.get(0);
                return interfaceConfig.getHost() + interfaceConfig.getUri();
            } else {
                throw new RuntimeException("通过urlCode[" + urlCode + "],查询第三方接口配置出错!");
            }
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }
}
