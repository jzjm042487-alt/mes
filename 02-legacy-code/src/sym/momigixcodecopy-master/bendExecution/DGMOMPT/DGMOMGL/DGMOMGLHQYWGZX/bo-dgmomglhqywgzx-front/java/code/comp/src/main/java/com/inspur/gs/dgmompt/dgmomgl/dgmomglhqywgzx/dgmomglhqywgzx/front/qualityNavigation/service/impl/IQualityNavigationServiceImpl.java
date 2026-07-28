package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.service.impl;

import com.alibaba.fastjson.JSON;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.LcpUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.entity.FirstFloorQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.query.SummaryQualityDataQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.service.IQualityNavigationService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.*;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @name IQualityNavigationServiceImpl
 * @title null.java
 * @Date 2024:10:16 09:09:57
 **/
@Service
public class IQualityNavigationServiceImpl extends BaseService implements IQualityNavigationService {
    @Override
    public IBqlExecuter getBqlExecuter() {
        super.getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        return super.getBqlExecuter();
    }

    private final static String BASEGENERATEREPORTURL_ZS = "http://10.81.132.33:5200/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/generateReport";
    private final static String BASEGENERATEREPORTURL_CS = "http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/generateReport";
    private final static String BASEREVOKEREPORTURL_ZS = "http://10.81.132.33:5200/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/revokeReport";
    private final static String BASEREVOKEREPORTURL_CS = "http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/revokeReport";
    private final static String ZLCLHZMX_CODE = "DGMOMGLSYMZLZLHZMX";
    public static final List<String> ZLCLHZMX_CODES;

    private static final Set<String> FORM_104NAMES = new HashSet<>();

    static {
        List<String> nodeCodes = new ArrayList<>();
        nodeCodes.add(ZLCLHZMX_CODE);
        ZLCLHZMX_CODES = Collections.unmodifiableList(nodeCodes);

        FORM_104NAMES.add("气密、氦检漏检查记录");
        FORM_104NAMES.add("104-热处理检验报告");
        FORM_104NAMES.add("104-管板检查记录");
        FORM_104NAMES.add("104-压力试验报告");
        FORM_104NAMES.add("104-环缝错边量、棱角度检查记录");
        FORM_104NAMES.add("104-容器封头检查记录");
        FORM_104NAMES.add("104-压力容器内部清洁度检查记录");
        FORM_104NAMES.add("胀接检查记录");
        FORM_104NAMES.add("104-锥节检查记录");
        FORM_104NAMES.add("104-机械加工零件检查记录");
        FORM_104NAMES.add("104-压力容器完工检查记录");
        FORM_104NAMES.add("104-泄漏检测报告");
        FORM_104NAMES.add("104-压力容器硬度检查记录");
        FORM_104NAMES.add("104-焊接试板检查记录表");
        FORM_104NAMES.add("104-涂装质量检验报告");
        FORM_104NAMES.add("104-ASME产品压力试验报告");
        FORM_104NAMES.add("104-十、力学性能及弯曲性能检验");
        FORM_104NAMES.add("104-容器筒节检查记录");
        FORM_104NAMES.add("手工焊受压或主要受力焊缝质量记录表");
        FORM_104NAMES.add("自动焊焊接过程质量记录表");
    }

    /**
     * 第一层根据工号部件号查询列表
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberOne(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = getListByGHAndPartNumberSql(firstFloorQuery);
            String countSql = " select COUNT(1) COUNT " +
                    "from qcinfo\n" +
                    "where 1=1\n" +
                    " " + ((firstFloorQuery.getJobNumber() == null || "".equals(firstFloorQuery.getJobNumber())) ? "" : " and qcinfo.jobnumber LIKE '%" + firstFloorQuery.getJobNumber() + "%'\n") +
                    " " + ((firstFloorQuery.getPartNumber() == null || "".equals(firstFloorQuery.getPartNumber())) ? "" : " and qcinfo.partdrawing LIKE '%" + firstFloorQuery.getPartNumber() + "%'\n");
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    /**
     * 第二层根据工号部件号查询列表
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberTwo(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = getListByGHAndPartNumberTwoSql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        });
    }

    /**
     * 第二层根据工号部件号查询列表
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberThree(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            if (firstFloorQuery.getQcName().equals("102热处理检验报告")) {
                String ghAndPartNumberThreeSql = getListByGHAndPartNumberThreeSql(firstFloorQuery);
                List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberThreeSql, new BaseConvertToList<FirstFloorVo>() {
                });
                return Result.OK(result, "查询成功");
            } else {
                String str = " select wqt.ID                 ID,\n" +
                        "       wqt.JOBNUMBER          JOBNUMBER,\n" +
                        "       wqt.PARTDRAWINGNUMBER  PARTDRAWING,\n" +
                        "       wqt.PDRAWINGNUMBER     DRAWING,\n" +
                        "       wqt.QCFORMTEMPLATENAME QCNAME,\n" +
                        "       wqt.ASSEMBLYBATCHNO    BATCHNO,\n" +
                        "       wqt.CURRENTWORKER      REPORTER,\n" +
                        "       wqt.QUALIFIED          RESULT,\n" +
                        "       TO_CHAR(qcrc.REPORTTIME,'YYYY-MM-DD HH24:MI:SS.FF') REPORTTIME,\n" +
                        "       (case\n" +
                        "           when wqt.QUALIFIED = '1' or wqt.QUALIFIED = '0' then 1\n" +
                        "           else 0 end )      status\n" +
                        "from DGMOMPTWELDQCTASK wqt\n" +
                        "         left join DGMOMPTDISPATCHORDER mdo on wqt.DISPATCHORDERID = mdo.ID\n" +
                        "         left join DGMOMPTCOMPONENTBATCHORDER mcob on mdo.BATCHCOMPONENTORDERID = mcob.ID\n" +
                        "    and (mcob.LJLB = '管屏' or mcob.LJLB = '管件' or mcob.LJLB is null)\n" +
                        "         left join DGMOMPTQCREPORTRECORD qcrc on wqt.ID = qcrc.REPORTSOURCEID\n" +
                        "where wqt.BASEMETAL is null\n" +
                        "  and wqt.MOMWORKSHOPID = '" + EntityIdEnum.WORK_SHOP_ID_102.getMetaId() + "'\n" +
                        "  and wqt.JOBNUMBER = '" + firstFloorQuery.getJobNumber() + "'\n" +
                        "  and wqt.PARTDRAWINGNUMBER = '" + firstFloorQuery.getPartNumber() + "'\n" +
                        "  and wqt.QCFORMTEMPLATENAME ='" + firstFloorQuery.getQcName() + "'\n" +
                        "  AND wqt.PDRAWINGNUMBER NOT LIKE '%MX%' \n" +
                        "  and (" +
                        "       (wqt.QCFORMTEMPLATENAME = '102涂装质量检验报告' and wqt.packageNoId is not null) or\n" +
                        "       (wqt.QCFORMTEMPLATENAME not in ('102涂装质量检验报告', '102热处理装炉自检')))\n" +
                        "  order by\n" +
                        "    wqt.JOBNUMBER,\n" +
                        "    wqt.PARTDRAWINGNAME,\n" +
                        "    wqt.PDRAWINGNUMBER,\n" +
                        "    TO_NUMBER(SUBSTR(NVL(wqt.ASSEMBLYBATCHNO,'0#'), 0, INSTR(NVL(wqt.ASSEMBLYBATCHNO,'0#'),'#')-1)) ASC,\n" +
                        "    wqt.QCFORMTEMPLATENAME";
                List<FirstFloorVo> res = getBqlExecuter().executeSelectStatement(str, new BaseConvertToList<FirstFloorVo>() {
                });
                return Result.OK(res, "查询成功");
            }
        });
    }

    /**
     * 归档  取消归档
     *
     * @param placeOnFileVo
     * @return
     */
    @Override
    public Result<?> placeOnFile(PlaceOnFileVo placeOnFileVo) {
        if (placeOnFileVo == null) {
            return Result.error("请选择需要操作的数据！");
        }
        return SessionUtils.executeMethod(() -> {
            String cookies = CookieUtils.getCookies();
            if ("0".equals(placeOnFileVo.getFlag())) {
                return revokeReport(placeOnFileVo, cookies);
            } else {
                return generateReport(placeOnFileVo, cookies);
            }
        });
    }

    /**
     * 撤回
     *
     * @param placeOnFileVo
     * @param cookies
     * @return
     */
    private Result<?> revokeReport(PlaceOnFileVo placeOnFileVo, String cookies) {
        String sql = getPlaceOnFile(placeOnFileVo);
        List<FirstFloorVo> result = executeQuery(sql);
        if (result.isEmpty()) {
            return Result.error("操作失败，未查询到质检任务数据！" + sql);
        }
        List<String> ids = result.stream().map(FirstFloorVo::getID).collect(Collectors.toList());
        SendHttpUtil.sendHttpPost(IpConfig.IsFormalEnvironment() ? BASEREVOKEREPORTURL_ZS : BASEREVOKEREPORTURL_CS, ids, cookies, null);
        return Result.OK("撤回成功");
    }

    /**
     * 归档
     *
     * @param placeOnFileVo
     * @param cookies
     * @return
     */
    private Result<?> generateReport(PlaceOnFileVo placeOnFileVo, String cookies) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String sql = buildSql(placeOnFileVo);
        if ("".equals(sql)) {
            return Result.error("沒有匹配的表单名称，无法生成sql！");
        }
        List<FirstFloorVo> result = executeQuery(sql);
        if (result.isEmpty()) {
            return Result.error("未找到相关任务数据！");
        }
        Set<String> specialQcNames = new HashSet<>(Arrays.asList(
                "102光谱检查记录",
                "102正面完工检查",
                "102管子水压记录",
                "102-DG-管子水压记录",
                "102-DG-管子水压、通球记录"
        ));
        Optional.ofNullable(placeOnFileVo.getQcName())
                .ifPresent(qcName -> {
                    if (specialQcNames.contains(qcName)) {
                        List<String> ids = result.stream()
                                .map(FirstFloorVo::getID)
                                .collect(Collectors.toList());
                        SendHttpUtil.sendHttpPost(IpConfig.IsFormalEnvironment() ? BASEGENERATEREPORTURL_ZS : BASEGENERATEREPORTURL_CS, ids, cookies, null);
                    } else {
                        result.forEach(data -> {
                            String url = buildReportUrl(qcName, data);
                            String s = SendHttpUtil.sendHttpPost(url, Collections.singletonList(data.getID()), cookies, null);
                            LogUtil.error(String.format("质量导航菜单归档请求生成审批任务结果返回%s", s));
                        });
                    }
                });
        return Result.OK("归档成功！");
    }

    /**
     * 构建sql
     *
     * @param placeOnFileVo
     * @return
     */
    private String buildSql(PlaceOnFileVo placeOnFileVo) {
        String sql = "";
        if (placeOnFileVo.getQcName().equals("101热处理报告")) {
            sql = " select distinct r.MOMQCTASKIDZJ ID,MOMFURNACEBATCH \n" +
                    "from DGMOMPTDGMOMGLSYMRCLLCB r\n" +
                    "         left join DGMOMPTDGMOMGLSYMRCLLCMXB rm on rm.PARENTID = r.ID\n" +
                    "         left join DGMOMPTDGMOMGLLJEJKGLXBK x on x.ID = rm.MOMXBKID\n" +
                    "where x.MOMDATASTATE = 0\n" +
                    "  and r.MOMDATASTATE = 0\n" +
                    "  and r.MOMQCTASKIDZJ is not null\n" +
                    "  and x.MOMJOBNUMBER = '" + placeOnFileVo.getJobNumber() + "'\n" +
                    "  and x.MOMCOMPONENTDRAWINGNO = '" + placeOnFileVo.getPartDrawing() + "' ";
        }
        if (placeOnFileVo.getQcName().equals("102热处理检验报告")) {
            sql = " SELECT DISTINCT\n" +
                    " r.MOMQCTASKIDZJ ID,\n" +
                    " MOMFURNACEBATCH\n" +
                    "FROM\n" +
                    " DGMOMPTDGMOMGLSYMRCLLCB r\n" +
                    " LEFT JOIN DGMOMPTDGMOMGLSYMRCLLCMXB rm ON rm.PARENTID = r.ID\n" +
                    " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK x ON x.ID = rm.MOMXBKID\n" +
                    " LEFT JOIN DGMOMPTWELDQCTASK T ON T.ID =r.MOMQCTASKIDZJ\n" +
                    "WHERE\n" +
                    " x.MOMDATASTATE = 0 \n" +
                    " AND r.MOMDATASTATE = 0 \n" +
                    " AND r.MOMQCTASKIDZJ IS NOT NULL \n" +
                    " AND x.MOMJOBNUMBER = '" + placeOnFileVo.getJobNumber() + "' \n" +
                    " AND x.MOMCOMPONENTDRAWINGNO = '" + placeOnFileVo.getPartDrawing() + "'\n" +
                    " AND T.TASKSTATUS IN ('3','4')\n" +
                    " AND T.PARTDRAWINGNUMBER = '" + placeOnFileVo.getPartDrawing() + "' ";
        }
        if (placeOnFileVo.getQcName().equals("101水压试验报告")) {
            sql = " SELECT t.ID,\n" +
                    "       t.PACKAGENO                momfurnacebatch\n" +
                    "FROM DGMOMPTWELDQCTASK t\n" +
                    "         left join DGMOMPTDISPATCHORDER x on t.DISPATCHORDERID = x.id\n" +
                    "         LEFT JOIN DGMOMPTQCTYPEINRESULT b ON b.QCRELATIONID = t.id and b.QCITEMNAME = '结论'\n" +
                    "         left join DGMOMPTQCREPORTRECORD re on re.REPORTSOURCEID = t.ID\n" +
                    "WHERE t.QCFORMTEMPLATENAME = '101水压试验报告'\n" +
                    "  AND t.MOMWORKSHOPID = '" + EntityIdEnum.WORK_SHOP_ID_101.getMetaId() + "'\n" +
                    "  and t.PACKAGENO is not null\n" +
                    "  and t.JOBNUMBER = '" + placeOnFileVo.getJobNumber() + "'\n" +
                    "  and t.PARTDRAWINGNUMBER = '" + placeOnFileVo.getPartDrawing() + "' ";
        }
        if (placeOnFileVo.getQcName().equals("101光谱分析检验报告")) {
            sql = "  SELECT\n" +
                    "  t.ID\n" +
                    " FROM\n" +
                    "  DGMOMPTWELDQCTASK t\n" +
                    "  LEFT JOIN DGMOMPTQCTYPEINRESULT b ON b.QCRELATIONID = t.id \n" +
                    "  AND b.QCITEMNAME = '结论'\n" +
                    "  LEFT JOIN DGMOMPTQCREPORTRECORD re ON re.REPORTSOURCEID = t.ID\n" +
                    "  LEFT JOIN DGMOMPTDISPATCHORDER a ON a.id = t.DISPATCHORDERID \n" +
                    " WHERE\n" +
                    "  t.QCFORMTEMPLATENAME = '" + placeOnFileVo.getQcName() + "' \n" +
                    "  AND t.MOMWORKSHOPID = '" + EntityIdEnum.WORK_SHOP_ID_101.getMetaId() + "' \n" +
                    "  AND t.jobnumber = '" + placeOnFileVo.getJobNumber() + "' \n" +
                    "  AND t.PARTDRAWINGNUMBER = '" + placeOnFileVo.getPartDrawing() + "' \n" +
                    "  and t.TASKSTATUS = '3' ";
        }
        if (placeOnFileVo.getQcName().equals("102光谱检查记录") ||
                placeOnFileVo.getQcName().equals("102正面完工检查") ||
                placeOnFileVo.getQcName().equals("102管子水压记录") ||
                placeOnFileVo.getQcName().equals("102-DG-管子水压记录") ||
                placeOnFileVo.getQcName().equals("102-DG-管子水压、通球记录")) {
            sql = " select wqt.ID                 ID\n" +
                    "from DGMOMPTWELDQCTASK wqt\n" +
                    "         left join DGMOMPTDISPATCHORDER mdo on wqt.DISPATCHORDERID = mdo.ID\n" +
                    "         left join DGMOMPTCOMPONENTBATCHORDER mcob on mdo.BATCHCOMPONENTORDERID = mcob.ID\n" +
                    "    and (mcob.LJLB = '管屏' or mcob.LJLB = '管件' or mcob.LJLB is null)\n" +
                    "         left join DGMOMPTQCREPORTRECORD qcrc on wqt.ID = qcrc.REPORTSOURCEID\n" +
                    "         left join DGMOMPTDGMOMGLSYMRCLLCB rcl on wqt.ID = rcl.MOMQCTASKID\n" +
                    "where wqt.BASEMETAL is null\n" +
                    "  and wqt.MOMWORKSHOPID = '14720016-072c-4752-8a16-d37d1ad866af'\n" +
                    "  and wqt.JOBNUMBER = '" + placeOnFileVo.getJobNumber() + "'\n" +
                    "  and wqt.PARTDRAWINGNUMBER = '" + placeOnFileVo.getPartDrawing() + "'\n" +
                    "  and wqt.QCFORMTEMPLATENAME ='" + placeOnFileVo.getQcName() + "'\n" +
                    "  and wqt.TASKSTATUS = '3' and ((wqt.QCFORMTEMPLATENAME = '102热处理装炉自检' and rcl.ID is not null) or\n" +
                    "       (wqt.QCFORMTEMPLATENAME = '102涂装质量检验报告' and wqt.packageNoId is not null) or\n" +
                    "       (wqt.QCFORMTEMPLATENAME not in ('102涂装质量检验报告', '102热处理装炉自检')))\n" +
                    "order by\n" +
                    "    wqt.JOBNUMBER,\n" +
                    "    wqt.PARTDRAWINGNAME,\n" +
                    "    wqt.PDRAWINGNUMBER,\n" +
                    "    substr(nvl(wqt.ASSEMBLYBATCHNO,'0#'),0,instr(nvl(wqt.ASSEMBLYBATCHNO,'0#'),'#')-1),\n" +
                    "    wqt.QCFORMTEMPLATENAME ";
        }
        return sql;
    }

    /**
     * 执行查询
     *
     * @param sql
     * @return
     */
    private List<FirstFloorVo> executeQuery(String sql) {
        return getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<FirstFloorVo>() {
        });
    }


    /**
     * 构建请求地址
     *
     * @param qcName
     * @param data
     * @return
     */
    private String buildReportUrl(String qcName, FirstFloorVo data) {
        if ("101光谱分析检验报告".equals(qcName) || "102光谱检查记录".equals(qcName)
                || "102正面完工检查".equals(qcName) || "102管子水压记录".equals(qcName) || "102-DG-管子水压记录".equals(qcName)
                || "102-DG-管子水压、通球记录".equals(qcName) || "103压力试验报告（常规）".equals(qcName)
                || qcName.equals("103水冷壁完工检查记录") || qcName.equals("103光谱分析检验报告") || qcName.equals("103管端尺寸检测记录")
                || qcName.equals("103管子硬度检查记录") || qcName.equals("103管子硬度值检测记录")
                || qcName.equals("103弯管检查记录") || qcName.equals("103管子壁厚检测记录")
        ) {
            return IpConfig.IsFormalEnvironment() ? BASEGENERATEREPORTURL_ZS : BASEGENERATEREPORTURL_CS;
        }
        return (IpConfig.IsFormalEnvironment() ? BASEGENERATEREPORTURL_ZS : BASEGENERATEREPORTURL_CS) + "/" + data.getMomfurnacebatch();
    }

    /**
     * 根据表单名称查询表单url
     *
     * @param qcName
     * @return
     */
    @Override
    public Result<?> getQcFormUrl(String qcName, String cjId) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getQcFormUrlSql(qcName, cjId);
            Object o = getBqlExecuter().executeScalar(sql);
            Map<String, Object> map = new HashMap<>();
            map.put("url", o);
            return Result.OK(map, "查询成功");
        } catch (Exception e) {
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getQcFormUrlSql(String qcName, String cjId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select REPORTURL\n" +
                "from DGMOMPTQCFORMTEMPLATE\n" +
                "where NAME = '" + qcName + "'\n");
        if (isNotBlank(cjId) && !cjId.equals(EntityIdEnum.WORK_SHOP_ID_201.getMetaId())) {
            sb.append("  and MOMWORKSHOPID = '" + cjId + "'\n");
        }else {
            sb.append("  and MOMWORKSHOPID IN ('27c506db-db09-4e6d-a44e-02eaa9eb41e6','afcd26b9-4103-485f-8c31-12ea8964feed')\n");
        }
        sb.append("  and ROWNUM = 1 ");
        return sb.toString();
    }

    /**
     * 第一层根据工号部件号查询列表 101
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberOne101(FirstFloorQuery firstFloorQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String ghAndPartNumberSql = getListByGHAndPartNumber101Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            String countSql = " select COUNT(1) COUNT " +
                    "from QCINFO101\n" +
                    "where 1=1\n" +
                    " " + ((firstFloorQuery.getJobNumber() == null || "".equals(firstFloorQuery.getJobNumber())) ? "" : " and jobnumber LIKE '%" + firstFloorQuery.getJobNumber() + "%'\n") +
                    " " + ((firstFloorQuery.getPartNumber() == null || "".equals(firstFloorQuery.getPartNumber())) ? "" : " and partdrawing LIKE '%" + firstFloorQuery.getPartNumber() + "%'\n");
            Object o = getBqlExecuter().executeScalar(countSql);
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功", o == null ? 0 : Integer.valueOf(o.toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 第二层根据工号部件号查询列表
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberTwo101(FirstFloorQuery firstFloorQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String ghAndPartNumberSql = getListByGHAndPartNumberTwo101Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 第三层根据工号部件号查询列表
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberThree101(FirstFloorQuery firstFloorQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String ghAndPartNumberThreeSql = getListByGHAndPartNumberThree101Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberThreeSql, new BaseConvertToList<FirstFloorVo>() {
            });
            return Result.OK(result, "查询成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 保存质量保证书102
     *
     * @param list
     * @return
     */
    @Override
    public Result<?> saveZLBZS102(List<QualityGuaranteeVo> list) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp zlbzsLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZLBZSMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("参数不能为空！");
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //先判断是否已经生成
            QualityGuaranteeVo qualityGuaranteeVo = list.get(0);
            String sql = pdIsGeneratedSql(qualityGuaranteeVo);
            Object o = getBqlExecuter().executeScalar(sql);
            if (o != null) {
                //先删除相关数据再新增
                String updateSql = getUpdateSql(o.toString());
                getBqlExecuter().executeBqlStatement(updateSql);
                String updateSql1 = " UPDATE DGMOMPTDGMOMGLSYMZLBZSMX\n" +
                        "SET MOMDATASTATE = 1\n" +
                        "WHERE PARENTID = '" + o + "' ";
                getBqlExecuter().executeBqlStatement(updateSql1);

            }
            IEntityData mainData = zlbzsLcp.retrieveDefault();
            ModifyChangeDetail detail = new ModifyChangeDetail(mainData.getID());
            detail.getPropertyChanges().put("MomJobNumber", qualityGuaranteeVo.getJobnumber());
            detail.getPropertyChanges().put("MomPartDrawingNumber", qualityGuaranteeVo.getPartdrawing());
            detail.getPropertyChanges().put("MomPartName", qualityGuaranteeVo.getPartname());
            detail.getPropertyChanges().put("MomJSConditions", qualityGuaranteeVo.getQcname());
            detail.getPropertyChanges().put("MomType", StringConvertUtil.isEmpty(qualityGuaranteeVo.getMomType()) ? "0" : qualityGuaranteeVo.getMomType());
            ArrayList<String> nodeCodes = new ArrayList<>();
            nodeCodes.add("DGMOMGLSYMZLBZSMX");
            ArrayList<String> l = new ArrayList<>();
            l.add(mainData.getID());
            for (QualityGuaranteeVo vo : list) {
                IEntityData childData = zlbzsLcp.retrieveDefaultChild(nodeCodes, l);
                ModifyChangeDetail changeDetail = new ModifyChangeDetail(childData.getID());
                changeDetail.getPropertyChanges().put("MomType", vo.getType() == null ? "0" : vo.getType().toString());
                changeDetail.getPropertyChanges().put("MomMaterial", vo.getMrl());
                changeDetail.getPropertyChanges().put("MomSpecifications", vo.getSpec());
                changeDetail.getPropertyChanges().put("MomDyDh", vo.getDydh());
                changeDetail.getPropertyChanges().put("MomInspectionCode", vo.getQcnos());
                changeDetail.getPropertyChanges().put("MomComponentName", vo.getCompName());
                changeDetail.getPropertyChanges().put("MomMaterialType", vo.getMaterialType());
                detail.addChildChangeSet("DGMOMGLSYMZLBZSMX", changeDetail);
            }
            zlbzsLcp.modify(detail);
            zlbzsLcp.save();
            tran.commit();
            return Result.OK("保存成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("保存失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 查询质量保证书102
     *
     * @param vo
     * @return
     */
    @Override
    public Result<?> getZLBZS102(QualityGuaranteeVo vo) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String zlbzs102Sql = getZLBZS102Sql(vo);
            List<QualityGuaranteeVo> result = getBqlExecuter().executeSelectStatement(zlbzs102Sql, new BaseConvertToList<QualityGuaranteeVo>() {
            });
            if (CollectionUtils.isEmpty(result)) {
                String sql = queryZLBZSYSSJSql(vo);
                result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QualityGuaranteeVo>() {
                });
            }
            return Result.OK(result, "查询成功");
        } catch (Exception e) {
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    @Override
    public Result<?> getMCAndHC103(GetMaterialVo vo) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getMCAndHC103Sql(vo);
            List<GetMaterialVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GetMaterialVo>() {
            });
            LogUtil.error(String.format("查询木材和焊材sql%s", sql));
            return Result.OK(list, "查询成功！");
        });
    }

    private String getMCAndHC103Sql(GetMaterialVo vo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" \n" +
                "WITH BASE_DATAS AS (SELECT DISTINCT CASE\n" +
                "                                        WHEN q.CREATEID = 'CAPP' OR q.CREATEID IS NULL THEN\n" +
                "                                            q.PLMNAME\n" +
                "                                        ELSE q.COMPNAME\n" +
                "                                        END                                           COMPNAME,\n" +
                "                                    q.MRL                                             MOMMATERIAL,\n" +
                "                                    CASE WHEN INSTR(PLMGUIGE, ';') > 0 \n" +
                "                                      THEN SUBSTR(PLMGUIGE, 1, INSTR(PLMGUIGE, ';') - 1) \n" +
                "                                      ELSE PLMGUIGE \n" +
                "                                    END AS MOMSPECIFICATION \n" +
                "                    FROM DGMOMPTDGMOMGLCLFSCGL s\n" +
                "                             LEFT JOIN DGMOMPTDGFGMCOMPONENT q ON q.SSBJGUID = s.SSBJID\n" +
                "                    WHERE q.PLMGUIGE IS NOT NULL\n" +
                "                      and s.HASDELETED = 0\n" +
                "                      and s.MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56'\n" +
                "                      and s.MOMJOBNUMBER = '" + vo.getJobNumber() + "'\n" +
                "                      and s.MOMPARTSDRAWINGNUMBER = '" + vo.getPartNumber() + "'\n" +
                "                      AND (\n" +
                "                            q.COMPNAME LIKE '%内螺纹管%'\n" +
                "                            OR q.COMPNAME LIKE '%管子%'\n" +
                "                            OR q.COMPNAME LIKE '%钢管%'\n" +
                "                            OR q.COMPNAME LIKE '%过渡管%'\n" +
                "                            OR q.COMPNAME LIKE '%套管%'\n" +
                "                            OR q.COMPNAME LIKE '%扁钢%'\n" +
                "                            OR q.COMPNAME LIKE '%钢板%'\n" +
                "                            OR q.COMPNAME LIKE '%耳板%'\n" +
                "                            OR q.COMPNAME LIKE '%刚性梁支撑耳板%'\n" +
                "                            OR q.COMPNAME LIKE '%密封块%'\n" +
                "                            OR q.COMPNAME LIKE '%密封塞块%'\n" +
                "                            OR q.COMPNAME LIKE '%塞块%'\n" +
                "                            OR q.COMPNAME LIKE '%密封板%'\n" +
                "                            OR q.COMPNAME LIKE '%圆钢%'\n" +
                "                            OR q.COMPNAME LIKE '%销钉%'\n" +
                "                            OR q.COMPNAME LIKE '%V型销钉%'\n" +
                "                            OR q.COMPNAME LIKE '%销轴%'\n" +
                "                            OR q.COMPNAME LIKE '%垫片%'\n" +
                "                            OR q.COMPNAME LIKE '%衬垫%'\n" +
                "                            OR q.COMPNAME LIKE '%折板%'\n" +
                "                            OR q.COMPNAME LIKE '%六角螺栓%'\n" +
                "                            OR q.COMPNAME LIKE '%六角螺母%'\n" +
                "                            OR q.COMPNAME LIKE '%螺母%'\n" +
                "                            OR q.COMPNAME LIKE '%螺栓%'\n" +
                "                            OR q.COMPNAME LIKE '%固定块%'\n" +
                "                            OR q.COMPNAME LIKE '%张力板%'\n" +
                "                            OR q.COMPNAME LIKE '%压块%'\n" +
                "                            OR q.COMPNAME LIKE '%压板%'\n" +
                "                            OR q.COMPNAME LIKE '%T型弯头%'\n" +
                "                            OR q.COMPNAME LIKE '%Y型三通%'\n" +
                "                            OR q.COMPNAME LIKE '%穿孔板%'\n" +
                "                            OR q.COMPNAME LIKE '%测点块%'\n" +
                "                            OR q.COMPNAME LIKE '%集热块%'\n" +
                "                            OR q.COMPNAME LIKE '%吊板%'\n" +
                "                            OR q.COMPNAME LIKE '%梳形板%'\n" +
                "                            OR q.COMPNAME LIKE '%梳形弯板%'\n" +
                "                            OR q.COMPNAME LIKE '%防磨板%'\n" +
                "                            OR q.COMPNAME LIKE '%圆弧板%'\n" +
                "                            OR q.COMPNAME LIKE '%圆板%'\n" +
                "                            OR q.COMPNAME LIKE '%半圆板%'\n" +
                "                            OR q.COMPNAME LIKE '%弯板%'\n" +
                "                        )\n" +
                "                    UNION ALL\n" +
                "                    SELECT DISTINCT '管子' COMPNAME,\n" +
                "                                    MOMMATERIAL,\n" +
                "                                    MOMSPECIFICATION\n" +
                "                    FROM DGMOMPTDGMOMGLLXLLDBL\n" +
                "                    WHERE 1 = 1\n" +
                "                      AND WORKSHOPID = 'ba78a506-8f9f-49d3-8632-e548746c7b56'\n" +
                "                        AND MOMJOBNUMBER = '" + vo.getJobNumber() + "' \n" +
                "                        AND MOMPARTDRAWINGNO = '" + vo.getPartNumber() + "'\n" +
                "                    UNION ALL\n" +
                "                    SELECT '焊材' COMPNAME,\n" +
                "                           MOMMATERIAL,\n" +
                "                           MOMSPECIFICATION\n" +
                "                    FROM (SELECT DISTINCT WH.MOMMARK MOMMATERIAL,\n" +
                "                                          WH.MOMMARK MOMSPECIFICATION\n" +
                "                          FROM DGMOMPTDGMOMGLLJJCKGLSLCRK CRK,\n" +
                "                               DGMOMPTLJSLCRKMX CRKMX,\n" +
                "                               DGMOMPTDGMOMGLLJJCKGLJCSJWH WH,\n" +
                "                               DGMOMPTDGMOMGLHQYCZGL CL,\n" +
                "                               DGMOMPTDGMOMGLCLFSCGL SCGL\n" +
                "                          WHERE CRK.ID = CRKMX.PARENTID\n" +
                "                            AND CRKMX.MOMMATERIALID = WH.ID\n" +
                "                            AND WH.MOMMARK = CL.MOMMATERIALQUALITY\n" +
                "                            AND CL.MOMMATERIALTYPE = 0\n" +
                "                            AND CRK.MOMJOBNUMBER = SCGL.MOMJOBNUMBER\n" +
                "                            AND CRK.MOMCOMPONENTDRAWING = SCGL.MOMPARTSDRAWINGNUMBER\n" +
                "                            and SCGL.HASDELETED = 0\n" +
                "                            AND SCGL.MOMWORKSHOPLD = 'ba78a506-8f9f-49d3-8632-e548746c7b56'\n" +
                "                            and SCGL.MOMJOBNUMBER = '" + vo.getJobNumber() + "'\n" +
                "                            and SCGL.MOMPARTSDRAWINGNUMBER = '" + vo.getPartNumber() + "'))\n" +
                " SELECT COMPNAME,\n" +
                "       MOMMATERIAL,\n" +
                "       MOMSPECIFICATION\n" +
                " FROM BASE_DATAS\n" +
                " WHERE 1=1 \n");
        if (!StringConvertUtil.isEmpty(vo.getCOMPNAME())) {
            sb.append(" AND COMPNAME LIKE '%" + vo.getCOMPNAME() + "%'");
        }
        if (!StringConvertUtil.isEmpty(vo.getMOMMATERIAL())) {
            sb.append(" AND MOMMATERIAL LIKE '%" + vo.getMOMMATERIAL() + "%'");
        }
        if (!StringConvertUtil.isEmpty(vo.getMOMSPECIFICATION())) {
            sb.append(" AND MOMSPECIFICATION LIKE '%" + vo.getMOMSPECIFICATION() + "%'");
        }
        return sb.toString();
    }

    /**
     * 第一层根据工号部件号查询列表
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberOne103(FirstFloorQuery firstFloorQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String ghAndPartNumberSql = getListByGHAndPartNumber103Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            String countSql = " select COUNT(1) COUNT " +
                    "from QCINFO103\n" +
                    "where 1=1\n" +
                    " " + ((firstFloorQuery.getJobNumber() == null || "".equals(firstFloorQuery.getJobNumber())) ? "" : " and QCINFO103.jobnumber LIKE '%" + firstFloorQuery.getJobNumber() + "%'\n") +
                    " " + ((firstFloorQuery.getPartNumber() == null || "".equals(firstFloorQuery.getPartNumber())) ? "" : " and QCINFO103.partdrawing LIKE '%" + firstFloorQuery.getPartNumber() + "%'\n");
            Object o = getBqlExecuter().executeScalar(countSql);
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功", o == null ? 0 : Integer.valueOf(o.toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getListByGHAndPartNumber103Sql(FirstFloorQuery queryEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select\n" +
                "    a.jobnumber,\n" +
                "    a.partdrawing,\n" +
                "    a.month,\n" +
                "    a.year,\n" +
                "    a.unreport,\n" +
                "    a.xfqty,\n" +
                "    a.reported,\n" +
                "    a.status\n" +
                "from (select jobnumber,\n" +
                "       partdrawing,\n" +
                "       month,\n" +
                "       year,\n" +
                "       unreport,\n" +
                "       xfqty,\n" +
                "       reported,\n" +
                "       status,\n" +
                "       ROWNUM rn " +
                "from QCINFO103\n" +
                "where 1=1\n" +
                " " + ((queryEntity.getJobNumber() == null || "".equals(queryEntity.getJobNumber())) ? "" : " and QCINFO103.jobnumber LIKE '%" + queryEntity.getJobNumber() + "%'\n") +
                " " + ((queryEntity.getPartNumber() == null || "".equals(queryEntity.getPartNumber())) ? "" : " and QCINFO103.partdrawing LIKE '%" + queryEntity.getPartNumber() + "%'\n") +
                " " + ((queryEntity.getYear() == null || "".equals(queryEntity.getYear())) ? "" : " and QCINFO103.year = '" + queryEntity.getYear() + "'\n") +
                " " + ((queryEntity.getMonth() == null || "".equals(queryEntity.getMonth())) ? "" : " and QCINFO103.month = '" + queryEntity.getMonth() + "'\n") +
                " and ROWNUM <= (" + queryEntity.getCurrentPage() + "  * " + queryEntity.getPageSize() + " ) " +
                " order by QCINFO103.month " +
                "         ) a\n" +
                "where a.rn > ((" + queryEntity.getCurrentPage() + " - 1) * " + queryEntity.getPageSize() + ") ");
        return sb.toString();
    }

    /**
     * 第二层根据工号部件号查询列表
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberTwo103(FirstFloorQuery firstFloorQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String ghAndPartNumberSql = getListByGHAndPartNumberTwo103Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 第三层根据工号部件号查询列表
     *
     * @param firstFloorQuery
     * @return
     */
    @Override
    public Result<?> getListByGHAndPartNumberThree103(FirstFloorQuery firstFloorQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String ghAndPartNumberThreeSql = getListByGHAndPartNumberThree103Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberThreeSql, new BaseConvertToList<FirstFloorVo>() {
            });
            return Result.OK(result, "查询成功");
        } catch (Exception e) {
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getListByGHAndPartNumberThree103Sql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select jobnumber,\n" +
                "       partdrawing,\n" +
                "       id,\n" +
                "       drawing,\n" +
                "       batchno,\n" +
                "       qcname,\n" +
                "       momfurnacebatch,\n" +
                "       reporter,\n" +
                "       TO_CHAR(reporttime, 'YYYY-MM-DD HH24:MI:SS') reporttime,\n" +
                "       result\n" +
                "from QCINFOTHREEVIEW103\n" +
                "where JOBNUMBER = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "  and PARTDRAWING = '" + firstFloorQuery.getPartNumber() + "' " +
                "  AND qcname = '" + firstFloorQuery.getQcName() + "' ");
        return sb.toString();
    }

    /**
     * 归档
     *
     * @param placeOnFileVo
     * @return
     */
    @Override
    public Result<?> placeOnFile103(PlaceOnFileVo placeOnFileVo) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String cookies = CookieUtils.getCookies();

            //撤回
            if (placeOnFileVo.getFlag().equals("0")) {
                String sql = getPlaceOnFile(placeOnFileVo);
                List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<FirstFloorVo>() {
                });
                if (result.isEmpty()) {
                    return Result.error("操作失败，未查询到质检任务数据！" + sql);
                }
                List<String> ids = result.stream().map(FirstFloorVo::getID).collect(Collectors.toList());
                SendHttpUtil.sendHttpPost(IpConfig.IsFormalEnvironment() ? BASEREVOKEREPORTURL_ZS : BASEREVOKEREPORTURL_CS, ids, cookies, null);
            } //归档
            else {
                String sql = getSql(placeOnFileVo);
                if ("".equals(sql)) {
                    throw new Exception("没有匹配的表单名称，无法生成sql！");
                }
                List<FirstFloorVo> result = executeQuery(sql);
                if (result.isEmpty()) {
                    throw new Exception("未找到相关任务数据！sql如下：\n" + sql);
                }
                if (placeOnFileVo.getQcName().equals("103压力试验报告（常规）") || placeOnFileVo.getQcName().equals("103管子硬度值检测记录")
                        || placeOnFileVo.getQcName().equals("103弯管检查记录") || placeOnFileVo.getQcName().equals("103管子壁厚检测记录")) {
                    FirstFloorVo vo = result.get(0);
                    String updateSql = " update DGMOMPTWELDQCTASK\n" +
                            "set TASKSTATUS = '3'\n" +
                            "where ID = '" + vo.getID() + "' ";
                    JpaTransaction tran = JpaTransaction.getTransaction();
                    try {
                        tran.begin(TransactionPropagation.REQUIRED);
                        getBqlExecuter().executeBqlStatement(updateSql);
                        tran.commit();
                    } catch (Throwable e) {
                        tran.rollback();
                        throw new Exception(e.getLocalizedMessage());
                    }
                    String url = buildReportUrl(placeOnFileVo.getQcName(), vo);
                    String s = SendHttpUtil.sendHttpPost(url, Collections.singletonList(vo.getID()), cookies, null);
                } else {
                    for (FirstFloorVo data : result) {
                        String url = buildReportUrl(placeOnFileVo.getQcName(), data);
                        SendHttpUtil.sendHttpPost(url, Collections.singletonList(data.getID()), cookies, null);
                    }
                }
            }
            return Result.OK("归档成功");
        });
    }

    @Override
    public Result<?> getMaterial103(PlaceOnFileVo placeOnFileVo) {
        if (!isNotBlank(placeOnFileVo.getPartDrawing())) {
            return Result.error("部件图号不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getMaterial103Sql(placeOnFileVo);
            List<GetMaterial103Vo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GetMaterial103Vo>() {
            });
            return Result.OK(result, "查询成功！");
        });
    }

    private String getMaterial103Sql(PlaceOnFileVo placeOnFileVo) {
        return " SELECT\n" +
                "  NVL(LJLB, REGEXP_REPLACE(SUBSTR(COMPNAME, INSTR(COMPNAME, ']') + 1), '[0-9;=Lm×δφ].*$', '')) AS COMPNAME,\n" +
                "  MRL,\n" +
                "  REGEXP_REPLACE(\n" +
                "    CASE\n" +
                "      WHEN INSTR(PLMGUIGE, ';') > 0 THEN\n" +
                "        SUBSTR(PLMGUIGE, 1, INSTR(PLMGUIGE, ';') - 1)\n" +
                "      ELSE\n" +
                "        PLMGUIGE\n" +
                "    END,\n" +
                "    '[（(]\\s*正\\s*[)）]|[（(]\\s*反\\s*[)）]',\n" +
                "    ''\n" +
                "  ) AS PLMGUIGE,\n" +
                "  QTY,\n" +
                "  MOMMATERIALTYPE\n" +
                "FROM\n" +
                "  (\n" +
                "    SELECT\n" +
                "      q.COMPNAME,\n" +
                "      q.LJLB,\n" +
                "      q.MRL,\n" +
                "      q.PLMGUIGE spe,\n" +
                "      q.PLMGUIGE,\n" +
                "      q.QTY,\n" +
                "      c.MOMMATERIALTYPE,\n" +
                "      ROW_NUMBER () OVER (\n" +
                "        PARTITION BY REGEXP_REPLACE(SUBSTR(q.COMPNAME, INSTR(q.COMPNAME, ']') + 1), '[δφ0-9;×=Lm].*$', ''),\n" +
                "        REGEXP_REPLACE(\n" +
                "          CASE\n" +
                "            WHEN INSTR(q.PLMGUIGE, ';') > 0 THEN\n" +
                "              SUBSTR(q.PLMGUIGE, 1, INSTR(q.PLMGUIGE, ';') - 1)\n" +
                "            ELSE\n" +
                "              q.PLMGUIGE\n" +
                "          END,\n" +
                "          '（正）|（反）|\\(正\\)|\\(反\\)',\n" +
                "          ''\n" +
                "        )\n" +
                "        ORDER BY\n" +
                "          q.QTY DESC\n" +
                "      ) rn\n" +
                "    FROM\n" +
                "      DGMOMPTDGFGMCOMPONENT q\n" +
                "      LEFT JOIN DGMOMPTDGMOMGLHQYCZGL c ON c.MOMMATERIALQUALITY = q.MRL\n" +
                "    WHERE\n" +
                "      q.SSBJGUID = (SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + placeOnFileVo.getPartDrawing() + "' ORDER BY SSBJBB DESC FETCH FIRST 1 ROW ONLY)\n" +
                "      AND q.SEQNO != '0'\n" +
                "      AND q.MRL != '装配件'\n" +
                "      AND q.PLMGUIGE IS NOT NULL\n" +
                "      AND q.MRL IS NOT NULL\n" +
                "  )\n" +
                "WHERE\n" +
                "  rn = 1 ";
    }

    @Override
    public Result<?> getGPFXBG103(QualityGuaranteeVo vo) {
        if (!isNotBlank(vo.getJobnumber()) || !isNotBlank(vo.getPartdrawing())) {
            return Result.error("工号/部件图号不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getGPFXBG103Sql(vo);
            List<QualityGuaranteeVo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QualityGuaranteeVo>() {
            });
            return Result.OK(result, "查询成功！");
        });
    }

    private String getGPFXBG103Sql(QualityGuaranteeVo vo) {
        return " select m.MOMJOBNUMBER         jobnumber,\n" +
                "       m.MOMPARTDRAWINGNUMBER partdrawing,\n" +
                "       m.MOMPARTNAME          partname,\n" +
                "       mx.MOMCOMPONENTNAME      compName,\n" +
                "       m.MomType              momType,\n" +
                "       TO_NUMBER(mx.MOMTYPE)  type,\n" +
                "       mx.MOMMATERIAL         mrl,\n" +
                "       mx.MOMSPECIFICATIONS   spec,\n" +
                "       mx.MOMMATERIALTYPE             materialType,\n" +
                "       mx.MOMINSPECTIONCODE   qcnos\n" +
                "from DGMOMPTDGMOMGLSYMZLBZSMX mx\n" +
                "         left join DGMOMPTDGMOMGLSYMZLBZS m on m.ID = mx.PARENTID\n" +
                "where m.MOMDATASTATE = 0\n" +
                "  and mx.MOMDATASTATE = 0\n" +
                "  and m.MomType = '1'\n" +
                "  and m.MOMJOBNUMBER = '" + vo.getJobnumber() + "'\n" +
                "  and m.MOMPARTDRAWINGNUMBER = '" + vo.getPartdrawing() + "' ";
    }


    @Override
    public Result<?> getListByGHAndPartNumberOne106(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = getListByGHAndPartNumber106Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            String countSql = " select COUNT(1) COUNT " +
                    "from QCINFO106\n" +
                    "where 1=1\n" +
                    " " + ((firstFloorQuery.getJobNumber() == null || "".equals(firstFloorQuery.getJobNumber())) ? "" : " and QCINFO106.jobnumber LIKE '%" + firstFloorQuery.getJobNumber() + "%'\n") +
                    " " + ((firstFloorQuery.getPartNumber() == null || "".equals(firstFloorQuery.getPartNumber())) ? "" : " and QCINFO106.partdrawing LIKE '%" + firstFloorQuery.getPartNumber() + "%'\n");
            Object o = getBqlExecuter().executeScalar(countSql);
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    private String getListByGHAndPartNumber106Sql(FirstFloorQuery queryEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select\n" +
                "    a.jobnumber,\n" +
                "    a.partdrawing,\n" +
                "    a.month,\n" +
                "    a.unreport,\n" +
                "    a.xfqty,\n" +
                "    a.reported,\n" +
                "    a.status\n" +
                "from (select jobnumber,\n" +
                "       partdrawing,\n" +
                "       month,\n" +
                "       unreport,\n" +
                "       xfqty,\n" +
                "       reported,\n" +
                "       status,\n" +
                "       ROWNUM rn " +
                "from QCINFO106\n" +
                "where 1=1\n" +
                " " + ((queryEntity.getJobNumber() == null || "".equals(queryEntity.getJobNumber())) ? "" : " and QCINFO106.jobnumber LIKE '%" + queryEntity.getJobNumber() + "%'\n") +
                " " + ((queryEntity.getPartNumber() == null || "".equals(queryEntity.getPartNumber())) ? "" : " and QCINFO106.partdrawing LIKE '%" + queryEntity.getPartNumber() + "%'\n") +
                " " + ((queryEntity.getYear() == null || "".equals(queryEntity.getYear())) ? "" : " and QCINFO106.year = '" + queryEntity.getYear() + "'\n") +
                " " + ((queryEntity.getMonth() == null || "".equals(queryEntity.getMonth())) ? "" : " and QCINFO106.month = '" + queryEntity.getMonth() + "'\n") +
                " and ROWNUM <= (" + queryEntity.getCurrentPage() + "  * " + queryEntity.getPageSize() + " ) " +
                " order by QCINFO106.month " +
                "         ) a\n" +
                "where a.rn > ((" + queryEntity.getCurrentPage() + " - 1) * " + queryEntity.getPageSize() + ") ");
        return sb.toString();
    }

    @Override
    public Result<?> getListByGHAndPartNumberTwo106(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = getListByGHAndPartNumberTwo106Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        });
    }

    private String getListByGHAndPartNumberTwo106Sql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select t.jobnumber,\n" +
                "    t.partdrawing,\n" +
                "    t.qcname,\n" +
                "    t.unreport,\n" +
                "    t.xfqty,\n" +
                "    t.reported,\n" +
                "    t.status,\n" +
                "    m.HASARCHIVE\n" +
                "from QCINFODETAIL106 t \n" +
                "left join DGMOMPTQcFormTemplate m on m.name = t.qcname\n" +
                "where 1=1 \n" +
                "and t.jobnumber = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "and t.partdrawing = '" + firstFloorQuery.getPartNumber() + "' ");
        if (firstFloorQuery.getYear() != null && "".equals(firstFloorQuery.getYear())) {
            sb.append(" t.year = '" + firstFloorQuery.getYear() + "' ");
        }
        if (firstFloorQuery.getMonth() != null && "".equals(firstFloorQuery.getMonth())) {
            sb.append(" t.month = '" + firstFloorQuery.getMonth() + "' ");
        }
        return sb.toString();
    }

    @Override
    public Result<?> getListByGHAndPartNumberThree106(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = getListByGHAndPartNumberThree106Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        });
    }


    @Override
    public Result<?> getListByGHAndPartNumberOne104(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = getListByGHAndPartNumber104Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            String countSql = " select COUNT(1) COUNT " +
                    "from QCINFO104\n" +
                    "where 1=1\n" +
                    " " + ((firstFloorQuery.getJobNumber() == null || "".equals(firstFloorQuery.getJobNumber())) ? "" : " and jobnumber LIKE '%" + firstFloorQuery.getJobNumber() + "%'\n") +
                    " " + ((firstFloorQuery.getPartNumber() == null || "".equals(firstFloorQuery.getPartNumber())) ? "" : " and partdrawing LIKE '%" + firstFloorQuery.getPartNumber() + "%'\n");
            Object o = getBqlExecuter().executeScalar(countSql);
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    private String getListByGHAndPartNumber104Sql(FirstFloorQuery queryEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select\n" +
                "    a.jobnumber,\n" +
                "    a.partdrawing,\n" +
                "    a.month,\n" +
                "    a.unreport,\n" +
                "    a.xfqty,\n" +
                "    a.reported,\n" +
                "    a.status\n" +
                "from (select jobnumber,\n" +
                "       partdrawing,\n" +
                "       month,\n" +
                "       unreport,\n" +
                "       xfqty,\n" +
                "       reported,\n" +
                "       status,\n" +
                "       ROWNUM rn " +
                "from QCINFO104\n" +
                "where 1=1\n" +
                " " + ((queryEntity.getJobNumber() == null || "".equals(queryEntity.getJobNumber())) ? "" : " and jobnumber LIKE '%" + queryEntity.getJobNumber() + "%'\n") +
                " " + ((queryEntity.getPartNumber() == null || "".equals(queryEntity.getPartNumber())) ? "" : " and partdrawing LIKE '%" + queryEntity.getPartNumber() + "%'\n") +
                " " + ((queryEntity.getYear() == null || "".equals(queryEntity.getYear())) ? "" : " and year = '" + queryEntity.getYear() + "'\n") +
                " " + ((queryEntity.getMonth() == null || "".equals(queryEntity.getMonth())) ? "" : " and month = '" + queryEntity.getMonth() + "'\n") +
                " and ROWNUM <= (" + queryEntity.getCurrentPage() + "  * " + queryEntity.getPageSize() + " ) " +
                " order by month " +
                "         ) a\n" +
                "where a.rn > ((" + queryEntity.getCurrentPage() + " - 1) * " + queryEntity.getPageSize() + ") ");
        return sb.toString();
    }

    @Override
    public Result<?> getListByGHAndPartNumberTwo104(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = getListByGHAndPartNumberTwo104Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        });
    }

    private String getListByGHAndPartNumberTwo104Sql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select t.jobnumber,\n" +
                "    t.partdrawing,\n" +
                "    t.qcname,\n" +
                "    t.unreport,\n" +
                "    t.xfqty,\n" +
                "    t.reported,\n" +
                "    t.status,\n" +
                "    m.HASARCHIVE\n" +
                "from QCINFODETAIL104 t \n" +
                "left join DGMOMPTQcFormTemplate m on m.name = t.qcname\n" +
                "where 1=1 \n" +
                "and t.jobnumber = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "and t.partdrawing = '" + firstFloorQuery.getPartNumber() + "' ");
        if (firstFloorQuery.getYear() != null && "".equals(firstFloorQuery.getYear())) {
            sb.append(" t.year = '" + firstFloorQuery.getYear() + "' ");
        }
        if (firstFloorQuery.getMonth() != null && "".equals(firstFloorQuery.getMonth())) {
            sb.append(" t.month = '" + firstFloorQuery.getMonth() + "' ");
        }
        return sb.toString();
    }

    @Override
    public Result<?> getListByGHAndPartNumberThree104(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = getListByGHAndPartNumberThree104Sql(firstFloorQuery);
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        });
    }

    private String getListByGHAndPartNumberThree104Sql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select jobnumber,\n" +
                "       partdrawing,\n" +
                "       id,\n" +
                "       drawing,\n" +
                "       batchno,\n" +
                "       qcname,\n" +
                "       momfurnacebatch,\n" +
                "       reporter,\n" +
                "       TO_CHAR(reporttime, 'YYYY-MM-DD HH24:MI:SS') reporttime,\n" +
                "       result\n" +
                "from QCINFOTHREEVIEW104\n" +
                "where JOBNUMBER = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "  and PARTDRAWING = '" + firstFloorQuery.getPartNumber() + "' " +
                "  AND qcname = '" + firstFloorQuery.getQcName() + "' ");
        return sb.toString();
    }

    private String getListByGHAndPartNumberThree106Sql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select jobnumber,\n" +
                "       partdrawing,\n" +
                "       id,\n" +
                "       drawing,\n" +
                "       batchno,\n" +
                "       qcname,\n" +
                "       momfurnacebatch,\n" +
                "       reporter,\n" +
                "       TO_CHAR(reporttime, 'YYYY-MM-DD HH24:MI:SS') reporttime,\n" +
                "       result\n" +
                "from QCINFOTHREEVIEW106\n" +
                "where JOBNUMBER = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "  and PARTDRAWING = '" + firstFloorQuery.getPartNumber() + "' " +
                "  AND qcname = '" + firstFloorQuery.getQcName() + "' ");
        return sb.toString();
    }

    @Override
    public Result<?> placeOnFile106(PlaceOnFileVo placeOnFileVo) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String cookies = CookieUtils.getCookies();
            //撤回
            if (placeOnFileVo.getFlag().equals("0")) {
                String sql = getPlaceOnFile(placeOnFileVo);
                List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<FirstFloorVo>() {
                });
                if (result.isEmpty()) {
                    return Result.error("操作失败，未查询到质检任务数据！" + sql);
                }
                List<String> ids = result.stream().map(FirstFloorVo::getID).collect(Collectors.toList());
                SendHttpUtil.sendHttpPost(IpConfig.IsFormalEnvironment() ? BASEREVOKEREPORTURL_ZS : BASEREVOKEREPORTURL_CS, ids, cookies, null);
            } //归档
            else {
                String sql = getSql(placeOnFileVo);
                if ("".equals(sql)) {
                    throw new Exception("没有匹配的表单名称，无法生成sql！");
                }
                List<FirstFloorVo> result = executeQuery(sql);
                if (result.isEmpty()) {
                    throw new Exception("未找到相关任务数据！sql如下：\n" + sql);
                }
                List<String> ids = result.stream().map(FirstFloorVo::getID).collect(Collectors.toList());
                SendHttpUtil.sendHttpPost(IpConfig.IsFormalEnvironment() ? BASEGENERATEREPORTURL_ZS : BASEGENERATEREPORTURL_CS, ids, cookies, null);
            }
            return Result.OK("归档成功");
        });
    }

    @Override
    public Result<?> summaryQualityData106(SummaryQualityDataQuery query) {
        return SessionUtils.executeMethod(() -> {
            LogUtil.error(String.format("质量资料汇总参数%s", JSON.toJSONString(query)));
            String str = getFilterConditionStr(query);
            String sql = summaryQualityData106Sql(query, str);
            String countSql = summaryQualityData106CountSql(str);
            LogUtil.error(String.format("质量资料汇总列表查询sql: %s", sql));
            List<SummaryQualityDataVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SummaryQualityDataVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    @Override
    public Result<?> summaryQualityDataDetail106(String orderId) {
        if (StringConvertUtil.isEmpty(orderId)) {
            return Result.error("生产管理id不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            LogUtil.error(String.format("质量资料汇总明细参数%s", orderId));
            String sql = summaryQualityDataDetail106Sql(orderId);
            LogUtil.error(String.format("质量资料汇总明细查询sql: %s", sql));
            List<SummaryQualityDataFormNameVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SummaryQualityDataFormNameVo>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }

    @Override
    public Result<?> getFileInfo(String mainId) {
        if (StringConvertUtil.isEmpty(mainId)) {
            return Result.error("主表id不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            IStandardLcp lcp = LcpUtils.getLcp(EntityIdEnum.ZLZLHZMETAID.getMetaId());
            EntityFilter filter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(condition);
            List<IEntityData> list = lcp.query(ZLCLHZMX_CODE, filter);
            return Result.OK(list, "查询成功！");
        });
    }


    @Override
    public Result<?> saveSummaryQualityData106(SummaryQualityDataFormNameVo dataFormNameVo) {
        if (dataFormNameVo == null || StringConvertUtil.isEmpty(dataFormNameVo.getFormName())) {
            return Result.error("新增数据不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp qualitySummaryLcp = LcpUtils.getLcp(EntityIdEnum.ZLZLHZMETAID.getMetaId());
            ModifyChangeDetail mainChangeDetail = buildMainChangeDetail(dataFormNameVo, qualitySummaryLcp);
            buildChildChangeDetails(dataFormNameVo, qualitySummaryLcp, mainChangeDetail);
            qualitySummaryLcp.modify(mainChangeDetail);
            qualitySummaryLcp.save();
            return Result.OK("操作成功！");
        });
    }

    @Override
    public Result<?> getListByGHAndPartNumberOne201(FirstFloorQuery queryEntity) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String ghAndPartNumberSql = " select\n" +
                    "    a.jobnumber,\n" +
                    "    a.partdrawing,\n" +
                    "    a.month,\n" +
                    "    a.unreport,\n" +
                    "    a.xfqty,\n" +
                    "    a.reported,\n" +
                    "    a.status\n" +
                    "from (select jobnumber,\n" +
                    "       partdrawing,\n" +
                    "       month,\n" +
                    "       unreport,\n" +
                    "       xfqty,\n" +
                    "       reported,\n" +
                    "       status,\n" +
                    "       ROWNUM rn " +
                    "from QCINFO201\n" +
                    "where 1=1\n" +
                    " " + ((queryEntity.getJobNumber() == null || "".equals(queryEntity.getJobNumber())) ? "" : " and jobnumber LIKE '%" + queryEntity.getJobNumber() + "%'\n") +
                    " " + ((queryEntity.getPartNumber() == null || "".equals(queryEntity.getPartNumber())) ? "" : " and partdrawing LIKE '%" + queryEntity.getPartNumber() + "%'\n") +
                    " " + ((queryEntity.getYear() == null || "".equals(queryEntity.getYear())) ? "" : " and year = '" + queryEntity.getYear() + "'\n") +
                    " " + ((queryEntity.getMonth() == null || "".equals(queryEntity.getMonth())) ? "" : " and month = '" + queryEntity.getMonth() + "'\n") +
                    " and ROWNUM <= (" + queryEntity.getCurrentPage() + "  * " + queryEntity.getPageSize() + " ) " +
                    " order by month " +
                    "         ) a\n" +
                    "where a.rn > ((" + queryEntity.getCurrentPage() + " - 1) * " + queryEntity.getPageSize() + ") ";
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(ghAndPartNumberSql, new BaseConvertToList<FirstFloorVo>() {
            });
            String countSql = " select COUNT(1) COUNT " +
                    "from QCINFO201\n" +
                    "where 1=1\n" +
                    " " + ((queryEntity.getJobNumber() == null || "".equals(queryEntity.getJobNumber())) ? "" : " and jobnumber LIKE '%" + queryEntity.getJobNumber() + "%'\n") +
                    " " + ((queryEntity.getPartNumber() == null || "".equals(queryEntity.getPartNumber())) ? "" : " and partdrawing LIKE '%" + queryEntity.getPartNumber() + "%'\n");
            Object o = getBqlExecuter().executeScalar(countSql);
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    @Override
    public Result<?> getListByGHAndPartNumberTwo201(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            StringBuilder sb = new StringBuilder();
            sb.append(" select t.jobnumber,\n" +
                    "    t.partdrawing,\n" +
                    "    t.qcname,\n" +
                    "    t.unreport,\n" +
                    "    t.xfqty,\n" +
                    "    t.reported,\n" +
                    "    t.status,\n" +
                    "    m.HASARCHIVE\n" +
                    "from QCINFODETAIL201 t \n" +
                    "left join DGMOMPTQcFormTemplate m on m.name = t.qcname\n" +
                    "where 1=1 \n" +
                    "and t.jobnumber = '" + firstFloorQuery.getJobNumber() + "'\n" +
                    "and t.partdrawing = '" + firstFloorQuery.getPartNumber() + "' ");
            if (firstFloorQuery.getYear() != null && "".equals(firstFloorQuery.getYear())) {
                sb.append(" t.year = '" + firstFloorQuery.getYear() + "' ");
            }
            if (firstFloorQuery.getMonth() != null && "".equals(firstFloorQuery.getMonth())) {
                sb.append(" t.month = '" + firstFloorQuery.getMonth() + "' ");
            }
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(sb.toString(), new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        });
    }

    @Override
    public Result<?> getListByGHAndPartNumberThree201(FirstFloorQuery firstFloorQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            StringBuilder sb = new StringBuilder();
            sb.append(" select jobnumber,\n" +
                    "       partdrawing,\n" +
                    "       id,\n" +
                    "       drawing,\n" +
                    "       batchno,\n" +
                    "       qcname,\n" +
                    "       momfurnacebatch,\n" +
                    "       reporter,\n" +
                    "       TO_CHAR(reporttime, 'YYYY-MM-DD HH24:MI:SS') reporttime,\n" +
                    "       result\n" +
                    "from QCINFOTHREEVIEW201\n" +
                    "where JOBNUMBER = '" + firstFloorQuery.getJobNumber() + "'\n" +
                    "  and PARTDRAWING = '" + firstFloorQuery.getPartNumber() + "' " +
                    "  AND qcname = '" + firstFloorQuery.getQcName() + "' ");
            List<FirstFloorVo> result = getBqlExecuter().executeSelectStatement(sb.toString(), new BaseConvertToList<FirstFloorVo>() {
            });
            result.stream().forEach(e -> e.setID(UUID.randomUUID().toString()));
            return Result.OK(result, "查询成功");
        });
    }

    /**
     * 构建主数据变更详情（区分新增/编辑场景）
     *
     * @param dataFormNameVo 入参VO
     * @param lcp            LCP操作实例
     * @return 主数据变更对象
     */
    private ModifyChangeDetail buildMainChangeDetail(SummaryQualityDataFormNameVo dataFormNameVo, IStandardLcp lcp) throws Exception {
        ModifyChangeDetail mainChange;
        boolean isNewRecord = StringConvertUtil.isEmpty(dataFormNameVo.getId());
        if (isNewRecord) {
            IEntityData defaultMainData = lcp.retrieveDefault();
            mainChange = new ModifyChangeDetail(defaultMainData.getID());
        } else {
            mainChange = new ModifyChangeDetail(dataFormNameVo.getId());
            mainChange.getPropertyChanges().put("MomDataState", dataFormNameVo.getMomDataState());
        }
        Map<String, Object> mainProperties = mainChange.getPropertyChanges();
        if (StringConvertUtil.isEmpty(dataFormNameVo.getFormName())) {
            String sql = " select\n" +
                    "    ID\n" +
                    "from DGMOMPTDGMOMGLSYMZLZLHZ\n" +
                    "where MOMDATASTATE = 0\n" +
                    "  and FORMNAME = '" + dataFormNameVo.getFormName() + "' ";
            Object o = getBqlExecuter().executeScalar(sql);
            if (o != null) {
                throw new Exception("【" + dataFormNameVo.getFormName() + "】表单名称已重复！");
            }
        }
        mainProperties.put("FormName", dataFormNameVo.getFormName());
        mainProperties.put("ProductionOrderId", createAssociation("ProductionOrderId", dataFormNameVo.getOrderId()));
        return mainChange;
    }

    /**
     * 构建子数据变更详情
     *
     * @param dataFormNameVo
     * @param lcp
     * @param mainChangeDetail
     */
    private void buildChildChangeDetails(SummaryQualityDataFormNameVo dataFormNameVo, IStandardLcp lcp,
                                         ModifyChangeDetail mainChangeDetail) {
        String mainRecordId = StringConvertUtil.isEmpty(dataFormNameVo.getId()) ? mainChangeDetail.getID() : dataFormNameVo.getId();
        if (!CollectionUtils.isEmpty(dataFormNameVo.getList())) {
            for (SummaryQualityDataDetailVo detailVo : dataFormNameVo.getList()) {
                String childRecordId = StringConvertUtil.isEmpty(detailVo.getId()) ?
                        lcp.retrieveDefaultChild(ZLCLHZMX_CODES, Collections.singletonList(mainRecordId)).getID() : detailVo.getId();
                ModifyChangeDetail childChange = new ModifyChangeDetail(childRecordId);
                Map<String, Object> childProperties = childChange.getPropertyChanges();
                childProperties.put("FileInfo", detailVo.getFileInfo());
                if (!StringConvertUtil.isEmpty(dataFormNameVo.getId())) {
                    childProperties.put("MomDataState", detailVo.getMomDataState());
                }
                mainChangeDetail.addChildChangeSet(ZLCLHZMX_CODE, childChange);
            }
        }
    }

    private String summaryQualityDataDetail106Sql(String orderId) {
        return " select id,\n" +
                "       formName\n" +
                "from DGMOMPTDGMOMGLSYMZLZLHZ\n" +
                "where MOMDATASTATE = 0\n" +
                "  and PRODUCTIONORDERID = '" + orderId + "' ";
    }

    private String summaryQualityData106CountSql(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(" with form_data as (select PRODUCTIONORDERID,\n" +
                "                          COUNT(PRODUCTIONORDERID) formNumber\n" +
                "                   from DGMOMPTDGMOMGLSYMZLZLHZ\n" +
                "                   where MOMDATASTATE = 0\n" +
                "                   group by PRODUCTIONORDERID) ");
        String selectColumns = "  COUNT(1) COUNT \n";
        String fromWhere = " from DGMOMPTDGMOMGLCLFSCGL s\n" +
                "         left join form_data f on s.ID = f.PRODUCTIONORDERID\n" +
                "where s.HASDELETED = 0\n" +
                "  and s.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a'\n" + str;
        return sb + SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
    }

    private String getFilterConditionStr(SummaryQualityDataQuery query) {
        String str = "";
        if (!StringConvertUtil.isEmpty(query.getJobNumber())) {
            str += " and s.MOMJOBNUMBER like '%" + query.getJobNumber() + "%'";
        }
        if (!StringConvertUtil.isEmpty(query.getPartDrawing())) {
            str += " and s.MOMPARTSDRAWINGNUMBER like '%" + query.getPartDrawing() + "%'";
        }
        return str;
    }

    private String summaryQualityData106Sql(SummaryQualityDataQuery query, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(" with form_data as (select PRODUCTIONORDERID,\n" +
                "                          COUNT(PRODUCTIONORDERID) formNumber\n" +
                "                   from DGMOMPTDGMOMGLSYMZLZLHZ\n" +
                "                   where MOMDATASTATE = 0\n" +
                "                   group by PRODUCTIONORDERID) ");
        String selectColumns = "  s.MOMPROJECTNAME,\n" +
                "       s.ID,\n" +
                "       s.MOMJOBNUMBER,\n" +
                "       s.MOMPARTSDRAWINGNUMBER,\n" +
                "       s.MOMPARTSDRAWINGNAME,\n" +
                "       NVL(f.formNumber,0) formNumber\n";
        String fromWhere = " from DGMOMPTDGMOMGLCLFSCGL s\n" +
                "         left join form_data f on s.ID = f.PRODUCTIONORDERID\n" +
                "where s.HASDELETED = 0\n" +
                "  and s.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a'\n" + str;
        return sb + SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", query.getPageNum(), query.getPageSize());
    }

    private String getSql(PlaceOnFileVo placeOnFileVo) {
        String sql = "";
        if (placeOnFileVo.getQcName().contains("热处理")) {
            sql = String.format(
                    "select distinct r.MOMQCTASKIDZJ ID, MOMFURNACEBATCH\n" +
                            "from DGMOMPTDGMOMGLSYMRCLLCB r\n" +
                            "         left join DGMOMPTDGMOMGLSYMRCLLCMXB rm on rm.PARENTID = r.ID\n" +
                            "         left join DGMOMPTDGMOMGLLJEJKGLXBK x on x.ID = rm.MOMXBKID\n" +
                            "where x.MOMDATASTATE = 0\n" +
                            "  and r.MOMDATASTATE = 0\n" +
                            "  and r.MOMQCTASKIDZJ is not null\n" +
                            "  and x.MOMJOBNUMBER = '%s'\n" +
                            "  and x.MOMCOMPONENTDRAWINGNO = '%s'",
                    placeOnFileVo.getJobNumber(),
                    placeOnFileVo.getPartDrawing()
            );
        } else if (placeOnFileVo.getQcName().equals("103水冷壁完工检查记录")
                || placeOnFileVo.getQcName().equals("103光谱分析检验报告")
                || placeOnFileVo.getQcName().equals("103管端尺寸检测记录")) {
            sql = String.format("SELECT t.ID\n" +
                    "FROM DGMOMPTWELDQCTASK t \n" +
                    "WHERE t.MOMWORKSHOPID = 'ba78a506-8f9f-49d3-8632-e548746c7b56'\n" +
                    "  AND t.QCFORMTEMPLATENAME = '" + placeOnFileVo.getQcName() + "'\n" +
                    "  AND t.JOBNUMBER = '" + placeOnFileVo.getJobNumber() + "'\n" +
                    "  and t.PARTDRAWINGNUMBER = '" + placeOnFileVo.getPartDrawing() + "'\n" +
                    "  and t.TASKSTATUS = '3'");
        } else if (placeOnFileVo.getQcName().equals("弯管检查记录")) {
        } else if (placeOnFileVo.getQcName().equals("103涂装质量检验报告")) {
            sql = String.format(" SELECT\n" +
                            "  wqt.ID ID\n" +
                            "from DGMOMPTWELDQCTASK wqt\n" +
                            "    left join DGMOMPTDISPATCHORDER mdo on wqt.DISPATCHORDERID = mdo.ID\n" +
                            "    left join DGMOMPTCOMPONENTBATCHORDER mcob on mdo.BATCHCOMPONENTORDERID = mcob.ID\n" +
                            "        and (mcob.LJLB = '管屏' or mcob.LJLB is null)\n" +
                            "    left join DGMOMPTQCREPORTRECORD qcrc on wqt.ID = qcrc.REPORTSOURCEID\n" +
                            "    left join DGMOMPTDGMOMGLSYMRCLLCB rcl on wqt.ID = rcl.MOMQCTASKID\n" +
                            "where wqt.BASEMETAL is null\n" +
                            "    and wqt.MOMWORKSHOPID = '%s'\n" +
                            "    and wqt.JOBNUMBER = '%s'\n" +
                            "    and wqt.PARTDRAWINGNUMBER = '%s'\n" +
                            "    and wqt.QCFORMTEMPLATENAME = '%s'\n" +
                            "    and wqt.TASKSTATUS = '3' ",
                    EntityIdEnum.WORK_SHOP_ID_103.getMetaId(),
                    placeOnFileVo.getJobNumber(),
                    placeOnFileVo.getPartDrawing(),
                    placeOnFileVo.getQcName());
        } else if (placeOnFileVo.getQcName().equals("103管子硬度检查记录") || placeOnFileVo.getQcName().equals("103管子硬度值检测记录")
                || placeOnFileVo.getQcName().equals("103弯管检查记录") || placeOnFileVo.getQcName().equals("103管子壁厚检测记录")) {
            sql = String.format(" SELECT\n" +
                            "  wqt.ID ID\n" +
                            "from DGMOMPTWELDQCTASK wqt\n" +
                            "    left join DGMOMPTDISPATCHORDER mdo on wqt.DISPATCHORDERID = mdo.ID\n" +
                            "    left join DGMOMPTCOMPONENTBATCHORDER mcob on mdo.BATCHCOMPONENTORDERID = mcob.ID\n" +
                            "        and (mcob.LJLB = '管屏' or mcob.LJLB is null)\n" +
                            "    left join DGMOMPTQCREPORTRECORD qcrc on wqt.ID = qcrc.REPORTSOURCEID\n" +
                            "    left join DGMOMPTDGMOMGLSYMRCLLCB rcl on wqt.ID = rcl.MOMQCTASKID\n" +
                            "where wqt.BASEMETAL is null\n" +
                            "    and wqt.MOMWORKSHOPID = '%s'\n" +
                            "    and wqt.JOBNUMBER = '%s'\n" +
                            "    and wqt.PARTDRAWINGNUMBER = '%s'\n" +
                            "    and wqt.QCFORMTEMPLATENAME = '%s'\n" +
                            "    and wqt.TASKSTATUS = '2' ",
                    EntityIdEnum.WORK_SHOP_ID_103.getMetaId(),
                    placeOnFileVo.getJobNumber(),
                    placeOnFileVo.getPartDrawing(),
                    placeOnFileVo.getQcName());
        } else if (placeOnFileVo.getQcName().equals("103压力试验报告（常规）")) {
            sql = String.format("select wqt.ID ID\n" +
                    "from DGMOMPTWELDQCTASK wqt\n" +
                    "    left join DGMOMPTDISPATCHORDER mdo on wqt.DISPATCHORDERID = mdo.ID\n" +
                    "    left join DGMOMPTCOMPONENTBATCHORDER mcob on mdo.BATCHCOMPONENTORDERID = mcob.ID\n" +
                    "        and (mcob.LJLB = '管屏' or mcob.LJLB is null)\n" +
                    "    left join DGMOMPTQCREPORTRECORD qcrc on wqt.ID = qcrc.REPORTSOURCEID\n" +
                    "    left join DGMOMPTDGMOMGLSYMRCLLCB rcl on wqt.ID = rcl.MOMQCTASKID\n" +
                    "where wqt.BASEMETAL is null\n" +
                    "    and wqt.MOMWORKSHOPID = 'ba78a506-8f9f-49d3-8632-e548746c7b56'\n" +
                    "    and wqt.JOBNUMBER = '%s'\n" +
                    "    and wqt.PARTDRAWINGNUMBER = '%s'\n" +
                    "    and wqt.QCFORMTEMPLATENAME = '%s'\n" +
                    "    and wqt.TASKSTATUS IN ('11','2')\n" +
                    "order by\n" +
                    "    wqt.JOBNUMBER,\n" +
                    "    wqt.PARTDRAWINGNAME,\n" +
                    "    wqt.PDRAWINGNUMBER,\n" +
                    "    substr(nvl(wqt.ASSEMBLYBATCHNO,'0#'), 0, instr(nvl(wqt.ASSEMBLYBATCHNO,'0#'), '#') - 1),\n" +
                    "    wqt.QCFORMTEMPLATENAME", placeOnFileVo.getJobNumber(), placeOnFileVo.getPartDrawing(), placeOnFileVo.getQcName());
        } else if (placeOnFileVo.getQcName().equals("103分厂管子水压和通球记录")) {
            sql = String.format(
                    "select wqt.ID ID\n" +
                            "from DGMOMPTWELDQCTASK wqt\n" +
                            "    left join DGMOMPTDISPATCHORDER mdo on wqt.DISPATCHORDERID = mdo.ID\n" +
                            "    left join DGMOMPTCOMPONENTBATCHORDER mcob on mdo.BATCHCOMPONENTORDERID = mcob.ID\n" +
                            "        and (mcob.LJLB = '管屏' or mcob.LJLB is null)\n" +
                            "    left join DGMOMPTQCREPORTRECORD qcrc on wqt.ID = qcrc.REPORTSOURCEID\n" +
                            "    left join DGMOMPTDGMOMGLSYMRCLLCB rcl on wqt.ID = rcl.MOMQCTASKID\n" +
                            "where wqt.BASEMETAL is null\n" +
                            "    and wqt.MOMWORKSHOPID = '%s'\n" +
                            "    and wqt.JOBNUMBER = '%s'\n" +
                            "    and wqt.PARTDRAWINGNUMBER = '%s'\n" +
                            "    and wqt.QCFORMTEMPLATENAME = '%s'\n" +
                            "    and wqt.TASKSTATUS = '3'\n" +
                            "order by\n" +
                            "    wqt.JOBNUMBER,\n" +
                            "    wqt.PARTDRAWINGNAME,\n" +
                            "    wqt.PDRAWINGNUMBER,\n" +
                            "    substr(nvl(wqt.ASSEMBLYBATCHNO,'0#'), 0, instr(nvl(wqt.ASSEMBLYBATCHNO,'0#'), '#') - 1),\n" +
                            "    wqt.QCFORMTEMPLATENAME"
                    ,
                    EntityIdEnum.WORK_SHOP_ID_103.getMetaId(),
                    placeOnFileVo.getJobNumber(),
                    placeOnFileVo.getPartDrawing(),
                    placeOnFileVo.getQcName()
            );
        } else if (FORM_104NAMES.contains(placeOnFileVo.getQcName())) {
            sql = String.format(
                    "select wqt.ID ID\n" +
                            "from DGMOMPTWELDQCTASK wqt\n" +
                            "where wqt.BASEMETAL is null\n" +
                            "    and wqt.MOMWORKSHOPID = '%s'\n" +
                            "    and wqt.JOBNUMBER = '%s'\n" +
                            "    and wqt.PARTDRAWINGNUMBER = '%s'\n" +
                            "    and wqt.QCFORMTEMPLATENAME = '%s'\n" +
                            "    and wqt.TASKSTATUS = '3'\n"
                    ,
                    EntityIdEnum.WORK_SHOP_ID_104.getMetaId(),
                    placeOnFileVo.getJobNumber(),
                    placeOnFileVo.getPartDrawing(),
                    placeOnFileVo.getQcName()
            );
        } else if (placeOnFileVo.getQcName().equals("调风器（三次风轴间距）记录表") || placeOnFileVo.getQcName().equals("调风器（三次风叶片轴）记录")
                || placeOnFileVo.getQcName().equals("调风器叶片开度记录") || placeOnFileVo.getQcName().equals("煤油渗漏检查记录")) {
            sql = String.format(
                    "select wqt.ID ID\n" +
                            "from DGMOMPTWELDQCTASK wqt\n" +
                            "where wqt.BASEMETAL is null\n" +
                            "    and wqt.MOMWORKSHOPID = '%s'\n" +
                            "    and wqt.JOBNUMBER = '%s'\n" +
                            "    and wqt.PARTDRAWINGNUMBER = '%s'\n" +
                            "    and wqt.QCFORMTEMPLATENAME = '%s'\n" +
                            "    and wqt.TASKSTATUS = '3'\n"
                    ,
                    EntityIdEnum.WORK_SHOP_ID_106.getMetaId(),
                    placeOnFileVo.getJobNumber(),
                    placeOnFileVo.getPartDrawing(),
                    placeOnFileVo.getQcName()
            );
        } else { //普通检查
            sql = String.format(
                    "select wqt.ID ID\n" +
                            "from DGMOMPTWELDQCTASK wqt\n" +
                            "    left join DGMOMPTDISPATCHORDER mdo on wqt.DISPATCHORDERID = mdo.ID\n" +
                            "    left join DGMOMPTCOMPONENTBATCHORDER mcob on mdo.BATCHCOMPONENTORDERID = mcob.ID\n" +
                            "        and (mcob.LJLB = '管屏' or mcob.LJLB is null)\n" +
                            "    left join DGMOMPTQCREPORTRECORD qcrc on wqt.ID = qcrc.REPORTSOURCEID\n" +
                            "    left join DGMOMPTDGMOMGLSYMRCLLCB rcl on wqt.ID = rcl.MOMQCTASKID\n" +
                            "where wqt.BASEMETAL is null\n" +
                            "    and wqt.MOMWORKSHOPID = '%s'\n" +
                            "    and wqt.JOBNUMBER = '%s'\n" +
                            "    and wqt.PARTDRAWINGNUMBER = '%s'\n" +
                            "    and wqt.QCFORMTEMPLATENAME = '%s'\n" +
                            "    and wqt.TASKSTATUS = '3'\n"
                    ,
                    EntityIdEnum.WORK_SHOP_ID_103.getMetaId(),
                    placeOnFileVo.getJobNumber(),
                    placeOnFileVo.getPartDrawing(),
                    placeOnFileVo.getQcName()
            );

        }
        return sql;
    }

    private String getListByGHAndPartNumberTwo103Sql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select t.jobnumber,\n" +
                "    t.partdrawing,\n" +
                "    t.qcname,\n" +
                "    t.unreport,\n" +
                "    t.xfqty,\n" +
                "    t.reported,\n" +
                "    t.status,\n" +
                "    m.HASARCHIVE\n" +
                "from QCINFODETAIL103 t \n" +
                "left join DGMOMPTQcFormTemplate m on m.name = t.qcname\n" +
                "where 1=1 \n" +
                "and t.jobnumber = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "and t.partdrawing = '" + firstFloorQuery.getPartNumber() + "' ");
        if (firstFloorQuery.getYear() != null && "".equals(firstFloorQuery.getYear())) {
            sb.append(" t.year = '" + firstFloorQuery.getYear() + "' ");
        }
        if (firstFloorQuery.getMonth() != null && "".equals(firstFloorQuery.getMonth())) {
            sb.append(" t.month = '" + firstFloorQuery.getMonth() + "' ");
        }
        return sb.toString();
    }

    private String queryZLBZSYSSJSql(QualityGuaranteeVo vo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT\n" +
                "    jobnumber,\n" +
                "    partdrawing,\n" +
                "    partname,\n" +
                "    qcname,\n" +
                "    mrl,\n" +
                "    '0' as  momType,\n" +
                "    spec,\n" +
                "    type,\n" +
                "    dydh,\n" +
                "    qcnos\n" +
                "FROM QUALITYGUARANTEEVIEW\n" +
                "where jobnumber = '" + vo.getJobnumber() + "'\n" +
                "  and partdrawing = '" + vo.getPartdrawing() + "' ");
        return sb.toString();
    }

    private String getZLBZS102Sql(QualityGuaranteeVo vo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select m.MOMJOBNUMBER         jobnumber,\n" +
                "       m.MOMPARTDRAWINGNUMBER partdrawing,\n" +
                "       m.MOMPARTNAME          partname,\n" +
                "       m.MOMJSCONDITIONS      qcname,\n" +
                "       m.MomType      momType,\n" +
                "       TO_NUMBER(mx.MOMTYPE) type ,\n" +
                "       mx.MOMMATERIAL mrl,\n" +
                "       mx.MOMSPECIFICATIONS spec,\n" +
                "       mx.MOMDYDH dydh,\n" +
                "       mx.MOMINSPECTIONCODE qcnos\n" +
                "from DGMOMPTDGMOMGLSYMZLBZSMX mx\n" +
                "         left join DGMOMPTDGMOMGLSYMZLBZS m on m.ID = mx.PARENTID\n" +
                "where m.MOMDATASTATE = 0\n" +
                "  and mx.MOMDATASTATE = 0\n" + (StringConvertUtil.isEmpty(vo.getMomType()) ? "" : " and m.MomType = '" + vo.getMomType() + "'") +
                "  and m.MOMJOBNUMBER = '" + vo.getJobnumber() + "'\n" +
                "  and m.MOMPARTDRAWINGNUMBER = '" + vo.getPartdrawing() + "' ");
        return sb.toString();
    }

    private String getUpdateSql(String id) {
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE DGMOMPTDGMOMGLSYMZLBZS\n" +
                "SET MOMDATASTATE = 1\n" +
                "WHERE ID = '" + id + "'\n");
        return sb.toString();
    }

    private String pdIsGeneratedSql(QualityGuaranteeVo qualityGuaranteeVo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select ID\n" +
                "from DGMOMPTDGMOMGLSYMZLBZS\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMJOBNUMBER = '" + qualityGuaranteeVo.getJobnumber() + "'\n" +
                "  and MOMPARTDRAWINGNUMBER = '" + qualityGuaranteeVo.getPartdrawing() + "'  ");
        return sb.toString();
    }

    private String getListByGHAndPartNumberThree101Sql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select jobnumber,\n" +
                "       partdrawing,\n" +
                "       id,\n" +
                "       drawing,\n" +
                "       batchno,\n" +
                "       qcname,\n" +
                "       momfurnacebatch,\n" +
                "       reporter,\n" +
                "       TO_CHAR(reporttime, 'YYYY-MM-DD HH24:MI:SS') reporttime,\n" +
                "       result\n" +
                "from QCINFOTHREEVIEW101\n" +
                "where JOBNUMBER = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "  and PARTDRAWING = '" + firstFloorQuery.getPartNumber() + "' " +
                "  AND qcname = '" + firstFloorQuery.getQcName() + "' ");
        return sb.toString();
    }

    private String getListByGHAndPartNumberTwo101Sql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select jobnumber,\n" +
                "    partdrawing,\n" +
                "    qcname,\n" +
                "    unreport,\n" +
                "    xfqty,\n" +
                "    reported,\n" +
                "    status\n" +
                "from QCINFODETAIL101 t\n" +
                "where t.jobnumber = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "and t.partdrawing = '" + firstFloorQuery.getPartNumber() + "' ");
        return sb.toString();
    }

    private String getListByGHAndPartNumber101Sql(FirstFloorQuery queryEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select\n" +
                "    a.jobnumber,\n" +
                "    a.partdrawing,\n" +
                "    a.month,\n" +
                "    a.totalqty,\n" +
                "    a.unreport,\n" +
                "    a.xfqty,\n" +
                "    a.reported,\n" +
                "    a.status\n" +
                "from (select jobnumber,\n" +
                "       partdrawing,\n" +
                "       month,\n" +
//                "       year,\n" +
                "       totalqty,\n" +
                "       unreport,\n" +
                "       xfqty,\n" +
                "       reported,\n" +
                "       status,\n" +
                "       ROWNUM rn " +
                "from QCINFO101\n" +
                "where 1=1\n" +
                " " + ((queryEntity.getJobNumber() == null || "".equals(queryEntity.getJobNumber())) ? "" : " and QCINFO101.jobnumber LIKE '%" + queryEntity.getJobNumber() + "%'\n") +
                " " + ((queryEntity.getPartNumber() == null || "".equals(queryEntity.getPartNumber())) ? "" : " and QCINFO101.partdrawing LIKE '%" + queryEntity.getPartNumber() + "%'\n") +
                " and ROWNUM <= (" + queryEntity.getCurrentPage() + "  * " + queryEntity.getPageSize() + " ) " +
                " order by QCINFO101.month " +
                "         ) a\n" +
                "where a.rn > ((" + queryEntity.getCurrentPage() + " - 1) * " + queryEntity.getPageSize() + ") ");
        return sb.toString();

    }

    private String getPlaceOnFile(PlaceOnFileVo placeOnFileVo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select mqt.ID   \n" +
                " from DGMOMPTWELDQCTASK mqt\n" +
                " where mqt.JOBNUMBER = '" + placeOnFileVo.getJobNumber() + "'\n" +
                "  and mqt.PARTDRAWINGNUMBER = '" + placeOnFileVo.getPartDrawing() + "'\n" +
                "  and mqt.QCFORMTEMPLATENAME = '" + placeOnFileVo.getQcName() + "'\n" +
                "  and mqt.TASKSTATUS in ('3','4') " +
                "");
        return sb.toString();
    }

    private String getListByGHAndPartNumberThreeSql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT\n" +
                "\twqt.ID ID,\n" +
                "\twqt.JOBNUMBER JOBNUMBER,\n" +
                "\twqt.PARTDRAWINGNUMBER PARTDRAWING,\n" +
                "\twqt.PDRAWINGNUMBER DRAWING,\n" +
                "\twqt.QCFORMTEMPLATENAME QCNAME,\n" +
                "\twqt.ASSEMBLYBATCHNO BATCHNO,\n" +
                "\txbkwqt.CURRENTWORKER REPORTER,\n" +
                "\txbkwqt.QUALIFIED RESULT,\n" +
                "\tTO_CHAR( qcrc.REPORTTIME, 'YYYY-MM-DD HH24:MI:SS.FF' ) REPORTTIME,\n" +
                "\t( CASE WHEN xbkwqt.QUALIFIED = '1' OR xbkwqt.QUALIFIED = '0' THEN 1 ELSE 0 END ) status \n" +
                "FROM\n" +
                "\tDGMOMPTWELDQCTASK wqt\n" +
                "\tLEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON wqt.JOBNUMBER = xbk.MOMJOBNUMBER \n" +
                "\tAND wqt.PARTDRAWINGNUMBER = xbk.MOMCOMPONENTDRAWINGNO \n" +
                "\tAND wqt.ASSEMBLYBATCHNO = xbk.MOMBATCHNO \n" +
                "\tAND xbk.MOMMATERIALFORM = '2'\n" +
                "\tLEFT JOIN DGMOMPTQCREPORTRECORD qcrc ON wqt.ID = qcrc.REPORTSOURCEID\n" +
                "\tLEFT JOIN (\n" +
                "\tSELECT\n" +
                "\t\txbk.id,\n" +
                "\t\twqt.CURRENTWORKER,\n" +
                "\t\twqt.QUALIFIED \n" +
                "\tFROM\n" +
                "\t\tDGMOMPTDGMOMGLLJEJKGLXBK xbk,\n" +
                "\t\tDGMOMPTDGMOMGLSYMRCLLCB rcl,\n" +
                "\t\tDGMOMPTDGMOMGLSYMRCLLCMXB rclmx,\n" +
                "\t\tDGMOMPTWELDQCTASK wqt \n" +
                "\tWHERE\n" +
                "\t\txbk.MOMJOBNUMBER = '" + firstFloorQuery.getJobNumber() + "' \n" +
                "\t\tAND XBK.MOMCOMPONENTDRAWINGNO = '" + firstFloorQuery.getPartNumber() + "' \n" +
                "\t\tAND xbk.MOMMATERIALFORM = '2' \n" +
                "\t\tAND xbk.ID = rclmx.MOMXBKID \n" +
                "\t\tAND rclmx.PARENTID = rcl.ID \n" +
                "\t\tAND wqt.ID = rcl.MOMQCTASKID\n" +
                "\t) xbkwqt ON xbk.ID = xbkwqt.ID\n" +
                "WHERE\n" +
                "\twqt.BASEMETAL IS NULL \n" +
                "\tAND wqt.MOMWORKSHOPID = '" + EntityIdEnum.WORK_SHOP_ID_102.getMetaId() + "' \n" +
                "\tAND wqt.JOBNUMBER = '" + firstFloorQuery.getJobNumber() + "' \n" +
                "\tAND wqt.PARTDRAWINGNUMBER = '" + firstFloorQuery.getPartNumber() + "' \n" +
                "\tAND wqt.QCFORMTEMPLATENAME = '" + firstFloorQuery.getQcName() + "' \n" +
                "ORDER BY\n" +
                "\twqt.JOBNUMBER,\n" +
                "\twqt.PARTDRAWINGNAME,\n" +
                "\twqt.PDRAWINGNUMBER,\n" +
                "\tTO_NUMBER(SUBSTR(NVL(wqt.ASSEMBLYBATCHNO,'0#'), 0, INSTR(NVL(wqt.ASSEMBLYBATCHNO,'0#'),'#')-1)) ASC,\n" +
                "\twqt.QCFORMTEMPLATENAME \n ");
        return sb.toString();
    }

    private String getListByGHAndPartNumberTwoSql(FirstFloorQuery firstFloorQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select jobnumber,\n" +
                "    partdrawing,\n" +
                "    qcname,\n" +
                "    unreport,\n" +
                "    xfqty,\n" +
                "    reported,\n" +
                "    status\n" +
                "from QCINFODETAIL t\n" +
                "where t.jobnumber = '" + firstFloorQuery.getJobNumber() + "'\n" +
                "and t.partdrawing = '" + firstFloorQuery.getPartNumber() + "' ");
        return sb.toString();
    }

    private String getListByGHAndPartNumberSql(FirstFloorQuery queryEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select\n" +
                "    a.jobnumber,\n" +
                "    a.partdrawing,\n" +
                "    a.month,\n" +
                "    a.totalqty,\n" +
                "    a.unreport,\n" +
                "    a.xfqty,\n" +
                "    a.reported,\n" +
                "    a.status\n" +
                "from (select jobnumber,\n" +
                "       partdrawing,\n" +
                "       month,\n" +
                "       totalqty,\n" +
                "       unreport,\n" +
                "       xfqty,\n" +
                "       reported,\n" +
                "       status,\n" +
                "       ROWNUM rn " +
                "from qcinfo\n" +
                "where 1=1\n" +
                " " + ((queryEntity.getJobNumber() == null || "".equals(queryEntity.getJobNumber())) ? "" : " and qcinfo.jobnumber LIKE '%" + queryEntity.getJobNumber() + "%'\n") +
                " " + ((queryEntity.getPartNumber() == null || "".equals(queryEntity.getPartNumber())) ? "" : " and qcinfo.partdrawing LIKE '%" + queryEntity.getPartNumber() + "%'\n") +
                " and ROWNUM <= (" + queryEntity.getCurrentPage() + "  * " + queryEntity.getPageSize() + " ) " +
                " order by qcinfo.month " +
                "         ) a\n" +
                "where a.rn > ((" + queryEntity.getCurrentPage() + " - 1) * " + queryEntity.getPageSize() + ") ");
        return sb.toString();
    }
}
