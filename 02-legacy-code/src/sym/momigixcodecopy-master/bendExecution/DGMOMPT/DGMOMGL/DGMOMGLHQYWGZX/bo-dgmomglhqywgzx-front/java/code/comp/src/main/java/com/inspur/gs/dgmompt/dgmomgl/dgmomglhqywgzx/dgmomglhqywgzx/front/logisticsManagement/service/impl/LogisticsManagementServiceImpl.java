package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.service.impl;

import cn.hutool.core.net.URLDecoder;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.constants.ApiPathConstants;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.service.IlogisticsManagementService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * @Author sym
 * 物流管理
 * @name LogisticsManagementServiceImpl
 * @title null.java
 * @Date 2025:05:07 16:42:39
 **/
@Service
public class LogisticsManagementServiceImpl extends BaseService implements IlogisticsManagementService {
    @Override
    public IBqlExecuter getBqlExecuter() {
        IBqlExecuter bqlExecuter = super.getBqlExecuter();
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }
/*    private final static String CACHE_NAME = "logisticsMainList";
    private CacheManager cacheManager;
    private Cache cache;
    @PostConstruct
    public void init() {
        cacheManager = SpringBeanUtils.getBean(CacheManager.class);
        LayeringCacheSetting setting = new LayeringCacheSetting.Builder()
                .enableFirstCache()
                .enableSecondCache()
                .secondCacheExpireTime(10)
                .secondCacheTimeUnit(TimeUnit.MINUTES)
                .depict("物流主列表缓存")
                .build();
        cache = cacheManager.getCache(CACHE_NAME,setting);  // 命名根据业务
    }*/

    public static final String DEFAULT_OUT_CODE_RULE_ID = "5efba762-c5ac-4982-a192-62f20cd82a10";
    public static final String UPDATE_SETTLEMENT_DETAIL_URL = "http://10.81.132.33:5200/api/dgmompt/dgmomgl/v1.0/Material/updateSettlementDetail";
    public static final String WXMX_SQL = "    SELECT ID xbkID," +
            "    OUTSOURINGPLANDETAILID childId" +
            "    FROM DGMOMPTDGMOMGLLXCSXBK " +
            "    WHERE ID IN (%s) ";
    public static final String DEFAULT_IN_CODE_RULE_ID = "6779189f-3cca-4a1c-b815-316424c9bc9d";
    public static final String DEFAULT_OUT_FIELD = "MomOutCode";
    public static final String DEFAULT_IN_FIELD = "MomCode";
    public static final String WLGLMX_CODES_STR = "DGMOMGLSYMWLGLMX";
    public static final String LJCRKMX_CODES_STR = "DGMOMLJCRKMXSYM";
    public static final String LJZSD_CODES_STR = "DGMOMGLSYMLJZSDMX";
    public static final String GC_STR = "'101联箱轻容分厂','102蛇形管分厂','103水冷壁分厂','104容器一分厂','106燃烧器分厂','201容器二分厂'";
    public static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final List<String> WLGLMX_CODES;
    public static final List<String> LJZSDMX_CODES;
    public static final List<String> LJCRKMX_CODES;
    public static final List<String> GC_IDS;

    static {
        List<String> nodeCodes = new ArrayList<>();
        nodeCodes.add(WLGLMX_CODES_STR);
        WLGLMX_CODES = Collections.unmodifiableList(nodeCodes);

        List<String> ljzsdCodes = new ArrayList<>();
        ljzsdCodes.add(LJZSD_CODES_STR);
        LJZSDMX_CODES = Collections.unmodifiableList(ljzsdCodes);

        ArrayList<String> LJCRKCodes = new ArrayList<>();
        LJCRKCodes.add(LJCRKMX_CODES_STR);
        LJCRKMX_CODES = Collections.unmodifiableList(LJCRKCodes);

        List<String> list = Arrays.asList(
                "3192aa47-9441-44ad-b494-87a3d17d3c9a",
                "ba78a506-8f9f-49d3-8632-e548746c7b56",
                "a25ba54e-3a09-479b-aaff-d6b4181bce86",
                "14720016-072c-4752-8a16-d37d1ad866af",
                "27c506db-db09-4e6d-a44e-02eaa9eb41e6"
        );
        GC_IDS = Collections.unmodifiableList(list);
    }

    /**
     * 查询主列表数据
     *
     * @param
     * @return
     */
    @Override
    public Result<?> queryMainList(QueryMainListDto queryMainListDto, HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            RequestParametersVo vo = convertRequestParameters(request);
            LogUtil.error(String.format("物流管理主列表请求头参数%s", JSON.toJSONString(vo)));
            String sql = queryMainListSql(queryMainListDto, vo);
            String countSql = queryMainListCountSql(queryMainListDto, vo);
            LogUtil.error(String.format("物流管理主列表查询sql: %s", sql));
            List<QueryMainListVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryMainListVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            LogUtil.error(String.format("物流管理主列表查询结果%s", CollectionUtils.isEmpty(list) ? "" : list.toString()));
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }


    @Override
    public Result<?> getMomConsignee() {
        return SessionUtils.executeMethod(() -> {
            String sql = getMomConsigneeSql();
            LogUtil.error("查询收货单位（厂商）sql", sql);
            List<FactoryVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<FactoryVo>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }

    @Override
    public Result<?> getDefaultManufacturerCSM(HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            RequestParametersVo vo = convertRequestParameters(request);
            FactoryVo factoryVo = new FactoryVo();
            factoryVo.setID(vo.getFactoryId());
            factoryVo.setMOMFACTORYCODE(vo.getFactoryCode());
            factoryVo.setMOMFACTORYNAME(vo.getFactoryName());
            return Result.OK(factoryVo, "查询成功！");
        });
    }

    @Override
    public Result<?> getMomConsigneeCSM(String xbkId, HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            RequestParametersVo vo = convertRequestParameters(request);
            String sql = getMomConsigneeCSMSql();
            sql = String.format(sql, xbkId, vo.getFactoryName());
            LogUtil.error("查询收货单位（CSM厂商）sql", sql);
            List<FactoryVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<FactoryVo>() {
            });
            String inStr = list.stream()
                    .map(FactoryVo::getMOMFACTORYNAME)
                    .filter(Objects::nonNull)
                    .flatMap(s -> Arrays.stream(s.split(",")))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .distinct()
                    .map(s -> "'" + s + "'")
                    .collect(Collectors.joining(","));
            if (!inStr.isEmpty()) {
                inStr = inStr + "," + GC_STR;
            } else {
                inStr = inStr + GC_STR;
            }
            String str = getMomConsigneeSql();
            str = str + " AND MOMFACTORYNAME_CHS IN (" + inStr + ")";
            List<FactoryVo> res = getBqlExecuter().executeSelectStatement(str, new BaseConvertToList<FactoryVo>() {
            });
            return Result.OK(res, "查询成功！");
        });
    }

    public String getMomConsigneeCSMSql() {
        return "SELECT DISTINCT   T.OUTSOURCINGFACTORY MOMFACTORYNAME\n" +
                "FROM DGMOMPTOUTSOURCINGDATA T\n" +
                "         LEFT JOIN DGMOMPTOUTSOURCINGPLAN P ON P.ID = T.ParentID\n" +
                "         left join DGMOMPTDGMOMGLLXCSXBK x on p.ID = x.OUTSOURCINGPLANID \n" +
                "  WHERE\n" +
                "  X.ID = '%s'\n" +
                "  AND T.OUTSOURCINGFACTORY like '%%%s%%'";
    }

    private String getMomConsigneeSql() {
        return "select ID,\n" +
                "       MOMFACTORYNAME_CHS MOMFACTORYNAME,\n" +
                "       MOMFACTORYSHORTNAME,\n" +
                "       MOMFACTORYTYPE,\n" +
                "       MOMFACTORYCODE\n" +
                "from DGMOMPTGCJMSYMGCGL\n" +
                "where MOMDATASTATE = 0";
    }

    public RequestParametersVo convertRequestParameters(HttpServletRequest request) throws Exception {
        RequestParametersVo vo = new RequestParametersVo();
        // 获取请求头参数
        String factoryCode = getHeaderSafe(request, "factoryCode");
        String factoryNameRaw = getHeaderSafe(request, "factoryName");
        String userNameRaw = getHeaderSafe(request, "userName");
        String userCode = getHeaderSafe(request, "userCode");
        String userId = CAFContext.current.getCurrentSession().getUserId();
        // 解码（只对可能包含中文的字段）
        String factoryName = decodeUTF8(factoryNameRaw);
        String userName = (userNameRaw != null) ? decodeUTF8(userNameRaw) : CAFContext.current.getCurrentSession().getUserName();
        // 查询厂商 ID（仅在有厂商名时）
        if (factoryName != null) {
            String escapedName = factoryName.replace("'", "''");
            String sql = "select ID from DGMOMPTGCJMSYMGCGL where MOMDATASTATE = 0 and MOMFACTORYNAME_CHS = '" + escapedName + "'";
            Object factoryId = getBqlExecuter().executeScalar(sql);
            if (factoryId == null) {
                throw new Exception("未找到对应的厂商，请在MOM系统同步厂商：" + factoryName);
            }
            vo.setFactoryId(factoryId.toString());
        }
        // 封装返回对象
        vo.setFactoryCode(factoryCode);
        vo.setFactoryName(factoryName);
        vo.setUserName(userName);
        vo.setUserCode(userCode);
        vo.setUserId(userId);
        return vo;
    }

    private String decodeUTF8(String value) {
        try {
            return value != null ? URLDecoder.decode(value, StandardCharsets.UTF_8) : null;
        } catch (Exception e) {
            throw new RuntimeException("请求头解码失败: " + value, e);
        }
    }

    private String getHeaderSafe(HttpServletRequest request, String headerName) {
        String value = request.getHeader(headerName);
        return (isNotBlank(value)) ? value : null;
    }


    private String buildCacheKey(QueryMainListDto dto) {
        //  DTO 的部分字段 + hash，避免 key 太长
        String s = DigestUtils.md5DigestAsHex(JSON.toJSONString(dto).getBytes());
        return "logistics:list:" + s;
    }


    private String queryMainListCountSql(QueryMainListDto dto, RequestParametersVo vo) {
        String s = buildFilterConditions(dto, vo);
        String selectColumns = "   COUNT(DISTINCT m.ID) COUNT \n";
        String fromWhere = " FROM DGMOMPTDGMOMGLSYMWLGL m\n" +
                "  LEFT JOIN (SELECT PARENTID,\n" +
                "                           CASE\n" +
                "                               WHEN MIN(NVL(QUALITYINSPECTIONSTATUS, '0')) = '1'\n" +
                "                                   AND MAX(NVL(QUALITYINSPECTIONSTATUS, '0')) = '1'\n" +
                "                                   THEN '1'\n" +
                "                               ELSE '0'\n" +
                "                               END AS MainQualityStatus\n" +
                "                    FROM DGMOMPTDGMOMGLSYMWLGLMX\n" +
                "                    where MOMDATASTATE = 0\n" +
                "                    GROUP BY PARENTID) qs ON qs.PARENTID = m.ID " +
                "       left join DGMOMPTDGMOMGLSYMWLGLMX mx on mx.PARENTID = m.ID\n" +
                "       LEFT JOIN DGMOMPTDGMOMGLLXCSXBK x on mx.MOMXBKID = x.ID " +
                "       left join DGMOMPTOUTSOURCINGPLAN p on p.ID = x.OUTSOURCINGPLANID" +
                " WHERE m.MOMDATASTATE = 0\n" + s;

        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql;
    }

    @Override
    public Result<?> queryWXXBKList(QueryMainListDto queryMainListDto, HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            RequestParametersVo vo = convertRequestParameters(request);
            String sql = queryWXXBKListSql(queryMainListDto, vo);
            LogUtil.error("外协线边库查询sql", sql);
            List<QueryMainListVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryMainListVo>() {
            });
            LogUtil.error("外协线边库查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            String countListSql = queryWXXBKCountListSql(queryMainListDto, vo);
            Object o = getBqlExecuter().executeScalar(countListSql);
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    private String queryWXXBKCountListSql(QueryMainListDto dto, RequestParametersVo vo) {
        String s = buildWXXBKFilterConditions(dto, vo);
        String selectColumns = "    COUNT(1) COUNT\n";
        String fromWhere = " from DGMOMPTDGMOMGLLXCSXBK x\n" +
                "         left join DGMOMPTOUTSOURCINGPLAN p on p.ID = x.OUTSOURCINGPLANID\n " +
                "         left join DGMOMPTGCJMSYMGCGL g on g.ID = x.WORKSHOPID \n" +
                "         left join DGMOMPTCOMPONENTBATCHORDER b on b.ID = x.MOMBATCHPRODUCTIONORDERID \n" +
                " where x.MOMDATASTATE = 0 AND x.MOMNUMBER > NVL(x.MomShipmentQuantity,0)  " + s;
        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql;
    }

    @Override
    public Result<?> queryChildList(QueryMainListDto queryMainListDto) {
        return SessionUtils.executeMethod(() -> {
            String sql = queryChildListByMainIdSql(queryMainListDto);
            LogUtil.infoWithTag("物流明细查询sql", sql);
            List<QueryMainListVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryMainListVo>() {
            });
            LogUtil.infoWithTag("物流明细查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            return Result.OK(list);
        });
    }

    /**
     * 保存------ 没有只保存情况
     * 保存+发货------ 发货现逻辑是物流明细全发，不存在部分发货情况
     *
     * @param saveWlDto
     * @param request
     * @return
     */

    @Override
    public Result<?> saveWLInfo(SaveWlDto saveWlDto, HttpServletRequest request) {
        if (saveWlDto == null || CollectionUtils.isEmpty(saveWlDto.getChildDtoList())) {
            return Result.error("保存数据不能为空！");
        }
        List<SaveWlChildDto> childDtoList = saveWlDto.getChildDtoList();
        boolean hasNullDto = childDtoList.stream().anyMatch(Objects::isNull);
        if (hasNullDto) {
            return Result.error("子表数据不能存在空项！");
        }
        boolean hasEmptyXbkId = childDtoList.stream().anyMatch(dto -> dto.getXbkID() == null || dto.getXbkID().trim().isEmpty());
        if (hasEmptyXbkId) {
            return Result.error("线边库ID（xbkID）不能为空！");
        }
        List<SaveWlChildDto> distinctList = new ArrayList<>(
                childDtoList.stream()
                        .collect(Collectors.toMap(
                                SaveWlChildDto::getXbkID,
                                dto -> dto,
                                (existing, replacement) -> existing
                        ))
                        .values()
        );
        if (distinctList.size() != childDtoList.size()) {
            return Result.error("请勿添加重复数据！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp wlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLBMETAID.getMetaId());
            IStandardLcp csxbkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.CSXBKMETAID.getMetaId());
            String mainId = isNotBlank(saveWlDto.getMainId()) ? saveWlDto.getMainId() : wlLcp.retrieveDefault().getID();
            RequestParametersVo vo = convertRequestParameters(request);
            ModifyChangeDetail mainChange = buildMainChange(saveWlDto, mainId, vo.getUserId(), vo.getUserName());
            if (isNotBlank(vo.getUserName())) {
                ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                if (isNotBlank(saveWlDto.getMainId())) {
                    updateInfoChange.getPropertyChanges().put("CreatedBy", vo.getUserName());
                }
                updateInfoChange.getPropertyChanges().put("LastChangedBy", vo.getUserName());
                mainChange.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
            } else {
                throw new Exception("用户名不能为空，请登录再试！");
            }
            // 如果是发货，更新物流状态 + 外协线边库发货数量 判断xbk的收货单位是否为null，为null就更新ReceivingUnitStatus  是否更新收货单位 （0 ：否  1：是）
            if ("1".equals(saveWlDto.getFlag())) {
                mainChange.getPropertyChanges().put("MomLogisticsStatus", "1");
                boolean b = childDtoList.stream().anyMatch(dto -> isNotBlank(dto.getMomConsigneeID()) && EntityIdEnum.WORK_SHOP_ID_201.getMetaId().equals(dto.getMomConsigneeID()));
                //任意收货车间为201车间推送数据到wmss系统
                if (b) {
                    Map<String, Object> handleData = handleData(saveWlDto, childDtoList);
                    LogUtil.error(String.format("请求WMS入库参数：{%s}", JSON.toJSONString(handleData)));
                    //请求立库系统入库
                    pushCompToWMS(handleData);
                }
                for (SaveWlChildDto childDto : saveWlDto.getChildDtoList()) {
                    BigDecimal totalShipment = getTotalShipmentQuantity(childDto.getXbkID()).add(childDto.getNumber());
                    RespectiveRetrieveResult retrieve = csxbkLcp.retrieve(childDto.getXbkID());
                    if (retrieve != null) {
                        IEntityData data = retrieve.getData();
                        if (data == null) {
                            throw new Exception("未查询到厂商计划id，请排查计划是否已撤回！");
                        }
                        Object momNumber = data.getValue("momNumber");
                        if (momNumber != null && new BigDecimal(momNumber.toString()).compareTo(totalShipment) < 0) {
                            throw new Exception("发货数量已超过需求数量！");
                        }
                    }
                    ModifyChangeDetail xbkChange = new ModifyChangeDetail(childDto.getXbkID());
                    xbkChange.getPropertyChanges().put("MomShipmentQuantity", totalShipment.intValue());
                    //判断xbk的收货单位是否为null，为null就更新ReceivingUnitStatus
                    if (pdReceivingUnit(childDto.getXbkID())) {
                        xbkChange.getPropertyChanges().put("ReceivingUnit", saveWlDto.getMomConsignee());
                        xbkChange.getPropertyChanges().put("ReceivingUnitStatus", "1");
                    }
                    xbkChange.getPropertyChanges().put("MomCreateEdit", buildChangeDetailFromRequest(request));
                    csxbkLcp.modify(xbkChange);
                    //更新外协外委明细
                    updateOutsourcingShipNum(totalShipment, vo.getUserName(), childDto.getXbkID());
                }
            }
            for (SaveWlChildDto childDto : saveWlDto.getChildDtoList()) {
                String childId = isNotBlank(childDto.getChildId()) ? childDto.getChildId() : wlLcp.retrieveDefaultChild(WLGLMX_CODES, Collections.singletonList(mainId)).getID();
                ModifyChangeDetail childChange = buildChildChange(childDto, childId);
                ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                if (isNotBlank(saveWlDto.getMainId())) {
                    updateInfoChange.getPropertyChanges().put("CreatedBy", vo.getUserName());
                }
                updateInfoChange.getPropertyChanges().put("LastChangedBy", vo.getUserName());
                childChange.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
                mainChange.addChildChangeSet(WLGLMX_CODES_STR, childChange);
                wlLcp.modify(mainChange);
            }
            wlLcp.modify(mainChange);
            wlLcp.save();
            csxbkLcp.save();
            return Result.OK("1".equals(saveWlDto.getFlag()) ? "发货成功！" : "保存成功！");
        });

    }

    public ValueObjModifyChangeDetail buildChangeDetailFromRequest(HttpServletRequest request) throws Exception {
        RequestParametersVo vo = convertRequestParameters(request);
        ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
        updateInfoChange.getPropertyChanges().put("LastChangedBy", vo.getUserName());
        return updateInfoChange;
    }

    /**
     * 更新外协明细发货数量
     *
     * @param shipNum  发货数量
     * @param userName 当前操作人
     * @param xbkId    子表ID（DGMOMPTDGMOMGLLXCSXBK 表主键）
     * @throws Exception 更新失败时抛出异常
     */
    public void updateOutsourcingShipNum(BigDecimal shipNum, String userName, String xbkId) throws Exception {
        String sql = String.format(
                "UPDATE DGMOMPTOUTSOURCINGDETAIL " +
                        "SET SHIPNUM = %s, MOMCREATEEDIT_LASTCHANGEDBY = '%s', MOMCREATEEDIT_LASTCHANGEDON = SYSDATE " +
                        "WHERE ID = ( " +
                        "    SELECT OUTSOURINGPLANDETAILID " +
                        "    FROM DGMOMPTDGMOMGLLXCSXBK " +
                        "    WHERE ID = '%s' " +
                        ")",
                shipNum.toPlainString(), userName, xbkId
        );
        try {
            getBqlExecuter().executeBqlStatement(sql);
        } catch (Exception e) {
            throw new Exception("更新外协发货数量失败，xbkId: " + xbkId, e);
        }
    }

    /**
     * 更新外协明细收货数量
     *
     * @param shipNum  发货数量
     * @param userName 当前操作人
     * @param xbkId    （DGMOMPTDGMOMGLLXCSXBK 表主键）
     * @throws Exception 更新失败时抛出异常
     */
    public void updateOutsourcingReceiptNum(BigDecimal shipNum, String userName, String xbkId) throws Exception {
        String sql = String.format(
                "UPDATE DGMOMPTOUTSOURCINGDETAIL " +
                        "SET RECEIPTNUM = RECEIPTNUM + %s, MOMCREATEEDIT_LASTCHANGEDBY = '%s', MOMCREATEEDIT_LASTCHANGEDON = SYSDATE " +
                        "WHERE ID = ( " +
                        "    SELECT OUTSOURINGPLANDETAILID " +
                        "    FROM DGMOMPTDGMOMGLLXCSXBK " +
                        "    WHERE ID = '%s' " +
                        ")",
                shipNum.toPlainString(), userName, xbkId
        );
        try {
            getBqlExecuter().executeBqlStatement(sql);
        } catch (Exception e) {
            throw new Exception("更新外协线边库明细收货数量失败，xbkId: " + xbkId, e);
        }
    }


    private Boolean pdReceivingUnit(String xbkID) {
        String sql = "select RECEIVINGUNIT\n" +
                "from DGMOMPTDGMOMGLLXCSXBK\n" +
                "where ID = '" + xbkID + "'";
        Object o = getBqlExecuter().executeScalar(sql);
        return o == null ? true : false;
    }

    private ModifyChangeDetail buildMainChange(SaveWlDto dto, String mainId, String userId, String userName) {
        ModifyChangeDetail change = new ModifyChangeDetail(mainId);
        change.getPropertyChanges().put("MomDeliveryTime", (isNotBlank(dto.getFlag()) && "1".equals(dto.getFlag())) ? Date.from(dto.getMomDeliveryTime().atZone(ZoneId.systemDefault()).toInstant()) : null);
        change.getPropertyChanges().put("MomShipper", (isNotBlank(dto.getFlag()) && "1".equals(dto.getFlag())) ? userName : null);
        change.getPropertyChanges().put("MomShipperID", (isNotBlank(dto.getFlag()) && "1".equals(dto.getFlag())) ? userId : null);
        change.getPropertyChanges().put("MomShipperUrl", (isNotBlank(dto.getFlag()) && "1".equals(dto.getFlag())) ? dto.getMomShipperUrl() : null);
        change.getPropertyChanges().put("MomDispatcher", dto.getMomDispatcher());
        change.getPropertyChanges().put("MomDispatcherID", dto.getMomDispatcherID());
        change.getPropertyChanges().put("MomConsignee", dto.getMomConsignee());
        change.getPropertyChanges().put("MomConsigneeID", dto.getMomConsigneeID());
        change.getPropertyChanges().put("MomTransferNumber", dto.getMomTransferNumber());
        change.getPropertyChanges().put("MomLogisticsStatus", "0");
        return change;
    }

    private ModifyChangeDetail buildChildChange(SaveWlChildDto dto, String childId) {
        ModifyChangeDetail change = new ModifyChangeDetail(childId);
        change.getPropertyChanges().put("MomJobNumber", dto.getJobNumber());
        change.getPropertyChanges().put("MomPartDrawingNumber", dto.getPartNumber());
        change.getPropertyChanges().put("MomComponentDrawing", dto.getComponentNumber());
        change.getPropertyChanges().put("MomXBKId", dto.getXbkID());
        change.getPropertyChanges().put("MomShipmentQuantity", dto.getNumber());
        change.getPropertyChanges().put("MomBatchId", dto.getMomBatchId());
        change.getPropertyChanges().put("MomPartPlanId", dto.getPartOrderPlanId());
        change.getPropertyChanges().put("MomComponentId", dto.getMomComponentId());
        change.getPropertyChanges().put("MomComponentName", dto.getMomComponentName());
        change.getPropertyChanges().put("MomConsignee", dto.getMomConsignee());
        change.getPropertyChanges().put("MomConsigneeID", dto.getMomConsigneeID());
        change.getPropertyChanges().put("MomProcess", dto.getProcess());
        return change;
    }

    private BigDecimal getTotalShipmentQuantity(String xbkID) {
        String sql = getMomShipmentQuantitySql(xbkID);
        Object result = getBqlExecuter().executeScalar(sql);
        return result != null ? new BigDecimal(result.toString()) : BigDecimal.ZERO;
    }


    private String getMomShipmentQuantitySql(String xbkID) {
        return "select\n" +
                "    MOMSHIPMENTQUANTITY\n" +
                "from DGMOMPTDGMOMGLLXCSXBK\n" +
                "where MOMDATASTATE = 0\n" +
                "  and ID = '" + xbkID + "'";
    }

    @Override
    public Result<?> getJobNumber(GhBjhLjhDto ghBjhLjhDto, HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            String sql = "select distinct m.MOMJOBNUMBER\n" +
                    "FROM DGMOMPTDGMOMGLSYMWLGLMX m\n" +
                    "         join DGMOMPTDGMOMGLSYMWLGL w on m.PARENTID = w.ID\n" +
                    "where m.MOMDATASTATE = 0\n" +
                    "  and w.MOMDATASTATE = 0\n" +
                    "  and w.MomLogisticsStatus = '" + ghBjhLjhDto.getStatus() + "'";
            RequestParametersVo vo = convertRequestParameters(request);
            if (isNotBlank(vo.getFactoryName())) {
                sql = sql + " AND (m.MOMDISPATCHER = '" + escapeSql(vo.getFactoryName()) + "' OR  m.MOMCONSIGNEE = '" + escapeSql(vo.getFactoryName()) + "' )";
            } else {
                String factoryId = new CommonMethods().getDefaultFactoryId();
                if (isNotBlank(factoryId)) {
                    sql = sql + " AND (m.MomDispatcherID in (" + factoryId + ")  OR m.MomConsigneeID in (" + factoryId + ")) ";
                }
            }

            LogUtil.error("工号查询sql", sql);
            List<GhBjhLjhVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GhBjhLjhVo>() {
            });
            LogUtil.error("工号查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            return Result.OK(list);
        });
    }

    @Override
    public Result<?> getPartNumber(GhBjhLjhDto ghBjhLjhDto) {
        return SessionUtils.executeMethod(() -> {
            String sql = "select distinct m.MOMPARTDRAWINGNUMBER\n" +
                    "FROM DGMOMPTDGMOMGLSYMWLGLMX m\n" +
                    "         join DGMOMPTDGMOMGLSYMWLGL w on m.PARENTID = w.ID\n" +
                    "where m.MOMDATASTATE = 0\n" +
                    "  and w.MOMDATASTATE = 0\n" +
                    "  and w.MomLogisticsStatus = '" + ghBjhLjhDto.getStatus() + "' \n" +
                    "  and m.MOMJOBNUMBER = '" + ghBjhLjhDto.getJobNumber() + "'";
            LogUtil.error("部件号查询sql", sql);
            List<GhBjhLjhVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GhBjhLjhVo>() {
            });
            LogUtil.error("部件号查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            return Result.OK(list);
        });
    }

    @Override
    public Result<?> getCompNumber(GhBjhLjhDto ghBjhLjhDto) {
        return SessionUtils.executeMethod(() -> {
            String sql = "select distinct m.MOMCOMPONENTDRAWING\n" +
                    "FROM DGMOMPTDGMOMGLSYMWLGLMX m\n" +
                    "         join DGMOMPTDGMOMGLSYMWLGL w on m.PARENTID = w.ID\n" +
                    "where m.MOMDATASTATE = 0\n" +
                    "  and w.MOMDATASTATE = 0\n" +
                    "  and w.MomLogisticsStatus = '" + ghBjhLjhDto.getStatus() + "' \n" +
                    "  and m.MOMJOBNUMBER = '" + ghBjhLjhDto.getJobNumber() + "'\n" +
                    "  and m.MOMPARTDRAWINGNUMBER = '" + ghBjhLjhDto.getPartNumber() + "'";
            LogUtil.error("部件号查询sql", sql);
            List<GhBjhLjhVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GhBjhLjhVo>() {
            });
            LogUtil.error("部件号查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            return Result.OK(list);
        });
    }

    @Override
    public Result<?> deleteChildData(DeleteDto deleteDto, HttpServletRequest request) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (deleteDto == null) {
                throw new Exception("请选择需要删除的数据！");
            }
            IStandardLcp wlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLBMETAID.getMetaId());
            RequestParametersVo vo = convertRequestParameters(request);
            //批量删除主表
            if (deleteDto.getFlag().equals("0")) {
                List<String> mainIds = deleteDto.getMainIds();
                for (String mainId : mainIds) {
                    ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                    mainChange.getPropertyChanges().put("MomDataState", true);
                    mainChange.getPropertyChanges().put("MomCreateEdit", buildChangeDetailFromRequest(request));
                    wlLcp.modify(mainChange);
                    String sql = "update DGMOMPTDGMOMGLSYMWLGLMX\n" +
                            "set MOMDATASTATE                = 1,\n" +
                            "    MOMCREATEEDIT_LASTCHANGEDBY = '" + vo.getUserName() + "',\n" +
                            "    MOMCREATEEDIT_LASTCHANGEDON = sysdate\n" +
                            "where MOMDATASTATE = 0\n" +
                            "  and PARENTID = '" + mainId + "'";
                    getBqlExecuter().executeBqlStatement(sql);

                }
            } else {
                List<String> childIds = deleteDto.getChildId();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(deleteDto.getMainId());
                mainChange.getPropertyChanges().put("MomCreateEdit", buildChangeDetailFromRequest(request));
                for (String childId : childIds) {
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
                    childChange.getPropertyChanges().put("MomDataState", true);
                    childChange.getPropertyChanges().put("MomCreateEdit", buildChangeDetailFromRequest(request));
                    mainChange.addChildChangeSet(WLGLMX_CODES_STR, childChange);
                    wlLcp.modify(mainChange);
                }
                String sql = "select count(1) COUNT\n" +
                        "from DGMOMPTDGMOMGLSYMWLGLMX\n" +
                        "where MOMDATASTATE = 0\n" +
                        "  and PARENTID = '" + deleteDto.getMainId() + "'";
                Object o = getBqlExecuter().executeScalar(sql);
                if (o.equals("0")) {
                    mainChange.getPropertyChanges().put("MomDataState", true);
                    wlLcp.modify(mainChange);
                }
            }
            wlLcp.save();
            return Result.OK("删除成功");
        });
    }

    /**
     * 1.更新物流主表状态为已收货
     * 2.更新厂商线边库收货数量
     * 3.根据厂商线边库id查询外协计划明细，更新外协明细收货数量
     * 4.收货车间为101-106以及201车间，走零件入库逻辑
     * 5.异步调用霞姐结算业务接口
     *
     * @param receivingDto
     * @param request
     * @return
     */
    @Override
    public Result<?> batchReceiving(ReceivingDto receivingDto, HttpServletRequest request) {
        return SessionUtils.executeMethodWithSW(() -> {
            validateReceivingInput(receivingDto);
            IStandardLcp wlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLBMETAID.getMetaId());
            IStandardLcp csxbkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.CSXBKMETAID.getMetaId());
            IStandardLcp ljcrkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.LJCRKMETAID.getMetaId());
            RequestParametersVo vo = convertRequestParameters(request);
            List<Map<String, Object>> settlementList = new ArrayList<>();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(receivingDto.getMainId());
            for (SaveWlChildDto childDto : receivingDto.getChildList()) {
//                ModifyChangeDetail childChange = buildChildChange(childDto, childDto.getChildId());
                ModifyChangeDetail childChange = new ModifyChangeDetail(childDto.getChildId());
                childChange.getPropertyChanges().put("MomReceivedQuantity", childDto.getNumber());
                childChange.getPropertyChanges().put("MomConsigneeUser", vo.getUserName());
                childChange.getPropertyChanges().put("MomConsigneeUserId", vo.getUserId());
                childChange.getPropertyChanges().put("MomConsigneeUserUrl", childDto.getMomConsigneeUserUrl());
                childChange.getPropertyChanges().put("MomConsigneeTime", new Date());
                mainChange.addChildChangeSet(WLGLMX_CODES_STR, childChange);
                //更新厂商线边库信息
                updateCsxbkReceivedNumber(childDto, request);
                Map<String, Object> map = new HashMap<>();
                map.put("xbkId", childDto.getXbkID());
                map.put("receiptnum", childDto.getNumber());
                settlementList.add(map);
            }
            wlLcp.modify(mainChange);
            List<String> xbkIds = receivingDto.getChildList()
                    .stream()
                    .map(SaveWlChildDto::getXbkID)
                    .collect(Collectors.toList());
            List<SaveWlChildDto> list = getBqlExecuter().executeSelectStatement(String.format(WXMX_SQL, StringConvertUtil.listConvertInString(xbkIds)), new BaseConvertToList<SaveWlChildDto>() {
            });
            for (Map<String, Object> map : settlementList) {
                list.stream().forEach(xbk -> {
                    if (map.get("xbkId").equals(xbk.getXbkID())) {
                        map.put("outsouringplandetailid", xbk.getChildId());
                    }
                });
            }
            Map<String, List<SaveWlChildDto>> groupedChildList = groupChildListByPlanId(receivingDto.getChildList());
            if (!groupedChildList.isEmpty()) {
                handlePartsStorageLogic(groupedChildList, ljcrkLcp, receivingDto, request);
            }
            wlLcp.save();
            csxbkLcp.save();
            ljcrkLcp.save();
            //更新物流主表状态
            String sql = updateMainStatus(receivingDto.getMainId());
            int i = getBqlExecuter().executeBqlStatement(sql);
            if (i == 0) {
                throw new Exception("物流状态更新失败！");
            }
            //调用霞姐接口-----结算业务需要
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
                @Override
                public void afterCommit() {
                    CompletableFuture.runAsync(() -> {
                        for (Map<String, Object> map : settlementList) {
                            try {
                                SendHttpUtil.sendHttpPost(UPDATE_SETTLEMENT_DETAIL_URL, map, null, null);
                            } catch (Exception e) {
                                LogUtil.error("============物流收货=============调用结算接口失败: ", map, e);
                            }
                        }
                    });
                }
            });
            return Result.OK("收货成功！");
        });
    }

    @Override
    public Result<?> batchReceiving201(List<BatchReceiving201> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("请至少选择一条数据进行收货！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            IStandardLcp wlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLBMETAID.getMetaId());
            IStandardLcp csxbkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.CSXBKMETAID.getMetaId());
            IStandardLcp ljcrkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.LJCRKMETAID.getMetaId());
            CodeRuleBEAssignService codeRuleService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
            List<Map<String, Object>> settlementList = new ArrayList<>();
            List<String> transferNos = list.stream()
                    .map(e -> e.getMomTransferNumber() == null ? null : e.getMomTransferNumber().trim())
                    .filter(Objects::nonNull)
                    .filter(s -> !s.isEmpty())
                    .distinct()
                    .collect(Collectors.toList());
            if (transferNos.isEmpty()) {
                throw new Exception("转运单号不能为空");
            }
            // 查询所有明细并按转运单号分组
            String sql = getWLDetail201Sql(transferNos);
            List<BatchReceivingVo201> res = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<BatchReceivingVo201>() {
            });
            if (CollectionUtils.isEmpty(res)) {
                throw new Exception("根据转运单号未查询到物流明细数据，无法收货");
            }
            Map<String, List<BatchReceivingVo201>> group = res.stream()
                    .collect(Collectors.groupingBy(item -> Optional.ofNullable(item.getMomTransferNumber()).orElse("")));
            List<String> missing = new ArrayList<>();
            for (BatchReceiving201 receiving201 : list) {
                String key = receiving201.getMomTransferNumber() == null ? "" : receiving201.getMomTransferNumber().trim();
                List<BatchReceivingVo201> childList = group.get(key);
                if (CollectionUtils.isEmpty(childList)) {
                    missing.add(key);
                }
            }
            if (!missing.isEmpty()) {
                throw new Exception("未查询到以下转运单号的物流明细：" + missing.stream().distinct().collect(Collectors.joining(",")));
            }
            for (BatchReceiving201 receiving201 : list) {
                String key = receiving201.getMomTransferNumber() == null ? "" : receiving201.getMomTransferNumber().trim();
                List<BatchReceivingVo201> childList = group.get(key);
                BatchReceivingVo201 vo201 = childList.get(0);
                ModifyChangeDetail mainChange = new ModifyChangeDetail(vo201.getMainId());
                for (BatchReceivingVo201 childDto : childList) {
                    if (!isNotBlank(receiving201.getMomConsigneeUserId())) {
                        String getUserSql = " select ID momConsigneeUserId,\n" +
                                "       code momConsigneeUserCode ,\n" +
                                "       NAME_CHS momConsigneeUser\n" +
                                "from GSPUSER\n" +
                                "where CODE = '" + receiving201.getMomConsigneeUserCode() + "' ";
                        List<BatchReceiving201> user = getBqlExecuter().executeSelectStatement(getUserSql, new BaseConvertToList<BatchReceiving201>() {
                        });
                        if (CollectionUtils.isEmpty(user)) {
                            throw new Exception("未查询到收货人信息，无法收货");
                        }
                        BatchReceiving201 userInfo = user.get(0);
                        receiving201.setMomConsigneeUserId(userInfo.getMomConsigneeUserId());
                        receiving201.setMomConsigneeUser(userInfo.getMomConsigneeUser());
                    }
                    ModifyChangeDetail change = new ModifyChangeDetail(childDto.getChildId());
                    change.getPropertyChanges().put("MomReceivedQuantity", childDto.getShipmentQuantity());
                    change.getPropertyChanges().put("MomConsigneeUser", receiving201.getMomConsigneeUser());
                    change.getPropertyChanges().put("MomConsigneeUserId", receiving201.getMomConsigneeUserId());
                    change.getPropertyChanges().put("MomConsigneeTime", new Date());
                    mainChange.addChildChangeSet(WLGLMX_CODES_STR, change);
                    String consigneeUserEscaped = receiving201.getMomConsigneeUser() == null ? "" : receiving201.getMomConsigneeUser().replace("'", "''");
                    String updateXBKSQL = "update DGMOMPTDGMOMGLLXCSXBK \n" +
                            "set ReceivdNumber = NVL(ReceivdNumber,0) + " + childDto.getShipmentQuantity() + ", \n" +
                            "    MOMCREATEEDIT_LASTCHANGEDON = sysdate, \n" +
                            "    MOMCREATEEDIT_LASTCHANGEDBY = '" + consigneeUserEscaped + "' \n" +
                            "where NVL(ReceivdNumber,0) + " + childDto.getShipmentQuantity() + " <= MOMSHIPMENTQUANTITY AND ID = '" + childDto.getXbkID() + "' ";
                    int i = getBqlExecuter().executeBqlStatement(updateXBKSQL);
                    if (i == 0) {
                        throw new Exception("更新厂商计划收货数量失败,收货数量已超过发货数量，请刷新页面或者核对数据是否已收货！");
                    }
                    // 更新外协明细收货数量 DGMOMPTOUTSOURCINGDETAIL
                    updateOutsourcingReceiptNum(childDto.getShipmentQuantity(), receiving201.getMomConsigneeUser(), childDto.getXbkID());
                    Map<String, Object> map = new HashMap<>();
                    map.put("xbkId", childDto.getXbkID());
                    map.put("receiptnum", childDto.getShipmentQuantity());
                    map.put("outsouringplandetailid", childDto.getOutSouringPlanDetailId());
                    settlementList.add(map);
                }
                // 修改物流主表
                wlLcp.modify(mainChange);
                // 处理零件入库（按厂商计划分组）
                Map<String, List<BatchReceivingVo201>> groupedChildList = childList.stream()
                        .filter(dto -> GC_IDS.contains(dto.getConsigneeId()))
                        .collect(Collectors.groupingBy(BatchReceivingVo201::getMomPartPlanId));
                if (!groupedChildList.isEmpty()) {
                    ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                    updateInfoChange.getPropertyChanges().put("LastChangedBy", receiving201.getMomConsigneeUser());
                    for (Map.Entry<String, List<BatchReceivingVo201>> entry : groupedChildList.entrySet()) {
                        String planId = entry.getKey();
                        List<BatchReceivingVo201> childDtos = entry.getValue();
                        IEntityData mainData = ljcrkLcp.retrieveDefault();
                        ModifyChangeDetail rkMainChange = new ModifyChangeDetail(mainData.getID());
                        String code = codeRuleService.generate(EntityIdEnum.LJCRKMETAID.getMetaId(), DEFAULT_IN_FIELD, null, DEFAULT_IN_CODE_RULE_ID);
                        rkMainChange.getPropertyChanges().put(DEFAULT_IN_FIELD, code);
                        BatchReceivingVo201 vo202 = childDtos.get(0);
                        String consigneeId = vo202.getConsigneeId();
                        String consignee = vo202.getConsignee();
                        rkMainChange.getPropertyChanges().put("MomDocumentType", "0");
                        rkMainChange.getPropertyChanges().put("MomDocumentState", "1");
                        rkMainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                        rkMainChange.getPropertyChanges().put("MomManufacturers", consignee);
                        if (EntityIdEnum.WORK_SHOP_ID_101.getMetaId().equals(consigneeId)) {
                            setAssociation(rkMainChange, "MomWarehouseId", "832b735b-3fd5-455f-a72a-82ba9d7bc5b9");
                        }
                        if (EntityIdEnum.WORK_SHOP_ID_102.getMetaId().equals(consigneeId)) {
                            setAssociation(rkMainChange, "MomWarehouseId", "36ba5edb-51a1-4ff7-9189-42283e21b4bd");
                        }
                        if (EntityIdEnum.WORK_SHOP_ID_103.getMetaId().equals(consigneeId)) {
                            setAssociation(rkMainChange, "MomWarehouseId", "85209d34-7dcd-4950-a255-7df7e17853be");
                        }
                        if (EntityIdEnum.WORK_SHOP_ID_104.getMetaId().equals(consigneeId)) {
                            setAssociation(rkMainChange, "MomWarehouseId", "9730d3fb-f277-4ca1-970a-1a295a0b891d");
                        }
                        if (EntityIdEnum.WORK_SHOP_ID_106.getMetaId().equals(consigneeId)) {
                            setAssociation(rkMainChange, "MomWarehouseId", "c7c7ff04-10f0-48f8-bdcd-00ff22fd74a7");
                        }
                        if (EntityIdEnum.WORK_SHOP_ID_201.getMetaId().equals(consigneeId)) {
                            setAssociation(rkMainChange, "MomWarehouseId", "543a4b96-e178-42ae-bfdf-da63f2f171b8");
                        }
                        setAssociation(rkMainChange, "MomHandledBy", receiving201.getMomConsigneeUserId());
                        setAssociation(rkMainChange, "MomProductionPlan", planId);
                        rkMainChange.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
                        for (BatchReceivingVo201 childDto : childDtos) {
                            IEntityData childData = ljcrkLcp.retrieveDefaultChild(LJCRKMX_CODES, Collections.singletonList(mainData.getID()));
                            ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                            setAssociation(childChange, "MomPartList", childDto.getMomComponentId());
                            childChange.getPropertyChanges().put("MomCurrentInventory", childDto.getShipmentQuantity());
                            childChange.getPropertyChanges().put("MomNumber", childDto.getShipmentQuantity());
                            childChange.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
                            rkMainChange.addChildChangeSet(LJCRKMX_CODES_STR, childChange);
                        }
                        ljcrkLcp.modify(rkMainChange);
                    }
                }
                // 保存变更
                wlLcp.save();
                csxbkLcp.save();
                ljcrkLcp.save();
                // 更新物流主表状态
                String update = updateMainStatus(vo201.getMainId());
                int i = getBqlExecuter().executeBqlStatement(update);
                if (i == 0) {
                    throw new Exception("物流状态更新失败！");
                }
            }
            // 调用结算接口（异步）
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
                @Override
                public void afterCommit() {
                    CompletableFuture.runAsync(() -> {
                        for (Map<String, Object> map : settlementList) {
                            try {
                                SendHttpUtil.sendHttpPost(UPDATE_SETTLEMENT_DETAIL_URL, map, null, null);
                            } catch (Exception e) {
                                LogUtil.error("============物流收货=============调用结算接口失败: ", map, e);
                            }
                        }
                    });
                }
            });
            return Result.OK("收货成功！");
        });
    }

    private String getWLDetail201Sql(List<String> transferNumbers) {
        return " select w.ID                   mainID,\n" +
                "       w.MOMTRANSFERNUMBER    momTransferNumber,\n" +
                "       x.OUTSOURINGPLANDETAILID outSouringPlanDetailId,\n" +
                "       mx.ID                  childId,\n" +
                "       mx.MOMXBKID            xbkID,\n" +
                "       mx.MomPartPlanId       momPartPlanId,\n" +
                "       mx.MomComponentId      momComponentId,\n" +
                "       mx.MOMCONSIGNEEID      consigneeId,\n" +
                "       mx.MOMCONSIGNEE        consignee,\n" +
                "       mx.MOMSHIPMENTQUANTITY shipmentQuantity\n" +
                "from DGMOMPTDGMOMGLSYMWLGL w\n" +
                "         left join DGMOMPTDGMOMGLSYMWLGLMX mx on w.ID = mx.PARENTID\n" +
                "         left join DGMOMPTDGMOMGLLXCSXBK x on mx.MOMXBKID = x.ID\n" +
                "where w.MOMDATASTATE = 0\n" +
                "  and mx.MOMDATASTATE = 0\n" +
                "  and w.MOMTRANSFERNUMBER IN( " + StringConvertUtil.listConvertInString(transferNumbers) + ")";
    }

    @Override
    public Result<?> scanToReceiveGoods(List<String> wlmxIds, HttpServletRequest request) {
        if (CollectionUtils.isEmpty(wlmxIds)) {
            return Result.error("扫码收货数据不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp wlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLBMETAID.getMetaId());
            IStandardLcp csxbkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.CSXBKMETAID.getMetaId());
            IStandardLcp ljcrkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.LJCRKMETAID.getMetaId());
            RequestParametersVo vo = convertRequestParameters(request);
            List<QueryCompVo> res = queryWLMXList(wlmxIds);
            if (CollectionUtils.isEmpty(res)) {
                throw new Exception("根据物流明细id查询数据失败！");
            }
            QueryCompVo queryCompVo = res.get(0);
//            Map<String, Object> handleData = handleData(queryCompVo, res);
//            //请求立库系统入库
//            pushCompToWMS(handleData);
            List<Map<String, Object>> settlementList = new ArrayList<>();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(queryCompVo.getMAINID());
            for (QueryCompVo childDto : res) {
                ModifyChangeDetail childChange = new ModifyChangeDetail(childDto.getCHILDID());
                childChange.getPropertyChanges().put("MomReceivedQuantity", childDto.getMomShipmentQuantity());
                childChange.getPropertyChanges().put("MomConsigneeUser", vo.getUserName());
                childChange.getPropertyChanges().put("MomConsigneeUserId", vo.getUserId());
                childChange.getPropertyChanges().put("MomConsigneeTime", new Date());
                mainChange.addChildChangeSet(WLGLMX_CODES_STR, childChange);
                //更新厂商线边库信息
                SaveWlChildDto dto = new SaveWlChildDto();
                dto.setXbkID(childDto.getMOMXBKID());
                dto.setNumber(childDto.getMomShipmentQuantity());
                updateCsxbkReceivedNumber(dto, request);
                Map<String, Object> map = new HashMap<>();
                map.put("xbkId", childDto.getMOMXBKID());
                map.put("receiptnum", childDto.getMomShipmentQuantity());
                settlementList.add(map);
            }
            wlLcp.modify(mainChange);
            wlLcp.save();
            csxbkLcp.save();
            ljcrkLcp.save();
            List<String> xbkIds = res
                    .stream()
                    .map(QueryCompVo::getMOMXBKID)
                    .collect(Collectors.toList());
            List<SaveWlChildDto> list = getBqlExecuter().executeSelectStatement(String.format(WXMX_SQL, StringConvertUtil.listConvertInString(xbkIds)), new BaseConvertToList<SaveWlChildDto>() {
            });
            for (Map<String, Object> map : settlementList) {
                list.stream().forEach(xbk -> {
                    if (map.get("xbkId").equals(xbk.getXbkID())) {
                        map.put("outsouringplandetailid", xbk.getChildId());
                    }
                });
            }
            //更新物流主表状态
            String sql = updateMainStatus(queryCompVo.getMAINID());
            int i = getBqlExecuter().executeBqlStatement(sql);
            if (i == 0) {
                throw new Exception("物流状态更新失败！");
            }
            //调用霞姐接口-----结算业务需要
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
                @Override
                public void afterCommit() {
                    CompletableFuture.runAsync(() -> {
                        for (Map<String, Object> map : settlementList) {
                            try {
                                SendHttpUtil.sendHttpPost(UPDATE_SETTLEMENT_DETAIL_URL, map, null, null);
                            } catch (Exception e) {
                                LogUtil.error("============物流收货=============调用结算接口失败: ", map, e);
                            }
                        }
                    });
                }
            });
            return Result.OK("扫码收货成功！");
        });
    }

    private void pushCompToWMS(Map<String, Object> handleData) throws Exception {
        String responseStr = HttpRequest.post(ApiPathConstants.PUSH_COMP_INFO_TO_WMS_URL)
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.ljk_201.api.AddReceivingBillFromMom")
                .body(JSON.toJSONString(handleData))
                .execute()
                .body();
        if (responseStr == null || responseStr.isEmpty()) {
            throw new Exception("调用WMS新增收货单接口：响应信息为空！");
        }
        LogUtil.error(String.format("请求WMS入库成功响应：{%s}", responseStr));
        JSONObject responseJson = JSON.parseObject(responseStr);
        Integer code = responseJson.getInteger("code");
        String message = responseJson.getString("message");
        Boolean data = responseJson.getBoolean("data");
        if (code == null || code != 200 || data == null || !data) {
            throw new Exception("调用WMS新增收货单接口失败，code：" + code + "，信息：" + message);
        }
    }

    private Map<String, Object> handleData(SaveWlDto saveWlDto, List<SaveWlChildDto> res) {
        SaveWlChildDto dto = saveWlDto.getChildDtoList().get(0);
        HashMap<String, Object> mainMap = new HashMap<>();
        mainMap.put("billNo", saveWlDto.getMomTransferNumber());
        mainMap.put("jobNumber", dto.getJobNumber());
        mainMap.put("momPartsDrawingNumber", dto.getPartNumber());
        List<Map<String, String>> list = new ArrayList<>();
        res.stream().forEach(e -> {
            Map<String, String> map = new HashMap<>();
            map.put("compId", e.getMomComponentId());
            map.put("momPartDrawingNumber", e.getComponentNumber());
            map.put("supplierFactory", saveWlDto.getMomDispatcher());
            map.put("supplierFactoryId", saveWlDto.getMomDispatcherID());
            map.put("qty", String.valueOf(e.getNumber()));
            list.add(map);
        });
        mainMap.put("entrys", list);
        return mainMap;
    }

    private List<QueryCompVo> queryWLMXList(List<String> wlmxIds) {
        String sql = getWLMXListSql(wlmxIds);
        return getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryCompVo>() {
        });
    }

    private String getWLMXListSql(List<String> wlmxIds) {
        return " select m.ID                    CHILDID,\n" +
                "       m.PARENTID              MAINID,\n" +
                "       x.ID                    MOMXBKID,\n" +
                "       m.MomComponentId        CompId,\n" +
                "       m.MomShipmentQuantity,\n" +
                "       l.momJobNumber          JobNumber,\n" +
                "       l.momPartsDrawingNumber MomPartsDrawingNumber,\n" +
                "       l.transferSlipCode      BillNo,\n" +
                "       l.transferOutWorkshop   SupplierFactory,\n" +
                "       l.transferOutWorkshopId SupplierFactoryId,\n" +
                "       q.DRAWING               MomPartDrawingNumber\n" +
                "from DGMOMPTDGMOMGLSYMLJZSDMX lz\n" +
                "         left join DGMOMPTDGMOMGLSYMLJZSD l on l.ID = lz.PARENTID\n" +
                "         left join DGMOMPTDGFGMCOMPONENT q on q.ID = lz.COMPONENTID\n" +
                "         left join DGMOMPTDGMOMGLSYMWLGLMX m on m.ID = lz.WLMXID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMWLGL w ON m.PARENTID = w.ID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLXCSXBK x ON m.MOMXBKID = x.ID\n" +
                "where lz.ID in (" + StringConvertUtil.listConvertInString(wlmxIds) + ") ";
      /*  return " SELECT m.ID                                CHILDID,\n" +
                "       m.PARENTID                          MAINID,\n" +
                "       x.ID                                MOMXBKID,\n" +
                "       m.MomComponentId,\n" +
                "       m.MomShipmentQuantity\n" +
                "FROM DGMOMPTDGMOMGLSYMWLGLMX m\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMWLGL w ON m.PARENTID = w.ID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLXCSXBK x ON m.MOMXBKID = x.ID\n" +
                "WHERE m.MOMDATASTATE = 0\n" +
                "  AND m.ID in (" + StringConvertUtil.listConvertInString(wlmxIds) + ") ";*/
    }

    /**
     * 更新物流主表收货人，收货时间，物流状态
     *
     * @param mainId
     * @return
     */
    private String updateMainStatus(String mainId) {
        return " \n" +
                "UPDATE DGMOMPTDGMOMGLSYMWLGL main\n" +
                "SET " +
                "    MOMLOGISTICSSTATUS =\n" +
                "        CASE\n" +
                "            WHEN\n" +
                "                (SELECT NVL(SUM(MOMSHIPMENTQUANTITY), 0)\n" +
                "                 FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "                 WHERE mx.PARENTID = main.ID AND mx.MOMDATASTATE = 0) > 0\n" +
                "                    AND\n" +
                "                (SELECT NVL(SUM(MOMRECEIVEDQUANTITY), 0)\n" +
                "                 FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "                 WHERE mx.PARENTID = main.ID AND mx.MOMDATASTATE = 0) = 0\n" +
                "                THEN '1'\n" +
                "            WHEN\n" +
                "                (SELECT NVL(SUM(MOMSHIPMENTQUANTITY), 0)\n" +
                "                 FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "                 WHERE mx.PARENTID = main.ID AND mx.MOMDATASTATE = 0) > 0\n" +
                "                    AND\n" +
                "                (SELECT NVL(SUM(MOMSHIPMENTQUANTITY), 0)\n" +
                "                 FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "                 WHERE mx.PARENTID = main.ID AND mx.MOMDATASTATE = 0)\n" +
                "                    =\n" +
                "                (SELECT NVL(SUM(MOMRECEIVEDQUANTITY), 0)\n" +
                "                 FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "                 WHERE mx.PARENTID = main.ID AND mx.MOMDATASTATE = 0)\n" +
                "                THEN '2'\n" +
                "            WHEN\n" +
                "                (SELECT NVL(SUM(MOMSHIPMENTQUANTITY), 0)\n" +
                "                 FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "                 WHERE mx.PARENTID = main.ID AND mx.MOMDATASTATE = 0) > 0\n" +
                "                    AND\n" +
                "                (SELECT NVL(SUM(MOMSHIPMENTQUANTITY), 0)\n" +
                "                 FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "                 WHERE mx.PARENTID = main.ID AND mx.MOMDATASTATE = 0)\n" +
                "                    >\n" +
                "                (SELECT NVL(SUM(MOMRECEIVEDQUANTITY), 0)\n" +
                "                 FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "                 WHERE mx.PARENTID = main.ID AND mx.MOMDATASTATE = 0)\n" +
                "                THEN '3'\n" +
                "            ELSE main.MOMLOGISTICSSTATUS\n" +
                "            END\n" +
                "WHERE main.ID = '" + mainId + "'\n" +
                "  AND EXISTS (\n" +
                "    SELECT 1\n" +
                "    FROM DGMOMPTDGMOMGLSYMWLGLMX mx\n" +
                "    WHERE mx.PARENTID = main.ID\n" +
                "      AND mx.MOMDATASTATE = 0\n" +
                ") ";
    }

    private void validateReceivingInput(ReceivingDto dto) throws Exception {
        if (ObjectUtil.isEmpty(dto) || CollectionUtils.isEmpty(dto.getChildList())) {
            throw new Exception("收货数据不能为空！");
        }
    }

    private void updateMainLogisticsStatus(IStandardLcp wlLcp, String mainId, HttpServletRequest request, String momConsigneeUserUrl) throws Exception {
        RequestParametersVo vo = convertRequestParameters(request);
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
        mainChange.getPropertyChanges().put("MomConsigneeUser", vo.getUserName());
        mainChange.getPropertyChanges().put("MomConsigneeUserId", vo.getUserId());
        mainChange.getPropertyChanges().put("MomConsigneeTime", new Date());
        mainChange.getPropertyChanges().put("MomLogisticsStatus", "2");
        mainChange.getPropertyChanges().put("MomConsigneeUserUrl", momConsigneeUserUrl);
        mainChange.getPropertyChanges().put("MomCreateEdit", buildChangeDetailFromRequest(request));
        wlLcp.modify(mainChange);
    }

    private void updateCsxbkReceivedNumber(SaveWlChildDto childDto, HttpServletRequest request) throws Exception {
        /*String sql = queryWxXbkByConditions(childDto.getJobNumber(), childDto.getPartNumber(), childDto.getComponentNumber(), childDto.getWorkShopId());
        Object result = getBqlExecuter().executeScalar(sql);
        if (result == null || "".equals(result)) {
            throw new Exception("未查询到收货单位数据！SQL: " + sql);
        }*/
        RequestParametersVo vo = convertRequestParameters(request);
        String updateXBKSQL = " \n" +
                "update DGMOMPTDGMOMGLLXCSXBK\n" +
                "set ReceivdNumber               = ReceivdNumber + " + childDto.getNumber() + ",\n" +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDBY = '" + vo.getUserName() + "'\n" +
                "where NVL(ReceivdNumber,0) + " + childDto.getNumber() + " <= MOMSHIPMENTQUANTITY AND ID = '" + childDto.getXbkID() + "' ";

        int i = getBqlExecuter().executeBqlStatement(updateXBKSQL);
        if (i == 0) {
            throw new Exception("更新厂商计划收货数量失败,收货数量已超过发货数量，请刷新页面或者核对数据是否已收货！");
        }
        /*IEntityData xbkData = csxbkLcp.retrieve(childDto.getXbkID()).getData();
        BigDecimal ReceivdNumber = xbkData.getValue("ReceivdNumber") == null ? BigDecimal.ZERO : new BigDecimal(xbkData.getValue("ReceivdNumber").toString());
        BigDecimal sum = childDto.getNumber().add(ReceivdNumber);
        ModifyChangeDetail change = new ModifyChangeDetail(childDto.getXbkID());
        change.getPropertyChanges().put("ReceivdNumber", sum.intValue());
        change.getPropertyChanges().put("MomCreateEdit", buildChangeDetailFromRequest(request));
        csxbkLcp.modify(change);*/
        //更新外协明细收货数量  DGMOMPTOUTSOURCINGDETAIL
        updateOutsourcingReceiptNum(childDto.getNumber(), vo.getUserName(), childDto.getXbkID());
    }

    private void handlePartsStorageLogic(Map<String, List<SaveWlChildDto>> groupedList,
                                         IStandardLcp ljcrkLcp,
                                         ReceivingDto dto,
                                         HttpServletRequest request) throws Exception {
        CodeRuleBEAssignService codeRuleService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        RequestParametersVo requestParams = convertRequestParameters(request);
        String userName = requestParams.getUserName();
        String userId = CAFContext.current.getCurrentSession().getUserId();
        ValueObjModifyChangeDetail userChangeDetail = null;
        if (isNotBlank(userName)) {
            userChangeDetail = buildChangeDetailFromRequest(request);
        }
        for (Map.Entry<String, List<SaveWlChildDto>> entry : groupedList.entrySet()) {
            String planId = entry.getKey();
            List<SaveWlChildDto> childDtos = entry.getValue();
            IEntityData mainData = ljcrkLcp.retrieveDefault();
            ModifyChangeDetail mainChange = buildMainInRecord(mainData.getID(), planId, dto, userId, codeRuleService);
            if (userChangeDetail != null) {
                mainChange.getPropertyChanges().put("MomCreateEdit", userChangeDetail);
                setAssociation(mainChange, "MomHandledBy", null);
            }
            for (SaveWlChildDto childDto : childDtos) {
                IEntityData childData = ljcrkLcp.retrieveDefaultChild(LJCRKMX_CODES, Collections.singletonList(mainData.getID()));
                ModifyChangeDetail childChange = buildChildInRecord(childData.getID(), childDto);
                if (userChangeDetail != null) {
                    childChange.getPropertyChanges().put("MomCreateEdit", userChangeDetail);
                }
                mainChange.addChildChangeSet(LJCRKMX_CODES_STR, childChange);
            }
            ljcrkLcp.modify(mainChange);
        }
    }


    private ModifyChangeDetail buildMainInRecord(String mainId, String planId, ReceivingDto dto, String userId, CodeRuleBEAssignService codeRuleService) {
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
        String code = codeRuleService.generate(EntityIdEnum.LJCRKMETAID.getMetaId(), DEFAULT_IN_FIELD, null, DEFAULT_IN_CODE_RULE_ID);
        mainChange.getPropertyChanges().put(DEFAULT_IN_FIELD, code);
        mainChange.getPropertyChanges().put("MomManufacturers", dto.getMomDispatcher());
        mainChange.getPropertyChanges().put("MomDocumentType", "0");
        mainChange.getPropertyChanges().put("MomDocumentState", "1");
        mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
        setAssociation(mainChange, "MomWarehouseId", dto.getCkId());
        setAssociation(mainChange, "MomHandledBy", userId);
        setAssociation(mainChange, "MomProductionPlan", planId);
        setAssociation(mainChange, "MomTeamId", dto.getTeamId());
        return mainChange;
    }

    private ModifyChangeDetail buildChildInRecord(String childId, SaveWlChildDto dto) {
        ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
        setAssociation(childChange, "MomPartList", dto.getMomComponentId());
        childChange.getPropertyChanges().put("MomCurrentInventory", dto.getNumber());
        childChange.getPropertyChanges().put("MomNumber", dto.getNumber());
        return childChange;
    }


    private Map<String, List<SaveWlChildDto>> groupChildListByPlanId(List<SaveWlChildDto> childList) {
        return childList.stream()
                .filter(dto -> GC_IDS.contains(dto.getPhCode()))
                .collect(Collectors.groupingBy(SaveWlChildDto::getPartOrderPlanId));
    }

    private void setAssociation(ModifyChangeDetail change, String key, String value) {
        AssociationInfo ass = new AssociationInfo();
        ass.setValue(key, value);
        change.getPropertyChanges().put(key, ass);
    }


    @Override
    public Result<?> withdrawalShipment(ReceivingDto receivingDto, HttpServletRequest request) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (ObjectUtil.isEmpty(receivingDto) || CollectionUtils.isEmpty(receivingDto.getChildList())) {
                throw new Exception("撤回参数不能为空！");
            }
            IStandardLcp wlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLBMETAID.getMetaId());
            IStandardLcp csxbkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.CSXBKMETAID.getMetaId());
            String userName = convertRequestParameters(request).getUserName();
            //更新物流主表状态
            ModifyChangeDetail wlMainChange = new ModifyChangeDetail(receivingDto.getMainId());
            wlMainChange.getPropertyChanges().put("MomLogisticsStatus", "0");
            wlMainChange.getPropertyChanges().put("MomShipper", null);
            wlMainChange.getPropertyChanges().put("MomShipperID", null);
//            wlMainChange.getPropertyChanges().put("MomDispatcherID", null);
//            wlMainChange.getPropertyChanges().put("MomDispatcher", null);
            wlMainChange.getPropertyChanges().put("MomCreateEdit", buildChangeDetailFromRequest(request));
            for (SaveWlChildDto childDto : receivingDto.getChildList()) {
                BigDecimal subtract = getTotalShipmentQuantity(childDto.getXbkID()).subtract(childDto.getNumber());
                ModifyChangeDetail xbkChange = new ModifyChangeDetail(childDto.getXbkID());
                xbkChange.getPropertyChanges().put("MomShipmentQuantity", subtract.intValue());
                if (pdReceivingUnitStatus(childDto.getXbkID())) {
                    xbkChange.getPropertyChanges().put("ReceivingUnit", null);
                }
                if (isNotBlank(userName)) {
                    xbkChange.getPropertyChanges().put("MomCreateEdit", buildChangeDetailFromRequest(request));
                }
                //更新外协外委明细
                updateOutsourcingShipNum(subtract, userName, childDto.getXbkID());
                csxbkLcp.modify(xbkChange);
                String childId = childDto.getChildId();
                ModifyChangeDetail change = new ModifyChangeDetail(childId);
                change.getPropertyChanges().put("MomShipmentQuantity", BigDecimal.ZERO);
                ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                updateInfoChange.getPropertyChanges().put("LastChangedBy", userName);
                change.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
                wlMainChange.addChildChangeSet(WLGLMX_CODES_STR, change);
            }
            wlLcp.modify(wlMainChange);
            wlLcp.save();
            csxbkLcp.save();
            return Result.OK("撤回成功！");
        });
    }

    @Override
    public Result<?> queryGJKMainList(QueryMainListDto queryMainListDto, HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            RequestParametersVo vo = convertRequestParameters(request);
            LogUtil.error(String.format("物流管理工具库主列表请求头参数%s", JSON.toJSONString(vo)));
            String sql = queryGJKMainListSql(queryMainListDto, vo);
            String countSql = queryGJKMainListCountSql(queryMainListDto, vo);
            LogUtil.error(String.format("物流管理工具库主列表查询sql: %s", sql));
            List<QueryMainListVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryMainListVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            LogUtil.error(String.format("物流管理工具库主列表查询结果%s", CollectionUtils.isEmpty(list) ? "" : list.toString()));
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    private String queryGJKMainListCountSql(QueryMainListDto dto, RequestParametersVo vo) {
        String s = buildGJKFilterConditions(dto, vo);
        String selectColumns = "   COUNT(DISTINCT m.ID) COUNT \n";
        String fromWhere = " FROM DGMOMPTDGMOMGLSYMWLGL m\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMWLGLGJK mx ON mx.PARENTID = m.ID\n" +
                "         LEFT JOIN DBCMISGYLXWWRWZB p ON p.ID = mx.MOMPLANID\n" +
                "         LEFT JOIN DBCMISGYLXWWRW x ON p.PARENTID = x.ID\n" +
                "WHERE m.MOMDATASTATE = 0\n" + s;
        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql;
    }

    private String queryGJKMainListSql(QueryMainListDto dto, RequestParametersVo vo) {
        String s = buildGJKFilterConditions(dto, vo);
        String selectColumns = " distinct m.ID                                                    MAINID,\n" +
                "                m.MOMTRANSFERNUMBER,\n" +
                "                m.MOMCONSIGNEE,\n" +
                "                TO_CHAR(m.MOMCONSIGNEETIME, 'yyyy-mm-dd hh24:mi:ss') AS MOMCONSIGNEETIME,\n" +
                "                m.MOMCONSIGNEEUSER,\n" +
                "                TO_CHAR(m.MOMDELIVERYTIME, 'yyyy-mm-dd hh24:mi:ss')  AS MOMDELIVERYTIME,\n" +
                "                m.MOMDISPATCHER,\n" +
                "                m.MOMLOGISTICSSTATUS,\n" +
                "                m.MOMSHIPPER,\n" +
                "                m.MOMCONSIGNEEID,\n" +
                "                m.MOMDISPATCHERID,\n" +
                "                m.MOMSHIPPERURL,\n" +
                "                m.MOMCONSIGNEEUSERURL\n";
        String fromWhere = " FROM DGMOMPTDGMOMGLSYMWLGL m\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMWLGLGJK mx ON mx.PARENTID = m.ID\n" +
                "         LEFT JOIN DBCMISGYLXWWRWZB p ON p.ID = mx.MOMPLANID\n" +
                "         LEFT JOIN DBCMISGYLXWWRW x ON p.PARENTID = x.ID\n" +
                "WHERE m.MOMDATASTATE = 0\n" + s;
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, " ORDER BY m.MOMCREATEEDIT_CREATEDON DESC ", dto.getPageNum(), dto.getPageSize());
        return sql;
    }

    private String buildGJKFilterConditions(QueryMainListDto dto, RequestParametersVo vo) {
        String factoryId = new CommonMethods().getDefaultFactoryId();
        StringBuilder filter = new StringBuilder();
        filter.append(" AND NVL(m.MOMTYPE,'0') = '1' ");
        if (isNotBlank(dto.getMomDispatcher())) {
            filter.append(" AND m.MOMDISPATCHER LIKE '%").append(escapeSql(dto.getMomDispatcher())).append("%' ");
        }
        if (isNotBlank(dto.getMomConsignee())) {
            filter.append(" AND m.MOMCONSIGNEE LIKE '%").append(escapeSql(dto.getMomConsignee())).append("%' ");
        }
        if (isNotBlank(dto.getMomConsigneeUser())) {
            filter.append(" AND m.MOMCONSIGNEEUSER LIKE '%").append(escapeSql(dto.getMomConsigneeUser())).append("%' ");
        }
        if (isNotBlank(dto.getMomShipper())) {
            filter.append(" AND m.MOMSHIPPER LIKE '%").append(escapeSql(dto.getMomShipper())).append("%' ");
        }
        if (isNotBlank(dto.getJobNumber())) {
            filter.append(" AND s.MOMJOBNUMBER LIKE '%").append(escapeSql(dto.getJobNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPartNumber())) {
            filter.append(" AND s.MOMPARTDRAWINGNUMBER LIKE '%").append(escapeSql(dto.getPartNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPhCode())) {
            filter.append("  AND x.APPCODE LIKE '%").append(escapeSql(dto.getPhCode())).append("%' ");
        }
        if (isNotBlank(dto.getComponentNumber())) {
            filter.append(" AND s.MOMCOMPONENTDRAWING LIKE '%").append(escapeSql(dto.getComponentNumber())).append("%' ");
        }
        if (isNotBlank(dto.getZyCode())) {
            filter.append(" AND m.MOMTRANSFERNUMBER LIKE '%").append(escapeSql(dto.getZyCode())).append("%' ");
        }
        if (isNotBlank(dto.getStatus())) {
            filter.append(" AND m.MOMLOGISTICSSTATUS = '").append(escapeSql(dto.getStatus())).append("' ");
        }
        if (dto.getStartTime() != null) {
            filter.append(" AND m.MOMDELIVERYTIME >= TO_TIMESTAMP('")
                    .append(dto.getStartTime().format(formatter)).append("', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (dto.getEndTime() != null) {
            filter.append(" AND m.MOMDELIVERYTIME <= TO_TIMESTAMP('")
                    .append(dto.getEndTime().format(formatter)).append("', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (isNotBlank(vo.getFactoryName())) {
            filter.append(" AND (m.MOMDISPATCHER = '").append(escapeSql(vo.getFactoryName())).append("' ");
            filter.append(" OR m.MOMCONSIGNEE = '").append(escapeSql(vo.getFactoryName())).append("' ) ");
        } else {
            if (isNotBlank(vo.getFactoryId())) {
                filter.append(" AND (m.MomDispatcherID = '" + vo.getFactoryId() + "' ");
                filter.append(" OR m.MomConsigneeID = '" + vo.getFactoryId() + "') ");
            }
            if (isNotBlank(factoryId)) {
                filter.append(" AND (m.MomDispatcherID in (" + factoryId + ") ");
                filter.append(" OR m.MomConsigneeID in (" + factoryId + ")) ");
            }
        }
        return filter.toString();
    }

    @Override
    public Result<?> queryGJKPlanList(QueryMainListDto queryMainListDto, HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            RequestParametersVo vo = convertRequestParameters(request);
            String sql = queryGJKPlanListSql(queryMainListDto, vo);
            LogUtil.error("物流计划查询sql", sql);
            List<QueryMainListVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryMainListVo>() {
            });
            LogUtil.error("物流计划查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            String countListSql = queryGJKPlanCountListSql(queryMainListDto, vo);
            Object o = getBqlExecuter().executeScalar(countListSql);
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    private String queryGJKPlanCountListSql(QueryMainListDto dto, RequestParametersVo vo) {
        String s = buildGJKPlanFilterConditions(dto, vo);
        String selectColumns = "   COUNT(1) COUNT \n";
        String fromWhere = " FROM DBCMISGYLXWWRWZB p\n" +
                "         LEFT JOIN DBCMISGYLXWWRW x ON p.PARENTID = x.ID\n" +
                "WHERE 1 = 1 and p.QUANTITYFL >= p.shipnum " + s;
        return SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
    }

    private String queryGJKPlanListSql(QueryMainListDto dto, RequestParametersVo vo) {
        String s = buildGJKPlanFilterConditions(dto, vo);
        String selectColumns = "    p.ID MOMXBKID,\n" +
                "       x.APPCODE BALANCEORDERNO,\n" +
                "       p.WORKNO MOMJOBNUMBER,\n" +
                "       p.PARTDRAWNO MOMPARTDRAWINGNUMBER,\n" +
                "       p.COMPDRAWNO MOMCOMPONENTDRAWING,\n" +
                "       p.COMPNAME MOMPARTNAME,\n" +
                "       p.QUANTITYFL MOMNUMBER,\n" +
                "       p.SHIPNUM MOMSHIPMENTQUANTITY,\n" +
                "       p.COOPORG MOMDISPATCHER,\n" +
                "       p.COOPORGID MOMDISPATCHERID \n";
        String fromWhere = " FROM DBCMISGYLXWWRWZB p\n" +
                "         LEFT JOIN DBCMISGYLXWWRW x ON p.PARENTID = x.ID \n" +
                " WHERE 1 = 1  and p.QUANTITYFL > p.shipnum " + s;
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", dto.getPageNum(), dto.getPageSize());
        return sql;
    }

    private String buildGJKPlanFilterConditions(QueryMainListDto dto, RequestParametersVo vo) {
        StringBuilder filter = new StringBuilder();
        if (isNotBlank(dto.getJobNumber())) {
            filter.append(" AND p.WORKNO LIKE '%").append(escapeSql(dto.getJobNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPartNumber())) {
            filter.append(" AND p.PARTDRAWNO LIKE '%").append(escapeSql(dto.getPartNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPhCode())) {
            filter.append(" AND x.APPCODE LIKE '%").append(escapeSql(dto.getPhCode())).append("%' ");
        }
        if (isNotBlank(dto.getComponentNumber())) {
            filter.append(" AND p.COMPDRAWNO LIKE '%").append(escapeSql(dto.getComponentNumber())).append("%' ");
        }
        return filter.toString();
    }

    @Override
    public Result<?> queryGJKChildList(QueryMainListDto queryMainListDto) {
        return SessionUtils.executeMethod(() -> {
            String sql = queryGJKChildByMainIdSql(queryMainListDto);
            LogUtil.infoWithTag("工具库物流明细查询sql", sql);
            List<QueryMainListVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryMainListVo>() {
            });
            LogUtil.infoWithTag("工具库物流明细查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            return Result.OK(list);
        });
    }

    @Override
    public Result<?> saveGJKWLInfo(SaveWlDto saveWlDto, HttpServletRequest request) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (saveWlDto == null || CollectionUtils.isEmpty(saveWlDto.getChildDtoList())) {
                throw new Exception("保存数据不能为空！");
            }
            IStandardLcp wlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLBMETAID.getMetaId());
            IStandardLcp wlGjkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLGJKBMETAID.getMetaId());
            String mainId = isNotBlank(saveWlDto.getMainId()) ?
                    saveWlDto.getMainId() :
                    wlLcp.retrieveDefault().getID();
            RequestParametersVo vo = convertRequestParameters(request);
            ModifyChangeDetail mainChange = buildMainChange(saveWlDto, mainId, vo.getUserId(), vo.getUserName());
            mainChange.getPropertyChanges().put("MomType", "1");
            if (isNotBlank(vo.getUserName())) {
                ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                if (isNotBlank(saveWlDto.getMainId())) {
                    updateInfoChange.getPropertyChanges().put("CreatedBy", vo.getUserName());
                }
                updateInfoChange.getPropertyChanges().put("LastChangedBy", vo.getUserName());
                mainChange.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
            } else {
                throw new Exception("用户名不能为空，请登录再试！");
            }
            for (SaveWlChildDto childDto : saveWlDto.getChildDtoList()) {
                String childId = isNotBlank(childDto.getChildId()) ?
                        childDto.getChildId() :
                        wlGjkLcp.retrieveDefault().getID();
                ModifyChangeDetail childChange = buildGjkChange(childDto, childId);
                childChange.getPropertyChanges().put("ParentID", mainId);
                ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                if (isNotBlank(saveWlDto.getMainId())) {
                    updateInfoChange.getPropertyChanges().put("CreatedBy", vo.getUserName());
                }
                updateInfoChange.getPropertyChanges().put("LastChangedBy", vo.getUserName());
                childChange.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
                wlGjkLcp.modify(childChange);
            }
            // 发货--------更新工具库物流明细发货数量，修改主表状态为已发货
            if ("1".equals(saveWlDto.getFlag())) {
                mainChange.getPropertyChanges().put("MomLogisticsStatus", "1");
                for (SaveWlChildDto childDto : saveWlDto.getChildDtoList()) {
                    String sql = updateJHshipnumsql(childDto.getXbkID(), childDto.getNumber());
                    int i = getBqlExecuter().executeBqlStatement(sql);
                    if (i == 0) {
                        throw new Exception("累计发货数量已超计划数量，更新失败！");
                    }
                }
            }
            wlLcp.modify(mainChange);
            wlLcp.save();
            wlGjkLcp.save();
            return Result.OK("1".equals(saveWlDto.getFlag()) ? "发货成功！" : "保存成功！");
        });
    }


    private String updateJHshipnumsql(String xbkID, BigDecimal number) {
        return " update DBCMISGYLXWWRWZB\n" +
                "set SHIPNUM = SHIPNUM + " + number + "\n" +
                "where ID = '" + xbkID + "'  " +
                "AND shipnum + " + number + " <= QUANTITYFL  ";

    }


    private ModifyChangeDetail buildGjkChange(SaveWlChildDto dto, String childId) {
        ModifyChangeDetail change = new ModifyChangeDetail(childId);
        change.getPropertyChanges().put("MomJobNumber", dto.getJobNumber());
        change.getPropertyChanges().put("MomPartDrawingNumber", dto.getPartNumber());
        change.getPropertyChanges().put("MomComponentDrawing", dto.getComponentNumber());
        change.getPropertyChanges().put("MomComponentName", dto.getMomComponentName());
        change.getPropertyChanges().put("MomPlanId", dto.getXbkID());
        change.getPropertyChanges().put("MomShipmentQuantity", dto.getNumber().intValue());
        return change;
    }

    private String queryGJKChildByMainIdSql(QueryMainListDto dto) {
        StringBuilder filter = new StringBuilder();
        if (isNotBlank(dto.getJobNumber())) {
            filter.append(" AND p.WORKNO LIKE '%").append(escapeSql(dto.getJobNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPartNumber())) {
            filter.append(" AND p.PARTDRAWNO LIKE '%").append(escapeSql(dto.getPartNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPhCode())) {
            filter.append(" AND x.APPCODE LIKE '%").append(escapeSql(dto.getPhCode())).append("%' ");
        }
        if (isNotBlank(dto.getComponentNumber())) {
            filter.append(" AND p.COMPDRAWNO LIKE '%").append(escapeSql(dto.getComponentNumber())).append("%' ");
        }
        if (isNotBlank(dto.getMainId())) {
            filter.append(" AND m.PARENTID = '").append(escapeSql(dto.getMainId())).append("' ");
        }
        //app
        if (isNotBlank(dto.getZyCode())) {
            filter.append(" AND w.MOMTRANSFERNUMBER LIKE '%").append(escapeSql(dto.getZyCode())).append("%' ");
        }
        String selectColumns = "   m.ID                                CHILDID,\n" +
                "       m.PARENTID                          MAINID,\n" +
                "       x.APPCODE BALANCEORDERNO,\n" +
                "       m.MOMSHIPMENTQUANTITY               MOMSHIPMENTQUANTITY,\n" +
                "       m.MOMRECEIVEDQUANTITY MOMRECEIVEDQUANTITY,\n" +
                "       w.MOMDISPATCHER,\n" +
                "       w.MOMDISPATCHERID,\n" +
                "       w.MOMCONSIGNEE,\n" +
                "       w.MOMCONSIGNEEID,\n" +
                "       p.WORKNO MOMJOBNUMBER,\n" +
                "       p.PARTDRAWNO MOMPARTDRAWINGNUMBER,\n" +
                "       p.COMPDRAWNO MOMCOMPONENTDRAWING,\n" +
                "       p.COMPNAME MOMPARTNAME,\n" +
                "       p.ID MOMXBKID,\n" +
                "       p.QUANTITY MOMNUMBER\n";
        String fromWhere = " FROM DGMOMPTDGMOMGLSYMWLGLGJK m\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMWLGL w ON m.PARENTID = w.ID\n" +
                "         LEFT JOIN DBCMISGYLXWWRWZB p ON p.ID = m.MOMPLANID\n" +
                "         LEFT JOIN DBCMISGYLXWWRW x ON p.PARENTID = x.ID\n" +
                "WHERE  m.MOMDATASTATE = 0 " + filter;
        return SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
    }

    @Override
    public Result<?> batchGJKReceiving(ReceivingDto receivingDto, HttpServletRequest request) {
        return SessionUtils.executeMethodWithSW(() -> {
            validateReceivingInput(receivingDto);
            IStandardLcp wlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLBMETAID.getMetaId());
            IStandardLcp wlGjkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WLGLGJKBMETAID.getMetaId());
            //更新物流管理收货信息（人，时间，状态）
            updateMainLogisticsStatus(wlLcp, receivingDto.getMainId(), request, receivingDto.getMomConsigneeUserUrl());
            for (SaveWlChildDto childDto : receivingDto.getChildList()) {
                String sql = updateReceiptNumSql(childDto.getChildId(), childDto.getNumber());
                int i = getBqlExecuter().executeBqlStatement(sql);
                if (i == 0) {
                    throw new RuntimeException("收货数量已超出发货数量");
                }
                ModifyChangeDetail childChange = new ModifyChangeDetail(childDto.getChildId());
                childChange.getPropertyChanges().put("MomReceivedQuantity", childDto.getNumber().intValue());
                wlGjkLcp.modify(childChange);
            }
            wlLcp.save();
            wlGjkLcp.save();
            return Result.OK("收货成功！");
        });
    }

    @Override
    public Result<?> batchDelete(List<String> mainIds) {
        if (CollectionUtils.isEmpty(mainIds)) {
            return Result.error("请选择需要删除的数据！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            String sql1 = " update\n" +
                    "    DGMOMPTDGMOMGLSYMWLGL\n" +
                    " set MOMDATASTATE                = 1,\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDBY = '" + CAFContext.current.getCurrentSession().getUserName() + "',\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate\n" +
                    " where MOMLOGISTICSSTATUS = '0'\n" +
                    "  and ID in  (" + StringConvertUtil.listConvertInString(mainIds) + ")  ";
            int i = getBqlExecuter().executeBqlStatement(sql1);
            if (i == 0 || i < mainIds.size()) {
                throw new Exception("删除失败！请刷新列表确认物流发货状态是否是未发货！");
            }
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = " update DGMOMPTDGMOMGLSYMWLGLGJK\n" +
                    "set MOMCREATEEDIT_LASTCHANGEDBY = '" + CAFContext.current.getCurrentSession().getUserName() + "',\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                    "    MOMDATASTATE                = 1\n" +
                    "where PARENTID in (" + StringConvertUtil.listConvertInString(mainIds) + ") ";
            getBqlExecuter().executeBqlStatement(sql);
            return Result.OK("删除成功！");
        });
    }

    private String updateReceiptNumSql(String id, BigDecimal number) {
        return " update DBCMISGYLXWWRWZB\n" +
                "set receiptnum = receiptnum + " + number + "\n" +
                "where ID = (" +
                "   select MOMPLANID\n" +
                "from DGMOMPTDGMOMGLSYMWLGLGJK\n" +
                "where ID = '" + id + "')\n" +
                "  and SHIPNUM >= RECEIPTNUM + " + number + " ";
    }

    @Override
    public Result<?> getWLDetail(GhAndPartNumDto dto) {
        if (!isNotBlank(dto.getMomTransferNumber())) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getWLDetailSql(dto);
            List<QueryWLDetailVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryWLDetailVo>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }


    private String getWLDetailSql(GhAndPartNumDto dto) {
        return " select l.MomDispatcher,\n" +
                "       l.MomDispatcherID,\n" +
                "       l.MomConsignee,\n" +
                "       l.MomConsigneeID,\n" +
                "       m.ID,\n" +
                "       m.MomComponentDrawing,\n" +
                "       m.MomShipmentQuantity,\n" +
                "       m.MomReceivedQuantity,\n" +
                "       m.MomPartPlanId,\n" +
                "       q.mrl,\n" +
                "       q.plmguige,\n" +
                "       q.len,\n" +
                "       TO_CHAR(c.MOMNUMBER) qty,\n" +
                "       m.MOMPARTDRAWINGNUMBER momPartsDrawingNumber,\n" +
                "       m.MOMJOBNUMBER momJobNumber,\n" +
                "       l.MomTransferNumber momTransferNumber,\n" +
                "       m.MOMCOMPONENTID componentId\n" +
                "from DGMOMPTDGMOMGLSYMWLGL l\n" +
                "         left join DGMOMPTDGMOMGLSYMWLGLMX m on m.PARENTID = l.ID\n" +
                "         left join DGMOMPTDGFGMCOMPONENT q on q.ID = m.MOMCOMPONENTID\n" +
                "         left join DGMOMPTDGMOMGLLXCSXBK c on c.ID = m.MOMXBKID\n" +
                "where  m.MOMDATASTATE = 0 \n" +
                "  and l.MOMDATASTATE = 0 \n" +
                "  and l.MomTransferNumber like '%" + dto.getMomTransferNumber() + "%'\n";
    }

    @Override
    public Result<?> queryComponent(GhAndPartNumDto dto) {
        if (!isNotBlank(dto.getPartNumber())) {
            return Result.error("部件图号参数不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = queryComponentSql(dto);
            if (isNotBlank(dto.getMomComponentDrawing())) {
                sql = sql + " AND q.DRAWING LIKE '%" + dto.getMomComponentDrawing() + "%' ";
            }

            List<QueryWLDetailVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryWLDetailVo>() {
            });
            list.forEach(e -> {
                e.setMomPartsDrawingNumber(dto.getPartNumber());
            });
            return Result.OK(list, "查询成功！");
        });
    }

    private String queryComponentSql(GhAndPartNumDto dto) {
        return " select q.ID       componentId,\n" +
                "       q.COMPNAME compName,\n" +
                "       q.DRAWING MomComponentDrawing,\n" +
                "       q.len,\n" +
                "       q.MRL,\n" +
                "       q.PLMGUIGE,\n" +
                "       q.QTY\n" +
                "from DGMOMPTDGFGMCOMPONENT q\n" +
                "where SSBJGUID = (SELECT SSBJGUID\n" +
                "                  FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                  WHERE DRAWING = '" + dto.getPartNumber() + "'\n" +
                "                  ORDER BY SSBJBB DESC\n" +
                "                      FETCH FIRST 1 ROW ONLY) ";
    }


    @Override
    public Result<?> saveLjZsd(SaveLjZsdDto dto, HttpServletRequest request) {
        if (dto == null || CollectionUtils.isEmpty(dto.getList())) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp ljzsdLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.LJZSDMETAID.getMetaId());
            String mainId = isNotBlank(dto.getId()) ? dto.getId() : ljzsdLcp.retrieveDefault().getID();
            RequestParametersVo vo = convertRequestParameters(request);
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            //处理主表数据
            handleMainChange(mainChange, dto, "0");
            if (isNotBlank(vo.getUserName())) {
                ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                if (isNotBlank(dto.getId())) {
                    updateInfoChange.getPropertyChanges().put("CreatedBy", vo.getUserName());
                }
                updateInfoChange.getPropertyChanges().put("LastChangedBy", vo.getUserName());
                mainChange.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
            } else {
                throw new Exception("用户名不能为空，请登录再试！");
            }
            //处理子表数据
            handleChildChange(mainId, mainChange, dto, ljzsdLcp, vo);
            ljzsdLcp.save();
            return Result.OK("保存成功！");
        });
    }


    private void handleChildChange(String mainId, ModifyChangeDetail mainChange, SaveLjZsdDto dto, IStandardLcp ljzsdLcp, RequestParametersVo vo) {
        if (!CollectionUtils.isEmpty(dto.getList())) {
            dto.getList().forEach(childDto -> {
                String childId = isNotBlank(childDto.getId()) ? childDto.getId() : ljzsdLcp.retrieveDefaultChild(LJZSDMX_CODES, Collections.singletonList(mainId)).getID();
                ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
                HashMap<String, Object> changes = childChange.getPropertyChanges();
                changes.put("componentId", childDto.getComponentId());
                changes.put("material", childDto.getMaterial());
                changes.put("specifications", childDto.getSpecifications());
                changes.put("length", childDto.getLength());
                changes.put("momNumber", childDto.getMomNumber());
                changes.put("momNotes", childDto.getMomNotes());
                changes.put("wlmxId", childDto.getWlmxId());
                changes.put("MomDataState", childDto.getMomDataState());
                if (isNotBlank(vo.getUserName())) {
                    ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                    if (isNotBlank(childDto.getId())) {
                        updateInfoChange.getPropertyChanges().put("CreatedBy", vo.getUserName());
                    }
                    updateInfoChange.getPropertyChanges().put("LastChangedBy", vo.getUserName());
                    changes.put("MomCreateEdit", updateInfoChange);
                }
                mainChange.addChildChangeSet(LJZSD_CODES_STR, childChange);
                ljzsdLcp.modify(mainChange);
            });
        }
    }

    private void handleMainChange(ModifyChangeDetail mainChange, SaveLjZsdDto dto, String type) {
        HashMap<String, Object> changes = mainChange.getPropertyChanges();
        changes.put("transferOutWorkshop", dto.getTransferOutWorkshop());
        changes.put("transferOutWorkshopId", dto.getTransferOutWorkshopId());
        changes.put("transferInWorkshop", dto.getTransferInWorkshop());
        changes.put("transferInWorkshopId", dto.getTransferInWorkshopId());
        changes.put("transferSlipCode", dto.getTransferSlipCode());
        changes.put("productionOrderId", dto.getProductionOrderId());
        changes.put("momJobNumber", dto.getMomJobNumber());
        changes.put("momPartsDrawingNumber", dto.getMomPartsDrawingNumber());
        changes.put("momPartsDrawingName", dto.getMomPartsDrawingName());
        changes.put("transferUnit", dto.getTransferUnit());
        changes.put("transferChecker", dto.getTransferChecker());
        changes.put("transferCheckerId", dto.getTransferCheckerId());
        changes.put("transferDate", isNotBlank(dto.getTransferDate()) ? DateConverter.parseDate(dto.getTransferDate()) : new Date());
        changes.put("consignee", dto.getConsignee());
        changes.put("consigneeChecker", dto.getConsigneeChecker());
        changes.put("consigneeCheckerId", dto.getConsigneeCheckerId());
        changes.put("MomType", type);
        changes.put("consigneeDate", isNotBlank(dto.getConsigneeDate()) ? DateConverter.parseDate(dto.getConsigneeDate()) : new Date());
    }

    @Override
    public Result<?> queryLJZSDList(GhAndPartNumDto dto, HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String flag = "0";
            RequestParametersVo vo = convertRequestParameters(request);
            String sql = queryLJZSDListSql(dto, flag, vo);
            List<SaveLjZsdDto> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SaveLjZsdDto>() {
            });
            String countSql = queryLJZSDListCountSql(dto, flag, vo);
            Object i = getBqlExecuter().executeScalar(countSql);
            return Result.OK(list, "查询成功！", i == null ? 0 : Integer.parseInt(i.toString()));
        });
    }

    private String queryLJZSDListCountSql(GhAndPartNumDto dto, String type, RequestParametersVo vo) {
        String selectColumns = "   COUNT(1) COUNT \n";
        String fromWhere = " FROM DGMOMPTDGMOMGLSYMLJZSD l\n" +
                "         left join GSPUSER u on u.ID = l.transferChecker\n" +
                "         left join GSPUSER g on g.ID = l.consigneeChecker\n" +
                " WHERE l.MOMDATASTATE = 0 \n" +
                " AND NVL(l.MomType,'0') = '" + type + "'" +
                (isNotBlank(dto.getMomTransferNumber()) ? " AND l.transferSlipCode LIKE '%" + dto.getMomTransferNumber() + "%'" : "");
        if (isNotBlank(vo.getFactoryId())) {
            fromWhere += " AND ( l.transferOutWorkshopId LIKE '%" + vo.getFactoryId() + "%' OR l.transferInWorkshopId LIKE '%" + vo.getFactoryId() + "%' ) ";
        } else {
            String factoryId = new CommonMethods().getDefaultFactoryId();
            if (isNotBlank(factoryId)) {
                fromWhere += " AND (l.transferOutWorkshopId in (" + factoryId + ") OR l.transferInWorkshopId in (" + factoryId + ")) ";
            }
        }
        if (isNotBlank(dto.getJobNumber())) {
            fromWhere += " AND l.momJobNumber LIKE '%" + dto.getJobNumber() + "%' ";
        }
        if (isNotBlank(dto.getPartNumber())) {
            fromWhere += " AND l.momPartsDrawingNumber LIKE '%" + dto.getPartNumber() + "%' ";
        }
        return SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
    }


    private String queryLJZSDListSql(GhAndPartNumDto dto, String type, RequestParametersVo vo) {
        String selectColumns = "  l.ID,\n" +
                "       l.transferOutWorkshop,\n" +
                "       l.transferOutWorkshopId,\n" +
                "       l.transferInWorkshop,\n" +
                "       l.transferInWorkshopId,\n" +
                "       l.transferSlipCode,\n" +
                "       l.momJobNumber,\n" +
                "       l.momPartsDrawingNumber,\n" +
                "       l.momPartsDrawingName,\n" +
                "       l.TRANSFERUNIT,\n" +
                "       l.consigneeCheckerId,\n" +
                "       l.transferCheckerId,\n" +
                "       l.productionOrderId,\n" +
                "       c.MOMFACTORYNAME_CHS                              transferUnitName,\n" +
                "       u.NAME_CHS                                        transferChecker,\n" +
                "       g.NAME_CHS                                        consigneeChecker,\n" +
                "       TO_CHAR(l.transferDate, 'yyyy-mm-dd hh24:mi:ss')  transferDate,\n" +
                "       l.CONSIGNEE,\n" +
                "       gc.MOMFACTORYNAME_CHS                             consigneeName,\n" +
                "       TO_CHAR(l.consigneeDate, 'yyyy-mm-dd hh24:mi:ss') consigneeDate\n";
        String fromWhere = " FROM DGMOMPTDGMOMGLSYMLJZSD l\n" +
                "         left join GSPUSER u on u.ID = l.transferCheckerId\n" +
                "         left join GSPUSER g on g.ID = l.consigneeCheckerId\n" +
                "         left join DGMOMPTGCJMSYMGCGL c on c.ID = l.TRANSFERUNIT\n" +
                "         left join DGMOMPTGCJMSYMGCGL gc on gc.ID = l.CONSIGNEE\n" +
                " WHERE l.MOMDATASTATE = 0 " +
                " AND NVL(l.MomType,'0') = '" + type + "' \n" + (isNotBlank(dto.getMomTransferNumber()) ? " AND l.transferSlipCode LIKE '%" + dto.getMomTransferNumber() + "%'" : "");
        if (isNotBlank(vo.getFactoryId())) {
            fromWhere += " AND ( l.transferOutWorkshopId LIKE '%" + vo.getFactoryId() + "%' OR l.transferInWorkshopId LIKE '%" + vo.getFactoryId() + "%' ) ";
        } else {
            String factoryId = new CommonMethods().getDefaultFactoryId();
            if (isNotBlank(factoryId)) {
                fromWhere += " AND (l.transferOutWorkshopId in (" + factoryId + ") OR l.transferInWorkshopId in (" + factoryId + ")) ";
            }
        }
        if (isNotBlank(dto.getJobNumber())) {
            fromWhere += " AND l.momJobNumber LIKE '%" + dto.getJobNumber() + "%' ";
        }
        if (isNotBlank(dto.getPartNumber())) {
            fromWhere += " AND l.momPartsDrawingNumber LIKE '%" + dto.getPartNumber() + "%' ";
        }
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, " ORDER BY l.transferDate DESC  ", dto.getPageNum(), dto.getPageSize());
        return sql;
    }


    @Override
    public Result<?> queryWLDetail(GhAndPartNumDto dto) {
        if (!isNotBlank(dto.getId())) {
            return Result.error("主表ID不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = queryWLDetailSql(dto);
            List<SaveLjZsdDetailDto> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SaveLjZsdDetailDto>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }

    @Override
    public Result<?> deleteByIds(List<String> ids, HttpServletRequest request) {
        if (CollectionUtils.isEmpty(ids)) {
            return Result.error("请选择需要删除的数据！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            RequestParametersVo vo = convertRequestParameters(request);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = " update DGMOMPTDGMOMGLSYMLJZSDMX\n" +
                    "set MOMCREATEEDIT_LASTCHANGEDBY = '" + vo.getUserName() + "',\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                    "    MOMDATASTATE                = 1\n" +
                    "where PARENTID in (" + StringConvertUtil.listConvertInString(ids) + ") ";
            getBqlExecuter().executeBqlStatement(sql);
            String sql1 = " update\n" +
                    "    DGMOMPTDGMOMGLSYMLJZSD\n" +
                    " set MOMDATASTATE                = 1,\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDBY = '" + vo.getUserName() + "',\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate\n" +
                    " where ID in  (" + StringConvertUtil.listConvertInString(ids) + ")  ";
            getBqlExecuter().executeBqlStatement(sql1);
            return Result.OK("删除成功！");
        });
    }

    @Override
    public Result<?> deleteDetailByIds(List<String> ids, HttpServletRequest request) {
        if (CollectionUtils.isEmpty(ids)) {
            return Result.error("请选择需要删除的数据！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            RequestParametersVo vo = convertRequestParameters(request);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = " update DGMOMPTDGMOMGLSYMLJZSDMX\n" +
                    "set MOMCREATEEDIT_LASTCHANGEDBY = '" + vo.getUserName() + "',\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                    "    MOMDATASTATE                = 1\n" +
                    "where ID in (" + StringConvertUtil.listConvertInString(ids) + ") ";
            int i = getBqlExecuter().executeBqlStatement(sql);
            if (i == 0 || i < ids.size()) {
                throw new Exception("删除失败！请刷新列表确认数据是否已被删除！");
            }
            return Result.OK("删除成功！");
        });
    }

    @Override
    public Result<?> getGJKWLData(GhAndPartNumDto dto) {
        if (dto == null) {
            return Result.error("参数不能为空！");
        }
        if (!isNotBlank(dto.getMomTransferNumber())) {
            return Result.error("转运单号不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getGJKWLDataSql(dto);
            if (isNotBlank(dto.getJobNumber())) {
                sql += " AND p.WORKNO LIKE '%" + dto.getJobNumber() + "%' ";
            }
            if (isNotBlank(dto.getPartNumber())) {
                sql += " AND p.PARTDRAWNO LIKE '%" + dto.getPartNumber() + "%' ";
            }
            List<GJKWLDataVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GJKWLDataVo>() {
            });
            return Result.OK("查询成功！", list);
        });
    }

    @Override
    public Result<?> saveGjZsd(SaveLjZsdDto dto, HttpServletRequest request) {
        if (dto == null || CollectionUtils.isEmpty(dto.getList())) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp ljzsdLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.LJZSDMETAID.getMetaId());
            String mainId = isNotBlank(dto.getId()) ? dto.getId() : ljzsdLcp.retrieveDefault().getID();
            RequestParametersVo vo = convertRequestParameters(request);
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            //处理主表数据
            handleMainChange(mainChange, dto, "1");
            if (isNotBlank(vo.getUserName())) {
                ValueObjModifyChangeDetail updateInfoChange = new ValueObjModifyChangeDetail();
                if (isNotBlank(dto.getId())) {
                    updateInfoChange.getPropertyChanges().put("CreatedBy", vo.getUserName());
                }
                updateInfoChange.getPropertyChanges().put("LastChangedBy", vo.getUserName());
                mainChange.getPropertyChanges().put("MomCreateEdit", updateInfoChange);
            } else {
                throw new Exception("用户名不能为空，请登录再试！");
            }
            //处理子表数据
            handleChildChange(mainId, mainChange, dto, ljzsdLcp, vo);
            ljzsdLcp.save();
            return Result.OK("保存成功！");
        });
    }

    @Override
    public Result<?> queryGJZSDList(GhAndPartNumDto dto, HttpServletRequest request) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            RequestParametersVo vo = convertRequestParameters(request);
            String flag = "1";
            String sql = queryLJZSDListSql(dto, flag, vo);
            List<SaveLjZsdDto> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SaveLjZsdDto>() {
            });
            String countSql = queryLJZSDListCountSql(dto, flag, vo);
            Object i = getBqlExecuter().executeScalar(countSql);
            return Result.OK(list, "查询成功！", i == null ? 0 : Integer.parseInt(i.toString()));
        });
    }

    @Override
    public Result<?> queryGJZSDDetail(GhAndPartNumDto dto) {
        if (dto == null || dto.getId() == null) {
            return Result.error("主表ID不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = queryGJZSDDetailSql(dto);
            List<SaveLjZsdDetailDto> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SaveLjZsdDetailDto>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }

    private String queryGJZSDDetailSql(GhAndPartNumDto dto) {
        return " select\n" +
                "    g.MomJobNumber,\n" +
                "    g.MomPartDrawingNumber,\n" +
                "    g.MomComponentDrawing momComponentDrawing,\n" +
                "    g.MomComponentName compName,\n" +
                "    m.id,\n" +
                "    m.momNumber,\n" +
                "    m.momNotes,\n" +
                "    m.wlmxId\n" +
                "  FROM DGMOMPTDGMOMGLSYMLJZSDMX m \n" +
                "  LEFT JOIN DGMOMPTDGMOMGLSYMWLGLGJK g ON g.ID = m.WLMXID\n" +
                " WHERE m.MOMDATASTATE = 0\n" +
                "  and m.PARENTID = '" + dto.getId() + "' ";
    }

    private String getGJKWLDataSql(GhAndPartNumDto dto) {
        return " SELECT w.MOMTRANSFERNUMBER,\n" +
                "       m.ID         CHILDID,\n" +
                "       w.MOMSHIPPER,\n" +
                "       w.MOMCONSIGNEE,\n" +
                "       w.MOMDISPATCHER,\n" +
                "       w.MOMDISPATCHERID,\n" +
                "       w.MOMCONSIGNEEID,\n" +
                "       p.WORKNO     MOMJOBNUMBER,\n" +
                "       p.PARTDRAWNO MOMPARTDRAWINGNUMBER,\n" +
                "       p.COMPDRAWNO MOMCOMPONENTDRAWING,\n" +
                "       p.COMPNAME   MOMPARTNAME,\n" +
                "       p.QUANTITY   MOMNUMBER\n" +
                "FROM DGMOMPTDGMOMGLSYMWLGLGJK m\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMWLGL w ON m.PARENTID = w.ID\n" +
                "         LEFT JOIN DBCMISGYLXWWRWZB p ON p.ID = m.MOMPLANID\n" +
                "WHERE w.MOMDATASTATE = 0\n" +
                "  AND m.MOMDATASTATE = 0\n" +
                "  AND w.MomType = '1'\n" +
                "  AND w.MomTransferNumber LIKE '%" + dto.getMomTransferNumber() + "%' ";
    }

    private String queryWLDetailSql(GhAndPartNumDto dto) {
        return " select m.ID,\n" +
                "       m.componentId,\n" +
                "       m.material,\n" +
                "       m.specifications,\n" +
                "       m.length,\n" +
                "       m.momNumber,\n" +
                "       m.momNotes,\n" +
                "       m.wlmxId,\n" +
                "       q.DRAWING MomComponentDrawing,\n" +
                "       q.compName,      " +
                "       q.singleWeight,      " +
                "       q.sumWeight,      " +
                "       wlmx.MomJobNumber,      " +
                "       wlmx.MomPartDrawingNumber,      " +
                "       w.MOMTRANSFERNUMBER momTransferNumber\n" +
                "from DGMOMPTDGMOMGLSYMLJZSDMX m\n" +
                "         left join DGMOMPTDGMOMGLSYMWLGLMX wlmx on wlmx.ID = m.WLMXID\n" +
                "         left join DGMOMPTDGMOMGLSYMWLGL w on w.ID = wlmx.PARENTID\n" +
                "         left join DGMOMPTDGFGMCOMPONENT q on q.id = m.componentId\n" +
                " where m.MOMDATASTATE = 0\n" +
                "  and m.PARENTID = '" + dto.getId() + "' ";
    }


    private Boolean pdReceivingUnitStatus(String xbkID) {
        String sql = "select RECEIVINGUNITSTATUS\n" +
                "from DGMOMPTDGMOMGLLXCSXBK\n" +
                "where ID = '" + xbkID + "'";
        Object o = getBqlExecuter().executeScalar(sql);
        return o != null && o.equals("1");
    }

    private String queryWxXbkByConditions(String momjobnumber, String mompartdrawingnumber, String momcomponentdrawing, String momconsignee) {
        return " select\n" +
                "    ID\n" +
                "from DGMOMPTDGMOMGLLXCSXBK\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMJOBNUMBER = '" + momjobnumber + "'\n" +
                "  and MOMCOMPONENTDRAWINGNO = '" + momcomponentdrawing + "'\n" +
                "  and MOMPARTDRAWINGNUMBER = '" + mompartdrawingnumber + "'\n" +
                "  and RECEIVINGUNIT = '" + momconsignee + "' ";
    }


    private String queryChildListByMainIdSql(QueryMainListDto dto) {
        StringBuilder filter = new StringBuilder();
        if (isNotBlank(dto.getJobNumber())) {
            filter.append(" AND m.MOMJOBNUMBER LIKE '%").append(escapeSql(dto.getJobNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPartNumber())) {
            filter.append(" AND x.MOMCOMPONENTDRAWINGNO  LIKE '%").append(escapeSql(dto.getPartNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPhCode())) {
            filter.append(" AND p.BALANCEORDERNO LIKE '%").append(escapeSql(dto.getPhCode())).append("%' ");
        }
        if (isNotBlank(dto.getComponentNumber())) {
            filter.append(" AND m.MOMPARTDRAWINGNUMBER  LIKE '%").append(escapeSql(dto.getComponentNumber())).append("%' ");
        }
        if (isNotBlank(dto.getMainId())) {
            filter.append(" AND m.PARENTID = '").append(escapeSql(dto.getMainId())).append("' ");
        }
        //app
        if (isNotBlank(dto.getZyCode())) {
            filter.append(" AND w.MOMTRANSFERNUMBER LIKE '%").append(escapeSql(dto.getZyCode())).append("%' ");
        }

        String selectColumns = "    res.CHILDID,\n" +
                "       res.MAINID,\n" +
                "       res.DISPATCHERORDERID,\n" +
                "       res.PHYSICALCHECKUSER,\n" +
                "       res.CHECKESIGNATURE,\n" +
                "       res.MOMXBKID,\n" +
                "       res.BALANCEORDERNO,\n" +
                "       res.MOMJOBNUMBER,\n" +
                "       res.MOMPARTDRAWINGNUMBER,\n" +
                "       res.MOMCOMPONENTDRAWING,\n" +
                "       res.MOMRELATEDPROCESSES,\n" +
                "       res.WORKSHOPID,\n" +
                "       res.MOMFACTORYSHORTNAME,\n" +
                "       res.MOMNUMBER,\n" +
                "       res.COMPONENTGID,\n" +
                "       res.MOMDISPATCHER,\n" +
                "       res.MOMDISPATCHERID,\n" +
                "       res.MOMCONSIGNEE,\n" +
                "       res.MOMCONSIGNEEID,\n" +
                "       res.MomConsigneeUser,\n" +
                "       res.MomConsigneeUserId,\n" +
                "       TO_CHAR(res.MomConsigneeTime, 'yyyy-mm-dd hh24:mi:ss') AS MomConsigneeTime,\n" +
                "       res.PARTORDERPLANID,\n" +
                "       res.QUALITYINSPECTIONSTATUS,\n" +
                "       res.MOMPARTNAME," +
                "       res.MOMSHIPMENTQUANTITY,\n" +
                "       res.MOMRECEIVEDQUANTITY\n";
        String fromWhere = " FROM (SELECT t.*,\n" +
                "             ROW_NUMBER() OVER (\n" +
                "                 PARTITION BY\n" +
                "                     t.CHILDID,\n" +
                "                     t.MAINID,\n" +
                "                     t.MOMXBKID,\n" +
                "                     t.BALANCEORDERNO,\n" +
                "                     t.MOMJOBNUMBER,\n" +
                "                     t.MOMPARTDRAWINGNUMBER,\n" +
                "                     t.MOMCOMPONENTDRAWING,\n" +
                "                     t.MOMRELATEDPROCESSES,\n" +
                "                     t.WORKSHOPID,\n" +
                "                     t.MOMFACTORYSHORTNAME,\n" +
                "                     t.MOMNUMBER,\n" +
                "                     t.COMPONENTGID,\n" +
                "                     t.MOMDISPATCHER,\n" +
                "                     t.MOMDISPATCHERID,\n" +
                "                     t.MOMCONSIGNEE,\n" +
                "                     t.MOMCONSIGNEEID,\n" +
                "                     t.MomConsigneeUser,\n" +
                "                     t.MomConsigneeUserId,\n" +
                "                     t.MomConsigneeTime,\n" +
                "                     t.PARTORDERPLANID,\n" +
                "                     t.QUALITYINSPECTIONSTATUS,\n" +
                "                     t.MOMPARTNAME,\n" +
                "                     t.MomShipmentQuantity,\n" +
                "                     t.MomReceivedQuantity" +
                "                 ORDER BY\n" +
                "                     CASE\n" +
                "                         WHEN t.PHYSICALCHECKUSER IS NOT NULL\n" +
                "                             OR t.CHECKESIGNATURE IS NOT NULL\n" +
                "                             THEN 1\n" +
                "                         ELSE 2\n" +
                "                         END,\n" +
                "                     DBMS_RANDOM.VALUE\n" +
                "                 ) rn\n" +
                "      FROM (SELECT m.ID                                CHILDID,\n" +
                "                   m.PARENTID                          MAINID,\n" +
                "                   o.ID                                DISPATCHERORDERID,\n" +
                "                   o.PHYSICALCHECKUSER,\n" +
                "                   o.CHECKESIGNATURE,\n" +
                "                   x.ID                                MOMXBKID,\n" +
                "                   p.BALANCEORDERNO,\n" +
                "                   x.MOMJOBNUMBER,\n" +
                "                   x.MOMPARTDRAWINGNUMBER,\n" +
                "                   x.MOMCOMPONENTDRAWINGNO             MOMCOMPONENTDRAWING,\n" +
                "                   x.MOMRELATEDPROCESSES,\n" +
                "                   x.WORKSHOPID,\n" +
                "                   g.MOMFACTORYNAME_CHS                MOMFACTORYSHORTNAME,\n" +
                "                   x.MOMNUMBER               MOMNUMBER,\n" +
                "                   m.MOMCONSIGNEE,\n" +
                "                   m.MOMCONSIGNEEID,\n" +
                "                   b.COMPONENTGID,\n" +
                "                   w.MOMDISPATCHER,\n" +
                "                   w.MOMDISPATCHERID,\n" +
//                "                   w.MOMCONSIGNEE,\n" +
//                "                   w.MOMCONSIGNEEID,\n" +
                "                   m.MOMPARTPLANID                     PARTORDERPLANID,\n" +
                "                   NVL(m.QUALITYINSPECTIONSTATUS, '0') QUALITYINSPECTIONSTATUS,\n" +
                "                   x.MOMPARTNAME                       MOMPARTNAME," +
                "                   m.MomConsigneeUser,\n" +
                "                   m.MomConsigneeUserId,\n" +
                "                   m.MomConsigneeTime,\n" +
                "                   m.MomShipmentQuantity,\n" +
                "                   m.MomReceivedQuantity\n" +
                "            FROM DGMOMPTDGMOMGLSYMWLGLMX m\n" +
                "                     LEFT JOIN DGMOMPTDGMOMGLSYMWLGL w ON m.PARENTID = w.ID\n" +
                "                     LEFT JOIN DGMOMPTDGMOMGLLXCSXBK x ON m.MOMXBKID = x.ID\n" +
                "                     LEFT JOIN DGMOMPTOUTSOURCINGPLAN p ON p.ID = x.OUTSOURCINGPLANID\n" +
                "                     LEFT JOIN DGMOMPTGCJMSYMGCGL g ON g.ID = x.WORKSHOPID\n" +
                "                     LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON b.ID = x.MOMBATCHPRODUCTIONORDERID\n" +
                "                     LEFT JOIN DGMOMPTDISPATCHORDER o ON o.OUTSOURCINGDETAILID = x.OUTSOURINGPLANDETAILID\n" +
                "            WHERE m.MOMDATASTATE = 0\n" + filter +
                "              ) t) res\n" +
                "WHERE res.rn = 1 ";
        return SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
    }

    private String queryWXXBKListSql(QueryMainListDto dto, RequestParametersVo vo) {
        String s = buildWXXBKFilterConditions(dto, vo);
        String selectColumns = "     x.ID MOMXBKID,\n" +
                "    p.BALANCEORDERNO,\n" +
                "    x.MOMJOBNUMBER,\n" +
                "    x.MOMPARTDRAWINGNUMBER,\n" +
                "    x.MOMCOMPONENTDRAWINGNO MOMCOMPONENTDRAWING,\n" +
                "    x.MOMRELATEDPROCESSES,\n   " +
                "    x.WORKSHOPID,\n" +
                "    x.MOMNUMBER,\n" +
                "    x.MOMPARTNAME,\n" +
                "    g.MOMFACTORYNAME_CHS MOMFACTORYSHORTNAME, \n" +
                "    b.COMPONENTGID,\n" +
                "    x.MOMBATCHPRODUCTIONORDERID BATCHID, \n" +
                "    x.MomShipmentQuantity, \n" +
                "    d.SUDDENCHANGEDEL, \n" +
                "    b.PARTORDERPLANID \n";
        String fromWhere = " from DGMOMPTDGMOMGLLXCSXBK x\n" +
                "         left join DGMOMPTOUTSOURCINGPLAN p on p.ID = x.OUTSOURCINGPLANID\n " +
                "         LEFT JOIN DGMOMPTOUTSOURCINGDATA d ON d.ID = x.OUTSOURINGPLANDETAILID\n " +
                "         left join DGMOMPTGCJMSYMGCGL g on g.ID = x.WORKSHOPID \n" +
                "         left join DGMOMPTCOMPONENTBATCHORDER b on b.ID = x.MOMBATCHPRODUCTIONORDERID \n" +
                " where x.MOMDATASTATE = 0 AND x.MOMNUMBER > NVL(x.MomShipmentQuantity,0) " + s;
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", dto.getPageNum(), dto.getPageSize());
        return sql;
    }

    public String buildFilterConditions(QueryMainListDto dto, RequestParametersVo vo) {
        //String factoryId = new CommonMethods().getDefaultFactoryId();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        StringBuilder filter = new StringBuilder();
        filter.append(" AND NVL(m.MOMTYPE,'0') = '0' ");
        if (isNotBlank(dto.getMomDispatcher())) {
            filter.append(" AND m.MOMDISPATCHER LIKE '%").append(escapeSql(dto.getMomDispatcher())).append("%' ");
        }
        if (isNotBlank(dto.getMomConsignee())) {
            filter.append(" AND m.MOMCONSIGNEE LIKE '%").append(escapeSql(dto.getMomConsignee())).append("%' ");
        }
        if (isNotBlank(dto.getMomConsigneeUser())) {
            filter.append(" AND m.MOMCONSIGNEEUSER LIKE '%").append(escapeSql(dto.getMomConsigneeUser())).append("%' ");
        }
        if (isNotBlank(dto.getMomShipper())) {
            filter.append(" AND m.MOMSHIPPER LIKE '%").append(escapeSql(dto.getMomShipper())).append("%' ");
        }
        if (isNotBlank(dto.getJobNumber())) {
            filter.append(" AND x.MOMJOBNUMBER LIKE '%").append(escapeSql(dto.getJobNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPartNumber())) {
            filter.append(" AND x.MOMCOMPONENTDRAWINGNO LIKE '%").append(escapeSql(dto.getPartNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPhCode())) {
            filter.append(" AND p.BALANCEORDERNO LIKE '%").append(escapeSql(dto.getPhCode())).append("%' ");
        }
        if (isNotBlank(dto.getComponentNumber())) {
            filter.append(" AND x.MOMPARTDRAWINGNUMBER LIKE '%").append(escapeSql(dto.getComponentNumber())).append("%' ");
        }
        if (isNotBlank(dto.getZyCode())) {
            filter.append(" AND m.MOMTRANSFERNUMBER LIKE '%").append(escapeSql(dto.getZyCode())).append("%' ");
        }
        if (isNotBlank(dto.getStatus())) {
            filter.append(" AND m.MOMLOGISTICSSTATUS = '").append(escapeSql(dto.getStatus())).append("' ");
        }
        if (dto.getStartTime() != null) {
            filter.append(" AND m.MOMDELIVERYTIME >= TO_TIMESTAMP('")
                    .append(dto.getStartTime().format(formatter)).append("', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (dto.getEndTime() != null) {
            filter.append(" AND m.MOMDELIVERYTIME <= TO_TIMESTAMP('")
                    .append(dto.getEndTime().format(formatter)).append("', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (isNotBlank(vo.getFactoryName())) {
            filter.append(" AND (m.MOMDISPATCHER = '").append(escapeSql(vo.getFactoryName())).append("' ");
            filter.append(" OR m.MOMCONSIGNEE = '").append(escapeSql(vo.getFactoryName())).append("' ) ");
        }
        /*else {
           if (isNotBlank(vo.getFactoryId())) {
                filter.append(" AND (m.MomDispatcherID = '" + vo.getFactoryId() + "' ");
                filter.append(" OR m.MomConsigneeID = '" + vo.getFactoryId() + "') ");
            }
            if (isNotBlank(factoryId)) {
                filter.append(" AND (m.MomDispatcherID in (" + factoryId + ") ");
                filter.append(" OR m.MomConsigneeID in (" + factoryId + ")) ");
            }
        }*/
        if (isNotBlank(dto.getPhCode())) {
            filter.append(" AND p.BALANCEORDERNO LIKE '%").append(escapeSql(dto.getPhCode())).append("%' ");
        }
        return filter.toString();
    }

    public String buildWXXBKFilterConditions(QueryMainListDto dto, RequestParametersVo vo) {
        StringBuilder filter = new StringBuilder();
        if (isNotBlank(dto.getJobNumber())) {
            filter.append(" AND x.MOMJOBNUMBER LIKE '%").append(escapeSql(dto.getJobNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPartNumber())) {
            filter.append(" AND x.MOMCOMPONENTDRAWINGNO LIKE '%").append(escapeSql(dto.getPartNumber())).append("%' ");
        }
        if (isNotBlank(dto.getPhCode())) {
            filter.append(" AND p.BALANCEORDERNO LIKE '%").append(escapeSql(dto.getPhCode())).append("%' ");
        }
        if (isNotBlank(dto.getComponentNumber())) {
            filter.append(" AND x.MOMPARTDRAWINGNUMBER LIKE '%").append(escapeSql(dto.getComponentNumber())).append("%' ");
        }
        if (isNotBlank(dto.getZyCode())) {
            filter.append(" AND m.MOMTRANSFERNUMBER LIKE '%").append(escapeSql(dto.getZyCode())).append("%' ");
        }
        if (isNotBlank(vo.getFactoryName())) {
            filter.append(" AND x.DISPATCHINGUNIT = '").append(escapeSql(vo.getFactoryName())).append("' ");
        }
        return filter.toString();
    }

    private String queryMainListSql(QueryMainListDto dto, RequestParametersVo vo) {
        String s = buildFilterConditions(dto, vo);
        String selectColumns = "  distinct  m.ID MAINID,\n" +
                "    m.MOMTRANSFERNUMBER,\n" +
                "    m.MOMCONSIGNEE,\n" +
                "    TO_CHAR(m.MOMCONSIGNEETIME, 'yyyy-mm-dd hh24:mi:ss') AS MOMCONSIGNEETIME,\n" +
                "    m.MOMCONSIGNEEUSER,\n" +
                "    TO_CHAR(m.MOMDELIVERYTIME, 'yyyy-mm-dd hh24:mi:ss') AS MOMDELIVERYTIME,\n" +
                "    m.MOMDISPATCHER,\n" +
                "    m.MOMLOGISTICSSTATUS,\n" +
                "    m.MOMSHIPPER,\n" +
                "    m.MOMCONSIGNEEID,\n" +
                "    m.MOMDISPATCHERID," +
                "    m.MOMSHIPPERURL,\n" +
                "    m.MOMCONSIGNEEUSERURL,\n" +
                "    NVL(qs.MAINQUALITYSTATUS, '0')                         AS QUALITYINSPECTIONSTATUS \n";
        String fromWhere = " FROM DGMOMPTDGMOMGLSYMWLGL m\n" +
                "  LEFT JOIN (SELECT PARENTID,\n" +
                "                           CASE\n" +
                "                               WHEN MIN(NVL(QUALITYINSPECTIONSTATUS, '0')) = '1'\n" +
                "                                   AND MAX(NVL(QUALITYINSPECTIONSTATUS, '0')) = '1'\n" +
                "                                   THEN '1'\n" +
                "                               ELSE '0'\n" +
                "                               END AS MainQualityStatus\n" +
                "                    FROM DGMOMPTDGMOMGLSYMWLGLMX\n" +
                "                    where MOMDATASTATE = 0\n" +
                "                    GROUP BY PARENTID) qs ON qs.PARENTID = m.ID " +
                "    left join DGMOMPTDGMOMGLSYMWLGLMX mx on mx.PARENTID = m.ID\n" +
                "    LEFT JOIN DGMOMPTDGMOMGLLXCSXBK x on mx.MOMXBKID = x.ID \n" +
                "    left join DGMOMPTOUTSOURCINGPLAN p on p.ID = x.OUTSOURCINGPLANID" +
                " WHERE m.MOMDATASTATE = 0 \n" +
                s;
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, " ORDER BY  m.MOMDELIVERYTIME DESC", dto.getPageNum(), dto.getPageSize());
        return sql;
    }

    private boolean isNotBlank(String str) {
        return str != null && !str.trim().isEmpty();
    }

    private String escapeSql(String input) {
        return input.replace("'", "''");
    }
}
