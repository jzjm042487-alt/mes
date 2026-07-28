package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.service.impl;

import com.alibaba.excel.EasyExcel;
import com.alibaba.fastjson.JSON;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.edp.wf.runtime.api.payload.StartProcessPayload;
import com.inspur.edp.wf.runtime.entity.ExecutionResponse;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.constants.SqlConstants;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.sendMessage.SendMessageCommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.query.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.service.ToolsAndFixturesService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.util.DistributedLockUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.rpc.api.service.RpcClient;
import io.iec.edp.caf.sysmanager.api.data.user.UserExtend;
import io.iec.edp.caf.sysmanager.api.manager.user.UserExtendManager;
import io.micrometer.core.instrument.util.StringUtils;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @name ToolsAndFixturesServiceImpl
 * @title null.java
 * @Date 2024:08:02 09:26:14
 **/
@Service
public class ToolsAndFixturesServiceImpl extends BaseService implements ToolsAndFixturesService {
    private Logger logger = LoggerFactory.getLogger(ToolsAndFixturesServiceImpl.class);
    private static UserExtendManager userManager = SpringBeanUtils.getBean(UserExtendManager.class);
    public static final String SERVICE_ID = "com.inspur.edp.wf.runtime.api.RuntimeExecutionService.startProcess";
    public static final String CANCEL_SERVICE_ID = "com.inspur.edp.wf.runtime.api.RuntimeExecutionService.cancelSubmit";
    public static final String SUNAME = "wf";
    public static final String FORMAT_TEXT_MSG_ZFDY = "%s提交了%s,请进入%s页面进行查看";
    public static final String FORMAT_OVERDUE_TEXT_MSG_ZFDY = "%s你好，你申领/审批的临借工具【%s】借出时间已到期，请尽快处理。用户点击消息后可查看详细信息";
    public static final String GJGZ_KCMX_CODE = "DGMOMGLSYMGJGZKCMXB";
    public static final String GJGZ_CODE_FIELD = "MomNumber";
    public static final String GJGZ_RK_DEFAULT_ENCODING_RULE = "09b7cb66-7d35-4648-9276-c5a4202f6faa";
    public static final String GJGZ_CK_DEFAULT_ENCODING_RULE = "eca38800-a436-486e-a8a6-28c7ff7abbc6";
    public static final String UPDATE_GJGZ_BASE_DATA = " INSERT INTO DGMOMPTDGMOMGLSYMGJGZJCXXB\n" +
            "(\n" +
            "    ID,\n" +
            "    MOMMATERIALCODE,\n" +
            "    MOMMATERIALNAME,\n" +
            "    MOMSPECIFICATION,\n" +
            "    MOMWORKSHOPID,\n" +
            "    MOMCREATEEDIT_CREATEDON,\n" +
            "    MOMCREATEEDIT_CREATEDBY,\n" +
            "    MOMCREATEEDIT_LASTCHANGEDON,\n" +
            "    MOMCREATEEDIT_LASTCHANGEDBY,\n" +
            "    MOMDATASTATE\n" +
            ")\n" +
            "SELECT\n" +
            "    SYS_GUID(),\n" +
            "    sap.MOMMATERIALCODE,\n" +
            "    sap.MOMMATERIALNAME,\n" +
            "    sap.MOMSPECIFICATION,\n" +
            "    sap.MOMWORKSHOPID,\n" +
            "    SYSDATE,\n" +
            "    'sap',\n" +
            "    SYSDATE,\n" +
            "    'sap',\n" +
            "    0\n" +
            "FROM DGMOMPTDGMOMGLSYMGJGZSAP sap\n" +
            "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZJCXXB jc\n" +
            "                   ON jc.MOMMATERIALCODE = sap.MOMMATERIALCODE\n" +
            "                       AND jc.MOMMATERIALNAME = sap.MOMMATERIALNAME\n" +
            "                       AND jc.MOMWORKSHOPID = sap.MOMWORKSHOPID\n" +
            "                       AND jc.MOMSPECIFICATION = sap.MOMSPECIFICATION\n" +
            "                       AND jc.MOMDATASTATE = 0\n" +
            "WHERE jc.ID IS NULL ";
    public static final String KCMX_WYZCHECK_SQL = "select\n" +
            "    count(1) \n" +
            "from DGMOMPTDGMOMGLSYMGJGZKCMXB\n" +
            "where MOMDATASTATE = 0 and MomIsScrapped = '0'\n" +
            "  and PARENTID = '%s'\n" +
            "  and MOMUNIQUENUMBER in (%s)";
    public static final String KCMX_SQL = "select mx.ID,\n" +
            "       mx.MOMUNIQUENUMBER,\n" +
            "       mx.MOMNUMBER,\n" +
            "       g.MOMMATERIALCODE,\n" +
            "       g.MOMMATERIALNAME,\n" +
            "       g.MOMMATERIALTYPE,\n" +
            "       g.MOMMODELNUMBER,\n" +
            "       g.MOMSPECIFICATION,\n" +
            "       g.MOMTYPE,\n" +
            "       g.MOMUNIT\n" +
            "from DGMOMPTDGMOMGLSYMGJGZKCMXB mx\n" +
            "         left join DGMOMPTDGMOMGLSYMGJGZKCB k on mx.PARENTID = k.ID\n" +
            "         left join DGMOMPTDGMOMGLSYMGJGZJCXXB g on g.ID = k.MOMTOOLINAID\n" +
            "where mx.MOMDATASTATE = 0 and mx.MOMNUMBER > 0  " +
            "  and mx.MomLendingStatus = '1'\n" +
            "  and mx.MomIsScrapped = '0'\n" +
            "  and mx.PARENTID = '%s'";
    //已经发放的库存明细
    public static final String KCMX_YXF_SQL = "select mx.ID,\n" +
            "       mx.MOMUNIQUENUMBER,\n" +
            "       mx.MOMNUMBER,\n" +
            "       g.MOMMATERIALCODE,\n" +
            "       g.MOMMATERIALNAME,\n" +
            "       g.MOMMATERIALTYPE,\n" +
            "       g.MOMMODELNUMBER,\n" +
            "       g.MOMSPECIFICATION,\n" +
            "       g.MOMTYPE,\n" +
            "       g.MOMUNIT\n" +
            "from DGMOMPTDGMOMGLSYMGJGZKCMXB mx\n" +
            "         left join DGMOMPTDGMOMGLSYMGJGZKCB k on mx.PARENTID = k.ID\n" +
            "         left join DGMOMPTDGMOMGLSYMGJGZJCXXB g on g.ID = k.MOMTOOLINAID\n" +
            "where mx.MOMDATASTATE = 0\n" +
            "  and mx.MOMNUMBER = 0\n" +
            "  and mx.MOMCRKMXID = '%s'";
    //查询基础信息
    public static final String GJGZ_JCXX_SQL = "select ID\n" +
            "from DGMOMPTDGMOMGLSYMGJGZJCXXB\n" +
            "where MOMDATASTATE = 0\n" +
            "  and MomMaterialName = '%s'\n" +
            "  and MomMaterialCode = '%s'" +
            "  and momType = '%s'" +
            "  and MomWorkShopId = '%s'";
    //查询工具工装库存id信息
    public static final String GJGZ_KCXX_SQL = "select ID,\n" +
            "       MOMPHYSICALINVENTORY,\n" +
            "       MOMTOOLINAID\n" +
            "from DGMOMPTDGMOMGLSYMGJGZKCB\n" +
            "where MOMDATASTATE = 0\n" +
            "  and MOMRESERVOIRAREAID = '%s'\n" +
            "  and MomGoodSalLocationId = '%s'\n" +
            "  and MomWorkShopId = '%s'\n" +
            "  and MOMTOOLINAID = (select ID\n" +
            "                      from DGMOMPTDGMOMGLSYMGJGZJCXXB\n" +
            "                      where MOMDATASTATE = 0\n" +
            "                        and MomMaterialName = '%s'\n" +
            "                        and MomMaterialCode = '%s'\n" +
            "                        and MomWorkShopId = '%s'\n" +
            "                        )";
    //查询工具工装库存信息SQL
    public static final String GJGZ_KC_SQL = "select ID,\n" +
            "       MOMPHYSICALINVENTORY \n" +
            "from DGMOMPTDGMOMGLSYMGJGZKCB\n" +
            "where MOMDATASTATE = 0\n" +
            "  and MOMRESERVOIRAREAID = '%s'\n" +
            "  and MomGoodSalLocationId = '%s'\n" +
            "  and MOMTOOLINAID = '%s'";
    //查询工具工装库存信息SQL
    public static final String GJGZ_UPDATEKCMX_SQL = "update DGMOMPTDGMOMGLSYMGJGZKCMXB\n" +
            "set PARENTID = '%s',MOMCREATEEDIT_LASTCHANGEDON = sysdate,MOMCREATEEDIT_LASTCHANGEDBY = '%s'\n" +
            "where PARENTID = '%s'";
    //查询工具工装出入库明细信息SQL
    public static final String GJGZ_UPDATECRKMX_SQL = "update DGMOMPTDGMOMGLSYMGJGZCRKMXB\n" +
            "set MOMGJKCID = '%s',MOMCREATEEDIT_LASTCHANGEDON = sysdate,MOMCREATEEDIT_LASTCHANGEDBY = '%s'\n" +
            "where MOMGJKCID = '%s'";
    //查询工具工装库存信息SQL
    public static final String queryKC = " SELECT MOMPHYSICALINVENTORY " +
            " FROM DGMOMPTDGMOMGLSYMGJGZKCB WHERE ID = '%s' ";


    private RpcClient rpcClient = SpringBeanUtils.getBean(RpcClient.class);

    @Override
    public Result<?> receiveSapBaseDatas(List<ReceiveSapBaseData> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("推送数据不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp sapjlLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZSAPJLBMETAID.getMetaId());
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<String> ids = Arrays.asList(
                    "3192aa47-9441-44ad-b494-87a3d17d3c9a",
                    "ba78a506-8f9f-49d3-8632-e548746c7b56",
                    "a25ba54e-3a09-479b-aaff-d6b4181bce86",
                    "14720016-072c-4752-8a16-d37d1ad866af",
                    "27c506db-db09-4e6d-a44e-02eaa9eb41e6",
                    "afcd26b9-4103-485f-8c31-12ea8964feed"
            );
            //删除sap记录表所有数据
            getBqlExecuter().executeBqlStatement(" TRUNCATE TABLE DGMOMPTDGMOMGLSYMGJGZSAP ");
            for (String id : ids) {
                for (ReceiveSapBaseData item : list) {
                    IEntityData data = sapjlLcp.retrieveDefault();
                    ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                    detail.getPropertyChanges().put("MomWorkShopId", id);
                    detail.getPropertyChanges().put("MomMaterialCode", item.getMomMaterialCode());
                    if (!isNotEmpty(item.getMomSpecification())) {
                        throw new Exception("名称规格字段不能为空！");
                    }
                    if (!item.getMomSpecification().contains("_")) {
                        throw new Exception("名称规格字段未包含_,无法拆分名称和规格！");
                    }
                    String[] s = item.getMomSpecification().split("_");
                    detail.getPropertyChanges().put("MomMaterialName", s[0]);
                    detail.getPropertyChanges().put("MomSpecification", s[1]);
                    sapjlLcp.modify(detail);
                    sapjlLcp.save();
                }
            }
            int i = getBqlExecuter().executeBqlStatement(UPDATE_GJGZ_BASE_DATA);
//            return Result.OK(null);
            return Result.OK(String.format("本次接收数据%s条，解析并更新数据%s条", list.size(), i));
        });
    }

    /**
     * 查询分类
     *
     * @return
     */
    @Override
    public Result<?> queryType(KCDataQuery kcDataQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String getTypeSql = getTypeSql(kcDataQuery);
            List<BasicInformationVo> mainDataList = getBqlExecuter().executeSelectStatement(getTypeSql, new BaseConvertToList<BasicInformationVo>() {
            });
            if (!mainDataList.isEmpty()) {
                mainDataList = mainDataList.stream()
                        .sorted((o1, o2) -> {
                            // 获取对象的name属性
                            String s1 = o1.getMOMMATERIALTYPE();
                            String s2 = o2.getMOMMATERIALTYPE();
                            // 判断s1是否是汉字
                            boolean isS1Chinese = Pattern.matches("^[\\u4e00-\\u9fa5].*", s1);
                            // 判断s2是否是汉字
                            boolean isS2Chinese = Pattern.matches("^[\\u4e00-\\u9fa5].*", s2);
                            // 如果s1是汉字，s2不是汉字，s1排前面
                            if (isS1Chinese && !isS2Chinese) {
                                return -1;
                            }
                            // 如果s1不是汉字，s2是汉字，s1排后面
                            if (!isS1Chinese && isS2Chinese) {
                                return 1;
                            }
                            // 如果都是汉字或都是非汉字，按自然顺序排序
                            return s1.compareTo(s2);
                        }).collect(Collectors.toList());
            }
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 查询基础信息
     *
     * @return
     */
    @Override
    public Result<?> queryBasicInformation(BasicInformationQuery basicInformationQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String getBasicInformationSql = getBasicInformationSql(basicInformationQuery);
            String countSql = getBasicInformationCountSql(basicInformationQuery);
            List<BasicInformationVo> mainDataList = getBqlExecuter().executeSelectStatement(getBasicInformationSql, new BaseConvertToList<BasicInformationVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            return Result.OK(mainDataList, "查询成功", o == null ? 0 : Integer.parseInt(o.toString()));
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getBasicInformationCountSql(BasicInformationQuery basicInformationQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT COUNT(1) COUNT " +
                " FROM DGMOMPTDGMOMGLSYMGJGZJCXXB " +
                " WHERE MOMDATASTATE = 0 ");
        if (basicInformationQuery.getMomMaterialCode() != null && !"".equals(basicInformationQuery.getMomMaterialCode())) {
            sb.append(" AND MOMMATERIALCODE LIKE '%" + basicInformationQuery.getMomMaterialCode() + "%' ");
        }
        if (basicInformationQuery.getMomMaterialName() != null && !"".equals(basicInformationQuery.getMomMaterialName())) {
            sb.append(" AND MOMMATERIALNAME LIKE '%" + basicInformationQuery.getMomMaterialName() + "%' ");
        }
        if (basicInformationQuery.getMomMaterialType() != null && !"".equals(basicInformationQuery.getMomMaterialType())) {
            sb.append(" AND MOMMATERIALTYPE LIKE '%" + basicInformationQuery.getMomType() + "%' ");
        }
        if (basicInformationQuery.getMomModelNumber() != null && !"".equals(basicInformationQuery.getMomModelNumber())) {
            sb.append(" AND (MOMMODELNUMBER LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' OR " +
                    " MOMMATERIALCODE LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' OR  " +
                    " MOMMATERIALNAME LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' OR " +
                    " MOMMATERIALTYPE LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' OR " +
                    " MOMSPECIFICATION LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' ) ");
        }
        if (basicInformationQuery.getMomSpecification() != null && !"".equals(basicInformationQuery.getMomSpecification())) {
            sb.append(" AND MOMSPECIFICATION LIKE '%" + basicInformationQuery.getMomSpecification() + "%' ");
        }
        if (basicInformationQuery.getMomTypeNew() != null && !"".equals(basicInformationQuery.getMomTypeNew())) {
            sb.append(" AND MOMTYPENEW = '" + basicInformationQuery.getMomTypeNew() + "' ");
        }
        if (basicInformationQuery.getMomType() != null && !"".equals(basicInformationQuery.getMomType())) {
            sb.append(" AND MOMTYPE LIKE '%" + basicInformationQuery.getMomType() + "%' ");
        }
        if (basicInformationQuery.getMomUnit() != null && !"".equals(basicInformationQuery.getMomUnit())) {
            sb.append(" AND MOMUNIT LIKE '%" + basicInformationQuery.getMomUnit() + "%' ");
        }
        return sb.toString();
    }

    /**
     * 保存入库信息  103和106通用逻辑
     * 1.写入工具工装主表，明细表  -----根据车间区分数据
     * 2.每条明细根据货位id，工具id，车间id查询是否有入库库存记录
     * 有：直接加库存
     * 没有： 新增一条库存数据
     * app端更换还回申请生成借用还回记录
     *
     * @param basicInformationDto
     * @return
     */
    @Override
    public Result<?> saveRKData(BasicInformationDto basicInformationDto) {
        if (basicInformationDto == null) {
            return Result.error("对象不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp gjgzcrkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
            IStandardLcp gjgzcrkmxLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
            IStandardLcp gjgzkcbLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
            IStandardLcp jyhhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
            String userName = CAFContext.current.getCurrentSession().getUserName();
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            // 创建主数据
            IEntityData mainData = gjgzcrkLcp.retrieveDefault();
            String code = generateCode(EntityIdEnum.GJGZCRKMETAID.getMetaId(), GJGZ_CODE_FIELD, mainData, GJGZ_RK_DEFAULT_ENCODING_RULE);
            ModifyChangeDetail mainChange = createMainChange(mainData, userName, basicInformationDto, code, "0");
            gjgzcrkLcp.modify(mainChange);
            gjgzcrkLcp.save();
            // 处理子数据
            processChildData(gjgzcrkmxLcp, gjgzkcbLcp, jyhhLcp, mainData, userName, basicInformationDto);
            gjgzcrkmxLcp.save();
            gjgzkcbLcp.save();
            return Result.OK("操作成功！");
        });
    }

    // 创建主变更详情的方法
    private ModifyChangeDetail createMainChange(IEntityData mainData, String userName, BasicInformationDto dto, String code, String flag) {
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
        Map<String, Object> changes = mainChange.getPropertyChanges();
        Map<String, Object> propertyMap = new HashMap<String, Object>() {{
            put("MomApplicant", userName);
            put("MomDocumentStatus", "0");
            put("MomDocumentTime", new Date());
            put("MomDocumentType", flag);
            put("MomType", flag.equals("1") ? null : dto.getMomTypeNew());
            put("MomHandledBy", userName);
            put(GJGZ_CODE_FIELD, code);
            put("MomWareHouseID", dto.getCkID());
            put("MomWorkShopId", dto.getShopId());
            put("MomNotes", dto.getMomNotes());
            put("MomWareHouseName", dto.getCkName());
        }};
        propertyMap.forEach(changes::put);
        return mainChange;
    }

    // 处理子数据的方法
    private void processChildData(IStandardLcp gjgzcrkmxLcp, IStandardLcp gjgzkcbLcp, IStandardLcp jyhhLcp,
                                  IEntityData mainData, String userName, BasicInformationDto dto) {
        dto.getChildList().forEach(data -> {
            IEntityData childData = gjgzcrkmxLcp.retrieveDefault();
            ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
            Map<String, Object> childChanges = childChange.getPropertyChanges();
            childChanges.put("ParentID", mainData.getID());
            childChanges.put("MomNumber", data.getMomNumber());
            childChanges.put("MomNotes", data.getMomNotes());
            childChanges.put("MomToolinaId", createAssociation("MomToolinaId", data.getWlID()));
            childChanges.put("MomReservoirAreaId", createAssociation("MomReservoirAreaId", data.getKqID()));
            childChanges.put("MomGoodSalLocationId", createAssociation("MomGoodSalLocationId", data.getHwID()));
            // 处理不同类型的数据
            if (dto.getType() != null) {
                processExchangeData(jyhhLcp, data, dto, childData);
            } else {
                //处理库存
                processInventoryData(gjgzkcbLcp, data, dto, childChange);
            }
            gjgzcrkmxLcp.modify(childChange);
        });
    }

    private AssociationInfo createAssociation(String key, Object value) {
        AssociationInfo association = new AssociationInfo();
        association.setValue(key, value);
        return association;
    }

    // app生成借用还回申请
    private void processExchangeData(IStandardLcp jyhhLcp, BasicInformationChildDto data,
                                     BasicInformationDto dto, IEntityData childData) {
        IEntityData ghData = jyhhLcp.retrieveDefault();
        ModifyChangeDetail ghChange = new ModifyChangeDetail(ghData.getID());
        Map<String, Object> ghChanges = ghChange.getPropertyChanges();
        ghChanges.put("ParentID", data.getChildId());
        ghChanges.put("MomReplaceReturnState", "0".equals(dto.getType()) ? "0" : "1");
        ghChanges.put("MomReplacementTime", new Date());
        ghChanges.put("MomGJKCIdGH", data.getKcId());
        ghChanges.put("MomReplacement", data.getMomReplacement());
        ghChanges.put("MomReplaceReason", data.getReplaceReason());
        ghChanges.put("MomNumber", data.getMomNumber());
        ghChanges.put("MomIsReturn", "0");
        ghChanges.put("MomIsScrapped", "0");
        ghChanges.put("MomWorkShopId", dto.getShopId());
        ghChanges.put("MomToolinaId", createAssociation("MomToolinaId", data.getWlID()));
        ghChanges.put("MomReservoirAreaId", createAssociation("MomReservoirAreaId", data.getKqID()));
        ghChanges.put("MomGoodSalLocationId", createAssociation("MomGoodSalLocationId", data.getHwID()));
        jyhhLcp.modify(ghChange);
        jyhhLcp.save();
    }

    // 处理库存数据的方法
    private void processInventoryData(IStandardLcp gjgzkcbLcp, BasicInformationChildDto data,
                                      BasicInformationDto dto, ModifyChangeDetail childChange) {
        String queryKCDataSql = queryKCDataSql(data, dto.getCkID(), dto.getShopId());
/*        IDbParameter ckIdParam = getBqlExecuter().makeInParam("MOMWAREHOUSEID", dto.getCkID());
        IDbParameter kqIdParam = getBqlExecuter().makeInParam("MOMRESERVOIRAREAID", data.getKqID());
        IDbParameter wlIdParam = getBqlExecuter().makeInParam("MOMTOOLINAID", data.getWlID());
        IDbParameter shopIdParam = getBqlExecuter().makeInParam("MomWorkShopId", dto.getShopId());
        List<KCDataInfoVo> kcDataList = getBqlExecuter().executeSelectStatement(queryKCDataSql, new BaseConvertToList<KCDataInfoVo>() {
        },new IDbParameter[]{ckIdParam, kqIdParam,wlIdParam,shopIdParam});*/
        List<KCDataInfoVo> kcDataList = getBqlExecuter().executeSelectStatement(queryKCDataSql, new BaseConvertToList<KCDataInfoVo>() {
        });
        if (kcDataList.isEmpty()) {
            // 新增库存信息
            IEntityData kcData = gjgzkcbLcp.retrieveDefault();
            ModifyChangeDetail kcChange = new ModifyChangeDetail(kcData.getID());
            Map<String, Object> kcChanges = kcChange.getPropertyChanges();
            kcChanges.put("MomPhysicalInventory", data.getMomNumber());
            kcChanges.put("MomWorkShopId", dto.getShopId());
            kcChanges.put("MomReservoirAreaId", createAssociation("MomReservoirAreaId", data.getKqID()));
            kcChanges.put("MomWareHouseId", createAssociation("MomWareHouseId", dto.getCkID()));
            kcChanges.put("MomGoodSalLocationId", createAssociation("MomGoodSalLocationId", data.getHwID()));
            kcChanges.put("MomToolinaId", createAssociation("MomToolinaId", data.getWlID()));
            childChange.getPropertyChanges().put("MomGJKCId",
                    createAssociation("MomGJKCId", kcData.getID()));
            gjgzkcbLcp.modify(kcChange);
        } else {
            // 更新现有库存
            KCDataInfoVo kcData = kcDataList.get(0);
            ModifyChangeDetail kcChange = new ModifyChangeDetail(kcData.getID());
            kcChange.getPropertyChanges().put("MomPhysicalInventory", kcData.getMOMPHYSICALINVENTORY().add(data.getMomNumber()));
            gjgzkcbLcp.modify(kcChange);
            childChange.getPropertyChanges().put("MomGJKCId", createAssociation("MomGJKCId", kcData.getID()));
        }
    }


    private String checkStatusSql(String childId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT count(1) COUNT " +
                " FROM DGMOMPTDGMOMGLSYMGJGZJYHHB " +
                " WHERE MOMREPLACERETURNSTATE IN ('1', '2') AND InOrOutStatus not in('1','2') " +
                "  AND PARENTID = '" + childId + "' " +
                " UNION ALL " +
                " (SELECT count(1) COUNT " +
                " FROM DGMOMPTDGMOMGLSYMGJGZJYHHB " +
                " WHERE PARENTID = '" + childId + "' AND InOrOutStatus not in('1','2') " +
                "    ) ");
        return sb.toString();
    }


    /**
     * 09b7cb66-7d35-4648-9276-c5a4202f6faa 入库编码
     * eca38800-a436-486e-a8a6-28c7ff7abbc6 出库编码
     *
     * @param metaId
     * @param beFieldLabel
     * @param mainData
     * @param s
     * @return
     */
    private String generateCode(String metaId, String beFieldLabel, IEntityData mainData, String s) {
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        return codeRuleBEAssignService.generate(metaId, beFieldLabel, mainData, s);
    }

    /**
     * 查询库存列表数据
     *
     * @param kcDataQuery
     * @return
     */
    @Override
    public Result<?> getKCDataList(KCDataQuery kcDataQuery) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String getKCListSql = getKCListSql(kcDataQuery);
            String getKCListCountSql = getKCListCountSql(kcDataQuery);
            List<KCDataVo> mainDataList = getBqlExecuter().executeSelectStatement(getKCListSql, new BaseConvertToList<KCDataVo>() {
            });
            Object o = getBqlExecuter().executeScalar(getKCListCountSql);
            return Result.OK(mainDataList, "查询成功", o == null ? 0 : Integer.parseInt(o.toString()));
        });
    }

    /**
     * 查询入库记录
     *
     * @param toolId
     * @return
     */
    @Override
    public Result<?> getRKRecords(String toolId) {
        return SessionUtils.executeMethod(() -> {
            String sql = getRKRecordsSql(toolId);
            List<RKRecordsVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<RKRecordsVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        });
    }

    @Override
    public Result<?> getCKRecords(String toolId) {
        return SessionUtils.executeMethod(() -> {
            String sql = getCKRecordsSql(toolId);
            List<RKRecordsVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<RKRecordsVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        });
    }

    private String getCKRecordsSql(String toolId) {
        return "select g.MOMNUMBER momCodeNumber,\n" +
                "       c.MOMWAREHOUSENAME,\n" +
                "       g.MomDocumentType,\n" +
                "       TO_CHAR(g.MomDocumentTime, 'YYYY-MM-DD HH24:MI:SS') MomDocumentTime,\n" +
                "       j.MomMaterialCode,\n" +
                "       j.MomMaterialName,\n" +
                "       j.MomMaterialType,\n" +
                "       j.MomModelNumber,\n" +
                "       j.MomSpecification,\n" +
                "       j.MOMUNIT,\n" +
                "       j.MomType,\n" +
                "       m.MomNumber,\n" +
                "       m.MOMNOTES,\n" +
                "       mx.MOMUNIQUENUMBER, \n" +
                "       m.ID \n" +
                "from DGMOMPTDGMOMGLSYMGJGZCRKB g\n" +
                "         left join DGMOMPTDGMOMGLSYMGJGZCRKMXB m on g.ID = m.PARENTID\n" +
                "         left join DGMOMPTDGMOMGLLJJCKGLCKXX c on c.ID = g.MOMWAREHOUSEID\n" +
                "         left join DGMOMPTDGMOMGLSYMGJGZJCXXB j on j.ID = m.MomToolinaId\n" +
                "         left join DGMOMPTDGMOMGLSYMGJGZKCMXB mx on mx.ID = m.MomGJKCMXId\n" +
                "where g.MOMDATASTATE = 0\n" +
                "  and m.MOMDATASTATE = 0\n" +
                "  and g.MomDocumentType = '1'\n" +
                "  and m.MomToolinaId = '" + toolId + "'";
    }

    private String getRKRecordsSql(String toolId) {
        return "select g.MOMNUMBER momCodeNumber,\n" +
                "       c.MOMWAREHOUSENAME,\n" +
                "       g.MomDocumentType,\n" +
                "       TO_CHAR(g.MomDocumentTime, 'YYYY-MM-DD HH24:MI:SS') MomDocumentTime,\n" +
                "       j.MomMaterialCode,\n" +
                "       j.MomMaterialName,\n" +
                "       j.MomMaterialType,\n" +
                "       j.MomModelNumber,\n" +
                "       j.MomSpecification,\n" +
                "       j.MOMUNIT,\n" +
                "       j.MomType,\n" +
                "       m.MomNumber,\n" +
                "       m.MOMNOTES,\n" +
                "       mx.MOMUNIQUENUMBER, \n" +
                "       m.ID \n" +
                "from DGMOMPTDGMOMGLSYMGJGZCRKB g\n" +
                "         left join DGMOMPTDGMOMGLSYMGJGZCRKMXB m on g.ID = m.PARENTID\n" +
                "         left join DGMOMPTDGMOMGLLJJCKGLCKXX c on c.ID = g.MOMWAREHOUSEID\n" +
                "         left join DGMOMPTDGMOMGLSYMGJGZJCXXB j on j.ID = m.MomToolinaId\n" +
                "         left join DGMOMPTDGMOMGLSYMGJGZKCMXB mx on mx.ID = m.MomGJKCMXId\n" +
                "where g.MOMDATASTATE = 0\n" +
                "  and m.MOMDATASTATE = 0\n" +
                "  and g.MomDocumentType = '0'\n" +
                "  and m.MomToolinaId = '" + toolId + "'";
    }

    /**
     * 保存出库信息
     * 多车间通用出库逻辑
     *
     * @param basicInformationDto
     * @return
     */
    @Override
    public Result<?> saveCKData(BasicInformationDto basicInformationDto) {
        if (basicInformationDto == null) {
            return Result.error("出库对象不能为空！");
        }
        // 获取所有涉及的库存ID，用于分布式锁
        List<String> kcIds = basicInformationDto.getChildList().stream()
                .map(BasicInformationChildDto::getKcId)
                .filter(id -> id != null && !id.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        // 获取分布式锁
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }
        try {
            return SessionUtils.executeMethodWithSW(() -> {
                IStandardLcp gjgzcrkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
                IStandardLcp gjgzcrkmxLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
                IStandardLcp gjgzkcbLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
                String userName = CAFContext.current.getCurrentSession().getUserName();
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                // 创建主数据
                IEntityData mainData = gjgzcrkLcp.retrieveDefault();
                String ckCode = generateCode(EntityIdEnum.GJGZCRKMETAID.getMetaId(), GJGZ_CODE_FIELD, mainData, GJGZ_CK_DEFAULT_ENCODING_RULE);
                ModifyChangeDetail mainChange = createMainChange(mainData, userName, basicInformationDto, ckCode, "1");
                gjgzcrkLcp.modify(mainChange);
                gjgzcrkLcp.save();
                for (BasicInformationChildDto data : basicInformationDto.getChildList()) {
                    //处理出库子表数据
                    processCKChildData(gjgzcrkmxLcp, mainData.getID(), data);
                    Object o = getBqlExecuter().executeScalar(String.format(queryKC, data.getKcId()));
                    if (o == null) {
                        throw new Exception("未找到库存信息，请核对库存ID：" + data.getKcId());
                    }
                    BigDecimal currentInventory = new BigDecimal(o.toString());
                    BigDecimal subtractResult = currentInventory.subtract(data.getMomNumber());
                    if (subtractResult.compareTo(BigDecimal.ZERO) < 0) {
                        throw new Exception("库存不足，请核对！");
                    }
                    ModifyChangeDetail kcChange = new ModifyChangeDetail(data.getKcId());
                    kcChange.getPropertyChanges().put("MomPhysicalInventory", subtractResult);
                    gjgzkcbLcp.modify(kcChange);
                    gjgzkcbLcp.save();
                }
                gjgzkcbLcp.save();
                return Result.OK("出库成功！");
            });
        } finally {
            // 释放分布式锁
            DistributedLockUtil.releaseLockBatch(lockInfos);
        }
    }

    //处理出库子表数据
    private void processCKChildData(IStandardLcp gjgzcrkmxLcp, String id, BasicInformationChildDto data) {
        IEntityData childData = gjgzcrkmxLcp.retrieveDefault();
        ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
        Map<String, Object> changes = childChange.getPropertyChanges();
        Map<String, Object> allProperties = new HashMap<String, Object>() {{
            put("ParentID", id);
            put("MomToolinaId", createAssociation("MomToolinaId", data.getWlID()));
            put("MomReservoirAreaId", createAssociation("MomReservoirAreaId", data.getKqID()));
            put("MomGoodSalLocationId", createAssociation("MomGoodSalLocationId", data.getHwID()));
            put("MomGJKCId", createAssociation("MomGJKCId", data.getKcId()));
            put("MomApplicant", data.getMomApplicant());
            put("MomAssignmentGroup", data.getTeamGroup());
            put("MomNumber", data.getMomNumber());
            put("MomNotes", data.getMomNotes());
            put("MomBorrowingStatus", data.getMomBorrowingStatus());
        }};
        allProperties.forEach(changes::put);
        gjgzcrkmxLcp.modify(childChange);
        gjgzcrkmxLcp.save();
    }

    /**
     * 查询货位库区信息
     *
     * @param ckId
     * @return
     */
    @Override
    public Result<?> getHwAndKqInfo(String ckId) {
        return SessionUtils.executeMethod(() -> {
            String sql = "  SELECT ID HWID ,MOMGOODSALLOCATION,MOMRESERVOIRAREAMESSAGE KQID " +
                    "FROM DGMOMPTDGMOMGLLJJCKGLHWXX WHERE MOMDATASTATE = 0 AND MOMWAREHOUSENAME = '" + ckId + "' ";
            List<HwAndKqInfoVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<HwAndKqInfoVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        });
    }

    /**
     * 更换----根据工具ID，查询库区货位
     *
     * @param toolId
     * @param kqId
     * @return
     */
    @Override
    public Result<?> getKCKQHWInfo(String toolId, String kqId) {
        return SessionUtils.executeMethod(() -> {
            String sql = getKCKQHWInfoSql(toolId, kqId);
            List<KCKQHWInfoVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<KCKQHWInfoVo>() {
            });
            if (kqId != null && !"".equals(kqId) && !kqId.equals("1")) {
                mainDataList = mainDataList.stream().filter(o -> o != null && o.getKQID() != null)
                        .filter(distinctPredicate(KCKQHWInfoVo::getKQID)).collect(Collectors.toList());
            }
            return Result.OK(mainDataList, "查询成功");
        });
    }

    public <K, T> Predicate<K> distinctPredicate(Function<K, T> function) {
        ConcurrentHashMap<T, Boolean> map = new ConcurrentHashMap<>();
        return t -> null == map.putIfAbsent(function.apply(t), true);
    }

    private String getKCKQHWInfoSql(String toolId, String kqId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT k.ID KCID, " +
                "       q.ID KQID, " +
                "       q.MOMRESERVOIRAREANAME, " +
                "       h.ID HWID, " +
                "       h.MOMGOODSALLOCATION," +
                "       k.MOMPHYSICALINVENTORY " +
                " FROM DGMOMPTDGMOMGLSYMGJGZKCB k " +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON q.ID = k.MOMRESERVOIRAREAID " +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX h ON h.ID = k.MOMGOODSALLOCATIONID " +
                " WHERE k.MOMDATASTATE = 0 " +
//                "  AND k.MOMPHYSICALINVENTORY > 0 " +
                "  AND k.MOMTOOLINAID = '" + toolId + "' ");
        if (kqId != null && !"".equals(kqId) && !kqId.equals("1")) {
            sb.append(" AND k.MOMRESERVOIRAREAID = '" + kqId + "' ");
        }
        return sb.toString();
    }

    /**
     * 获取编码
     *
     * @param getCodeNumberQuery
     * @return
     */
    @Override
    public Result<?> getCodeNumber(GetCodeNumberQuery getCodeNumberQuery) {
        return SessionUtils.executeMethod(() -> {
            IStandardLcp Lcp = LcpUtil.getLcpByMetaId(getCodeNumberQuery.getBeID());
            CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
            IEntityData data = Lcp.retrieveDefault();
            String momCode = codeRuleBEAssignService.generate(getCodeNumberQuery.getBeID(), getCodeNumberQuery.getBeFieldLabel(), data, getCodeNumberQuery.getDefaultCodeRuleId());
            Map<String, String> map = new HashMap<>();
            map.put("momCode", momCode);
            return Result.OK(map, "获取编码成功");
        });
    }

    /**
     * 待出库信息   app申领
     *
     * @param basicInformationDto
     * @return
     */
    @Override
    public Result<?> saveDCKDataApp(BasicInformationDto basicInformationDto) {
        if (basicInformationDto == null) {
            return Result.error("入库对象不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            IStandardLcp gjgzcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
            IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
            IStandardLcp kcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
            String userName = CAFContext.current.getCurrentSession().getUserName();
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            IEntityData mainData = gjgzcrkLcp.retrieveDefault();
            String ckCode = basicInformationDto.getCodeNumber();
            if (basicInformationDto.getCodeNumber() == null || "".equals(basicInformationDto.getCodeNumber())) {
                ckCode = generateCode(EntityIdEnum.GJGZCRKMETAID.getMetaId(), GJGZ_CODE_FIELD, mainData, GJGZ_CK_DEFAULT_ENCODING_RULE);
            }
            ModifyChangeDetail mainChange = createMainChange(mainData, userName, basicInformationDto, ckCode, "2");
            mainChange.getPropertyChanges().put("MomDocumentStatus", "1");
            gjgzcrkLcp.modify(mainChange);
            gjgzcrkLcp.save();
            for (BasicInformationChildDto data : basicInformationDto.getChildList()) {
                IEntityData kcData = kcLcp.retrieve(data.getKcId()).getData();
                Object momPhysicalInventory = kcData.getValue("MomPhysicalInventory");
                if ("0".equals(momPhysicalInventory)) {
                    throw new Exception("库存为0，不能做申领操作！");
                }
                IEntityData childData = gjgzcrkmxLcp.retrieveDefault();
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                childChange.getPropertyChanges().put("ParentID", mainData.getID());
                AssociationInfo wlAss = new AssociationInfo();
                wlAss.setValue("MomToolinaId", data.getWlID());
                childChange.getPropertyChanges().put("MomToolinaId", wlAss);
                AssociationInfo kqAss = new AssociationInfo();
                kqAss.setValue("MomReservoirAreaId", data.getKqID());
                childChange.getPropertyChanges().put("MomReservoirAreaId", kqAss);
                AssociationInfo hwAss = new AssociationInfo();
                hwAss.setValue("MomGoodSalLocationId", data.getHwID());
                childChange.getPropertyChanges().put("MomGoodSalLocationId", hwAss);
                childChange.getPropertyChanges().put("MomNumber", data.getMomNumber());
                childChange.getPropertyChanges().put("MomReturnTime", data.getMomReturnTime() == null || "".equals(data.getMomReturnTime()) ? null : format.parse(data.getMomReturnTime()));
                childChange.getPropertyChanges().put("MomApplicationReason", basicInformationDto.getMomNotes());
                if (data.getMomApplicant() == null || "".equals(data.getMomApplicant())) {
                    throw new Exception("申请人不能为空！");
                }
                childChange.getPropertyChanges().put("MomApplicant", data.getMomApplicant());
                childChange.getPropertyChanges().put("MomAssignmentGroup", data.getTeamGroup() == null ? basicInformationDto.getTeamGroup() : data.getTeamGroup());
                childChange.getPropertyChanges().put("MomNotes", data.getMomNotes());
                childChange.getPropertyChanges().put("MomBorrowingStatus", data.getMomBorrowingStatus());
                AssociationInfo kcAss = new AssociationInfo();
                kcAss.setValue("MomGJKCId", data.getKcId());
                childChange.getPropertyChanges().put("MomGJKCId", kcAss);
                gjgzcrkmxLcp.modify(childChange);
            }
            gjgzcrkmxLcp.save();
            CompletableFuture.runAsync(() -> {
                SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX("1", String.format(FORMAT_TEXT_MSG_ZFDY, userName, "工具工装申领", "工具工装申领"), null);
            });
            return Result.OK("申领成功！");
        });
    }

    private List<String> userListToPhoneList(List<String> userIds) {
        List<String> list = new ArrayList<>();
        for (String userId : userIds) {
            UserExtend user = userManager.getExtendByUserId(userId);
            list.add(user.getMobilePhone());
        }
        return list;
    }

    /**
     * 查询申领列表
     *
     * @param applicationQuery
     * @return
     */
    @Override
    public Result<?> getApplicationList(ApplicationQuery applicationQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);

        try {
            String sql = getApplicationListSql(applicationQuery);
            String countSql = getApplicationListCountSql(applicationQuery);
            Object o = getBqlExecuter().executeScalar(countSql);
            List<ApplicationListVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ApplicationListVo>() {
            });
            return Result.OK(mainDataList, "查询成功", o == null ? 0 : Integer.parseInt(o.toString()));
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 删除申领数据
     *
     * @param childIds
     * @return
     */
    @Override
    public Result<?> deleteApplicationData(List<String> childIds) {
        if (CollectionUtils.isEmpty(childIds)) {
            return Result.error("请选择数据再操作！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (String childId : childIds) {
                ModifyChangeDetail detail = new ModifyChangeDetail(childId);
                detail.getPropertyChanges().put("MomDataState", true);
                gjgzcrkmxLcp.modify(detail);
                gjgzcrkmxLcp.save();
            }
            tran.commit();
            return Result.OK("删除成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("删除失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 工具发放
     *
     * @param toolDistributionDtoList
     * @return
     */
    @Override
    public Result<?> toolDistribution(List<ToolDistributionDto> toolDistributionDtoList) {
        if (toolDistributionDtoList == null || toolDistributionDtoList.isEmpty()) {
            return Result.error("下发对象不能为空！");
        }
        List<String> kcIds = toolDistributionDtoList.stream()
                .map(ToolDistributionDto::getKcId)
                .filter(StringUtils::isNotBlank)
                .distinct()
                .collect(Collectors.toList());
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，请稍后重试！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gjgzcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
        IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (ToolDistributionDto data : toolDistributionDtoList) {
                BigDecimal momNumber = data.getMomNumber();
                if (momNumber == null || momNumber.compareTo(BigDecimal.ZERO) <= 0) {
                    throw new RuntimeException("发放数量必须大于0！");
                }
                // ====== 1. 校验申请数量 ======
                String sql = "SELECT MOMNUMBER, MOMDISTRIBUTIONNUMBER " +
                        "FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB WHERE ID = '" + data.getMxId() + "'";
                DynamicResultRow row = getBqlExecuter().executeSelectStatement(sql).get(0);
                BigDecimal applyNumber = row.get("MOMNUMBER") == null ? BigDecimal.ZERO : new BigDecimal(row.get("MOMNUMBER").toString());
                BigDecimal distributed = row.get("MOMDISTRIBUTIONNUMBER") == null ? BigDecimal.ZERO : new BigDecimal(row.get("MOMDISTRIBUTIONNUMBER").toString());
                BigDecimal newTotal = distributed.add(momNumber);
                if (newTotal.compareTo(applyNumber) > 0) {
                    throw new RuntimeException("发放数量超过申请数量！");
                }
                // ====== 2. 扣减库存 ======
                String updateStockSql =
                        "UPDATE DGMOMPTDGMOMGLSYMGJGZKCB " +
                                "SET MOMPHYSICALINVENTORY = MOMPHYSICALINVENTORY - " + momNumber + " " +
                                "WHERE ID = '" + data.getKcId() + "' " +
                                "AND MOMPHYSICALINVENTORY >= " + momNumber;
                int rows = getBqlExecuter().executeBqlStatement(updateStockSql);
                if (rows == 0) {
                    throw new RuntimeException("库存不足或已被其他人占用！");
                }
                // ====== 3. 更新明细 ======
                ModifyChangeDetail childChange = new ModifyChangeDetail(data.getMxId());
                if (newTotal.compareTo(applyNumber) == 0) {
                    childChange.getPropertyChanges().put("MomDistributionStatus", "2");
                } else {
                    childChange.getPropertyChanges().put("MomDistributionStatus", "1");
                }
                childChange.getPropertyChanges().put("MomDistributionNumber", newTotal);
                if (StringUtils.isNotBlank(data.getMomBorrowingStatus())) {
                    childChange.getPropertyChanges().put("MomBorrowingStatus", data.getMomBorrowingStatus());
                }
                gjgzcrkmxLcp.modify(childChange);
                gjgzcrkmxLcp.save();
                // ====== 4. 更新主表状态 ======
                String queryStatusSql = queryStatus(data.getMainId());
                List<DynamicResultRow> result = getBqlExecuter().executeSelectStatement(queryStatusSql);
                if (result != null && result.size() >= 2) {
                    Integer total = Integer.valueOf(result.get(0).get("total").toString());
                    Integer finished = Integer.valueOf(result.get(1).get("total").toString());
                    if (total.equals(finished)) {
                        ModifyChangeDetail mainChange = new ModifyChangeDetail(data.getMainId());
                        mainChange.getPropertyChanges().put("MomDocumentStatus", "0".equals(data.getMomTypeNew()) ? "2" : "0");
                        gjgzcrkLcp.modify(mainChange);
                        gjgzcrkLcp.save();
                    }
                } else {
                    throw new RuntimeException("查询主表状态失败！");
                }
            }
            tran.commit();
            return Result.OK("发放成功！");
        } catch (Exception e) {
            tran.rollback();
            logger.error("工具发放失败：" + JSON.toJSONString(toolDistributionDtoList), e);
            return Result.error(e.getMessage());
        } finally {
            DistributedLockUtil.releaseLockBatch(lockInfos);
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }
 /*   @Override
    public Result<?> toolDistribution(List<ToolDistributionDto> toolDistributionDtoList) {
        if (toolDistributionDtoList == null || toolDistributionDtoList.isEmpty()) {
            return Result.error("下发对象不能为空！");
        }

        // 收集库存ID
        List<String> kcIds = toolDistributionDtoList.stream()
                .map(ToolDistributionDto::getKcId)
                .filter(StringUtils::isNotBlank)
                .distinct()
                .collect(Collectors.toList());

        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }

        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gjgzcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
        IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
        IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);

            for (ToolDistributionDto data : toolDistributionDtoList) {
                BigDecimal momNumber = data.getMomNumber();
                if (momNumber == null || momNumber.compareTo(BigDecimal.ZERO) <= 0) {
                    throw new RuntimeException("发放数量必须大于0！");
                }

                // ====== 1. 查询库存并校验 ======
                String queryPhysicalInventorySql = "SELECT MOMPHYSICALINVENTORY FROM DGMOMPTDGMOMGLSYMGJGZKCB WHERE ID = '" + data.getKcId() + "'";
                Object kc = getBqlExecuter().executeScalar(queryPhysicalInventorySql);
                BigDecimal inventory = kc == null ? BigDecimal.ZERO : new BigDecimal(kc.toString());
                if (inventory.compareTo(momNumber) < 0) {
                    throw new RuntimeException("库存不足，当前库存：" + inventory + "，发放数量：" + momNumber);
                }
                // ====== 2. 查询已发放数量 ======
                String sql = "SELECT MOMDISTRIBUTIONNUMBER FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB WHERE ID = '" + data.getMxId() + "'";
                Object o = getBqlExecuter().executeScalar(sql);
                BigDecimal momDistributionNumber = o == null ? BigDecimal.ZERO : new BigDecimal(o.toString());
                BigDecimal add = momNumber.add(momDistributionNumber);
                // ====== 3. 更新明细 ======
                ModifyChangeDetail childChange = new ModifyChangeDetail(data.getMxId());
                if (add.compareTo(data.getApplyNumber()) >= 0) {
                    childChange.getPropertyChanges().put("MomDistributionStatus", "2");
                } else {
                    childChange.getPropertyChanges().put("MomDistributionStatus", "1");
                }
                childChange.getPropertyChanges().put("MomDistributionNumber", add);
                if (StringUtils.isNotBlank(data.getMomBorrowingStatus())) {
                    childChange.getPropertyChanges().put("MomBorrowingStatus", data.getMomBorrowingStatus());
                }
                gjgzcrkmxLcp.modify(childChange);
                gjgzcrkmxLcp.save();
                // ====== 4. 判断主表状态 ======
                String queryStatusSql = queryStatus(data.getMainId());
                List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(queryStatusSql);
                if (dynamicResultRows != null && dynamicResultRows.size() >= 2) {
                    Integer total = Integer.valueOf(dynamicResultRows.get(0).get("total").toString());
                    Integer result = Integer.valueOf(dynamicResultRows.get(1).get("total").toString());
                    if (total.equals(result)) {
                        ModifyChangeDetail mainChange = new ModifyChangeDetail(data.getMainId());
                        mainChange.getPropertyChanges().put("MomDocumentStatus",
                                "0".equals(data.getMomTypeNew()) ? "2" : "0");
                        gjgzcrkLcp.modify(mainChange);
                        gjgzcrkLcp.save();
                    }
                } else {
                    throw new RuntimeException("查询子表发放状态失败，返回数据异常！");
                }

                // ====== 5. 扣减库存 ======
                ModifyChangeDetail bbChange = new ModifyChangeDetail(data.getKcId());
                bbChange.getPropertyChanges().put("MomPhysicalInventory", inventory.subtract(momNumber));
                gjgzkcbLcp.modify(bbChange);
                gjgzkcbLcp.save();
            }

            tran.commit();
            return Result.OK("申领成功！");
        } catch (Exception e) {
            tran.rollback();
            logger.error("工具发放失败，参数：" + JSON.toJSONString(toolDistributionDtoList), e);
            return Result.error(e.getMessage()); // 返回真实错误原因
        } finally {
            DistributedLockUtil.releaseLockBatch(lockInfos);
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }*/


    /**
     * 借用还回列表
     *
     * @param applicationQuery
     * @return
     */
    @Override
    public Result<?> getJYHHList(ApplicationQuery applicationQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getJYHHListSql(applicationQuery);
            String countSql = getJYHHListCountSql(applicationQuery);
            Object o = getBqlExecuter().executeScalar(countSql);
            List<JYHHListVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<JYHHListVo>() {
            });
            return Result.OK(mainDataList, "查询成功", o == null ? 0 : Integer.parseInt(o.toString()));
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

/**
 * 更换
 *
 * @param replaceDtoList
 * @return
 */
    /*@Override
    public Result<?> replace(List<ReplaceDto> replaceDtoList) {
        if (replaceDtoList.size() == 0) {
            return Result.error("更换对象不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
        IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
        IStandardLcp jyhhLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (ReplaceDto replaceDto : replaceDtoList) {
                String childId = replaceDto.getChildId();
                String newToolId = replaceDto.getNewToolId();
                ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
                childChange.getPropertyChanges().put("MomReplaceReturnState", "0");
                gjgzcrkmxLcp.modify(childChange);
                gjgzcrkmxLcp.save();
                IEntityData ghData = jyhhLcp.retrieveDefault();
                ModifyChangeDetail ghChange = new ModifyChangeDetail(ghData.getID());
                ghChange.getPropertyChanges().put("ParentID", childId);
                ghChange.getPropertyChanges().put("MomReplaceReturnState", "0");
                AssociationInfo toolAss = new AssociationInfo();
                toolAss.setValue("MomToolinaId", newToolId);
                ghChange.getPropertyChanges().put("MomToolinaId", toolAss);
                ghChange.getPropertyChanges().put("MomReplacementTime", new Date());
                ghChange.getPropertyChanges().put("MomReplacement", replaceDto.getMomReplacement());
                ghChange.getPropertyChanges().put("MomReplaceReason", replaceDto.getReplaceReason());
                ghChange.getPropertyChanges().put("MomReturnTime", format.parse(replaceDto.getMomReturnTime()));
                ghChange.getPropertyChanges().put("MomNumber", replaceDto.getNumber());
                AssociationInfo kqAss = new AssociationInfo();
                kqAss.setValue("MomReservoirAreaId", replaceDto.getKqId());
                ghChange.getPropertyChanges().put("MomReservoirAreaId", kqAss);
                AssociationInfo hwAss = new AssociationInfo();
                hwAss.setValue("MomGoodSalLocationId", replaceDto.getHwId());
                ghChange.getPropertyChanges().put("MomGoodSalLocationId", hwAss);
                BasicInformationChildDto dto = new BasicInformationChildDto();
                dto.setKqID(replaceDto.getKqId());
                dto.setHwID(replaceDto.getHwId());
                dto.setWlID(replaceDto.getNewToolId());
                String queryKCDataSql = queryKCDataSql(dto, replaceDto.getCkId());
                List<KCDataInfoVo> kcDataList = getBqlExecuter().executeSelectStatement(queryKCDataSql, new BaseConvertToList<KCDataInfoVo>() {
                });
                //新增库存信息
                if (kcDataList.size() == 0) {
                    IEntityData kcData = gjgzkcbLcp.retrieveDefault();
                    ModifyChangeDetail kcChange = new ModifyChangeDetail(kcData.getID());
                    kcChange.getPropertyChanges().put("MomPhysicalInventory", replaceDto.getNumber());
                    kcChange.getPropertyChanges().put("MomReservoirAreaId", kqAss);
                    AssociationInfo ckAss = new AssociationInfo();
                    ckAss.setValue("MomWareHouseId", replaceDto.getCkId());
                    kcChange.getPropertyChanges().put("MomWareHouseId", ckAss);
                    kcChange.getPropertyChanges().put("MomGoodSalLocationId", hwAss);
                    kcChange.getPropertyChanges().put("MomToolinaId", toolAss);
                    gjgzkcbLcp.modify(kcChange);
                    ghChange.getPropertyChanges().put("MomGJKCIdGH", kcData.getID());
                    AssociationInfo kcAss = new AssociationInfo();
                    kcAss.setValue("MomGJKCIdGH", kcData.getID());
                    ghChange.getPropertyChanges().put("MomGJKCIdGH", kcAss);
                    jyhhLcp.modify(ghChange);
                } else {
                    BigDecimal momphysicalinventory = kcDataList.get(0).getMOMPHYSICALINVENTORY();
                    ModifyChangeDetail kcChange = new ModifyChangeDetail(kcDataList.get(0).getID());
                    kcChange.getPropertyChanges().put("MomPhysicalInventory", momphysicalinventory.add(replaceDto.getNumber()));
                    gjgzkcbLcp.modify(kcChange);
                    ghChange.getPropertyChanges().put("MomGJKCIdGH", kcDataList.get(0).getID());
                    jyhhLcp.modify(ghChange);
                }
                jyhhLcp.save();
                gjgzkcbLcp.save();
            }
            tran.commit();
            return Result.OK("更换成功！");
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            return Result.error("更换失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }*/

/**
 * 还回
 *
 * @param replaceDtoList
 * @return
 */
   /* @Override
    public Result<?> toBack(List<ReplaceDto> replaceDtoList) {
        if (replaceDtoList.size() == 0) {
            return Result.error("还回对象不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
        IStandardLcp jyhhLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
        IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (ReplaceDto replaceDto : replaceDtoList) {
                String childId = replaceDto.getChildId();
                String oldKcId = replaceDto.getOldKcId();
                String newKcId = replaceDto.getNewKcId();
                String newToolId = replaceDto.getNewToolId();
                ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
                AssociationInfo ass = new AssociationInfo();
                ass.setValue("MomInformationId", newToolId);
                childChange.getPropertyChanges().put("MomInformationId", ass);
                childChange.getPropertyChanges().put("MomReplaceReturnState", "2");
                childChange.getPropertyChanges().put("MomNotes", replaceDto.getMomNotes());
                gjgzcrkmxLcp.modify(childChange);
                gjgzcrkmxLcp.save();

                IEntityData ghData = jyhhLcp.retrieveDefault();
                ModifyChangeDetail ghChange = new ModifyChangeDetail(ghData.getID());
                ghChange.getPropertyChanges().put("ParentID", childId);
                ghChange.getPropertyChanges().put("MomReplaceReturnState", "1");
                ghChange.getPropertyChanges().put("MomGJKCIdGH", newKcId);
                AssociationInfo toolAss = new AssociationInfo();
                toolAss.setValue("MomToolinaId", newToolId);
                ghChange.getPropertyChanges().put("MomToolinaId", toolAss);
                ghChange.getPropertyChanges().put("MomReplacementTime", new Date());
                ghChange.getPropertyChanges().put("MomReplacement", replaceDto.getMomReplacement());
                ghChange.getPropertyChanges().put("MomReplaceReason", replaceDto.getReplaceReason());
                ghChange.getPropertyChanges().put("MomRealReturnTime", format.parse(replaceDto.getMomReturnTime()));
                ghChange.getPropertyChanges().put("MomNumber", replaceDto.getNumber());
                jyhhLcp.modify(ghChange);
                jyhhLcp.save();

                BigDecimal oldKC = new BigDecimal(gjgzkcbLcp.retrieve(oldKcId).getData().getValue("MomPhysicalInventory").toString());
                BigDecimal newKC = new BigDecimal(gjgzkcbLcp.retrieve(newKcId).getData().getValue("MomPhysicalInventory").toString());
                ModifyChangeDetail oldKcChange = new ModifyChangeDetail(oldKcId);
                oldKcChange.getPropertyChanges().put("MomPhysicalInventory", oldKC.subtract(replaceDto.getNumber()));
                gjgzkcbLcp.modify(oldKcChange);
                ModifyChangeDetail newKcChange = new ModifyChangeDetail(oldKcId);
                newKcChange.getPropertyChanges().put("MomPhysicalInventory", newKC.add(replaceDto.getNumber()));
                gjgzkcbLcp.modify(newKcChange);
                gjgzkcbLcp.save();
            }
            tran.commit();
            return Result.OK("更换成功！");
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            return Result.error("更换失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }*/


    /**
     * 报废
     *
     * @param baoFeiDto
     * @return
     */
    @Override
    public Result<?> baoFei(BaoFeiDto baoFeiDto) {
        if (baoFeiDto == null) {
            return Result.error("对象不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp jyhhLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IEntityData ghData = jyhhLcp.retrieveDefault();
            ModifyChangeDetail ghChange = new ModifyChangeDetail(ghData.getID());
            ghChange.getPropertyChanges().put("ParentID", baoFeiDto.getChildId());
            ghChange.getPropertyChanges().put("MomReplaceReturnState", "2");
            AssociationInfo toolAss = new AssociationInfo();
            toolAss.setValue("MomToolinaId", baoFeiDto.getToolId());
            ghChange.getPropertyChanges().put("MomToolinaId", toolAss);
            ghChange.getPropertyChanges().put("MomReplacementTime", new Date());
            ghChange.getPropertyChanges().put("MomReplacement", userName);
            ghChange.getPropertyChanges().put("MomReplaceReason", baoFeiDto.getReason());
            ghChange.getPropertyChanges().put("MomNumber", baoFeiDto.getNumber());
            ghChange.getPropertyChanges().put("MomWorkShopId", baoFeiDto.getShopId());
            jyhhLcp.modify(ghChange);
            jyhhLcp.save();
            tran.commit();
            return Result.OK("报废成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("报废失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 新增工具工装基础数据
     *
     * @param toolBaseDataDto
     * @return
     */
    @Override
    public Result<?> addToolBaseData(ToolBaseDataDto toolBaseDataDto) {
        if (toolBaseDataDto == null) {
            return Result.error("对象不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gjgzjcxxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZJCXXMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            logger.error("addToolBaseData begin..." + toolBaseDataDto);
            IEntityData data = gjgzjcxxLcp.retrieveDefault();
            ModifyChangeDetail changeDetail = new ModifyChangeDetail(data.getID());
            changeDetail.getPropertyChanges().put("MomMaterialCode", toolBaseDataDto.getMomMaterialCode());
            changeDetail.getPropertyChanges().put("MomMaterialName", toolBaseDataDto.getMomMaterialName());
            changeDetail.getPropertyChanges().put("MomMaterialType", toolBaseDataDto.getMomMaterialType());
            changeDetail.getPropertyChanges().put("MomModelNumber", toolBaseDataDto.getMomModelNumber());
            changeDetail.getPropertyChanges().put("MomSpecification", toolBaseDataDto.getMomSpecification());
            changeDetail.getPropertyChanges().put("MomType", toolBaseDataDto.getMomType());
            changeDetail.getPropertyChanges().put("MomUnit", toolBaseDataDto.getMomUnit());
            changeDetail.getPropertyChanges().put("MomRemark", toolBaseDataDto.getMomRemark());
            changeDetail.getPropertyChanges().put("MomTypeNew", toolBaseDataDto.getMomTypeNew());
            changeDetail.getPropertyChanges().put("MomWorkShopId", toolBaseDataDto.getCjId());
            gjgzjcxxLcp.modify(changeDetail);
            gjgzjcxxLcp.save();
            logger.error("addToolBaseData end...");
            tran.commit();
            return Result.OK("新增成功！");
        } catch (Throwable e) {
            tran.rollback();
            logger.error("addToolBaseData error...  {}", e.getLocalizedMessage());
            return Result.error("新增失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 审核是否通过
     *
     * @param passOrNotPassDtos
     * @return
     */
    @Override
    public Result<?> examinePassOrNotPass(List<PassOrNotPassDto> passOrNotPassDtos) {
        if (CollectionUtils.isEmpty(passOrNotPassDtos)) {
            return Result.error("参数对象不能为空！");
        }
        // 获取所有涉及的库存ID，用于分布式锁
        List<String> kcIds = passOrNotPassDtos.stream()
                .map(PassOrNotPassDto::getCkKcID)
                .filter(id -> id != null && !id.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        // 获取分布式锁
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
        IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
        IStandardLcp jyhhLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (PassOrNotPassDto passOrNotPassDto : passOrNotPassDtos) {
                IEntityData jyhhData = jyhhLcp.retrieve(passOrNotPassDto.getID()).getData();
                ModifyChangeDetail detail = new ModifyChangeDetail(jyhhData.getID());
                detail.getPropertyChanges().put("MomPassOrNotPass", passOrNotPassDto.getFlag());
                jyhhLcp.modify(detail);
                jyhhLcp.save();
                if (passOrNotPassDto.getFlag().equals("1")) {
                    continue;
                }
                //更换
                if (passOrNotPassDto.getType().equals("0")) {
                    IEntityData mxData = gjgzcrkmxLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                    BigDecimal replaceNumber = new BigDecimal(mxData.getValue("MomReplaceNumber").toString());
                    BigDecimal add = replaceNumber.add(passOrNotPassDto.getMomNumber());
                    ModifyChangeDetail mxChange = new ModifyChangeDetail(passOrNotPassDto.getMXID());
                    mxChange.getPropertyChanges().put("MomReplaceNumber", add);
                    gjgzcrkmxLcp.modify(mxChange);
                    gjgzcrkmxLcp.save();
                    if (passOrNotPassDto.getIsGhBf().equals("1")) {
                        IEntityData data = jyhhLcp.retrieveDefault();
                        ModifyChangeDetail changeDetail = new ModifyChangeDetail(data.getID());
                        changeDetail.getPropertyChanges().put("ParentID", passOrNotPassDto.getMXID());
                        changeDetail.getPropertyChanges().put("MomIsScrapped", "1");
                        changeDetail.getPropertyChanges().put("MomReplaceReturnState", "0");
                        changeDetail.getPropertyChanges().put("InOrOutStatus", "1");
                        AssociationInfo toolAss = new AssociationInfo();
                        toolAss.setValue("MomToolinaId", passOrNotPassDto.getWlId());
                        changeDetail.getPropertyChanges().put("MomToolinaId", toolAss);
                        changeDetail.getPropertyChanges().put("MomReplacementTime", new Date());
                        changeDetail.getPropertyChanges().put("MomNumber", passOrNotPassDto.getMomNumber());
                        AssociationInfo kqInfo = new AssociationInfo();
                        kqInfo.setValue("MomReservoirAreaId", passOrNotPassDto.getKqId());
                        changeDetail.getPropertyChanges().put("MomReservoirAreaId", kqInfo);
                        AssociationInfo whInfo = new AssociationInfo();
                        whInfo.setValue("MomGoodSalLocationId", passOrNotPassDto.getHwId());
                        changeDetail.getPropertyChanges().put("MomGoodSalLocationId", whInfo);
                        changeDetail.getPropertyChanges().put("MomWorkShopId", passOrNotPassDto.getShopId());
                        jyhhLcp.modify(changeDetail);
                        jyhhLcp.save();
                        IEntityData ckKcData = gjgzkcbLcp.retrieve(passOrNotPassDto.getCkKcID()).getData();
                        BigDecimal momPhysicalInventory = new BigDecimal(ckKcData.getValue("MomPhysicalInventory").toString());
                        ModifyChangeDetail ckKcChange = new ModifyChangeDetail(passOrNotPassDto.getCkKcID());
                        BigDecimal kcSubtract = momPhysicalInventory.subtract(passOrNotPassDto.getMomNumber());
                        if (kcSubtract.compareTo(BigDecimal.ZERO) < 0) {
                            throw new Exception("库存不足，无法操作！");
                        }
                        ckKcChange.getPropertyChanges().put("MomPhysicalInventory", kcSubtract);
                        gjgzkcbLcp.modify(ckKcChange);
                        gjgzkcbLcp.save();
                    }
                    CompletableFuture.runAsync(() -> {
                        SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                        sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX("1", String.format(FORMAT_TEXT_MSG_ZFDY, userName, "工具工装更换", "工具工装更换"), null);
                    });
                }
                //还回
                if (passOrNotPassDto.getType().equals("1")) {
                    IEntityData ckKcData = gjgzkcbLcp.retrieve(passOrNotPassDto.getCkKcID()).getData();
                    BigDecimal momPhysicalInventory = new BigDecimal(ckKcData.getValue("MomPhysicalInventory").toString());
                    ModifyChangeDetail ckKcChange = new ModifyChangeDetail(passOrNotPassDto.getCkKcID());
                    ckKcChange.getPropertyChanges().put("MomPhysicalInventory", momPhysicalInventory.add(passOrNotPassDto.getMomNumber()));
                    gjgzkcbLcp.modify(ckKcChange);
                    gjgzkcbLcp.save();
                    IEntityData mxData = gjgzcrkmxLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                    BigDecimal returnNumber = new BigDecimal(mxData.getValue("MomLendReturnNumber").toString());
                    ModifyChangeDetail mxChange = new ModifyChangeDetail(passOrNotPassDto.getMXID());
                    mxChange.getPropertyChanges().put("MomLendReturnNumber", returnNumber.add(passOrNotPassDto.getMomNumber()));
                    String sql = checkStatusSql(passOrNotPassDto.getMXID());
                    List<DynamicResultRow> rowList = getBqlExecuter().executeSelectStatement(sql);
                    String one = rowList.get(0).get("count").toString();
                    String res = rowList.get(1).get("count").toString();
                    if (one.equals(res)) {
                        mxChange.getPropertyChanges().put("MomReplaceReturnState", "2");
                    } else {
                        mxChange.getPropertyChanges().put("MomReplaceReturnState", "1");
                    }
                    gjgzcrkmxLcp.modify(mxChange);
                    gjgzcrkmxLcp.save();
                    CompletableFuture.runAsync(() -> {
                        SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                        sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX("1", String.format(FORMAT_TEXT_MSG_ZFDY, userName, "工具工装还回", "工具工装还回"), null);
                    });
                }
                //报废
                if (passOrNotPassDto.getType().equals("2") && passOrNotPassDto.getIsProduct().equals("1")) {
                    IEntityData mxData = gjgzcrkmxLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                    BigDecimal bfNumber = new BigDecimal(mxData.getValue("MomScrapQuantity").toString());
                    ModifyChangeDetail mxChange = new ModifyChangeDetail(passOrNotPassDto.getMXID());
                    mxChange.getPropertyChanges().put("MomScrapQuantity", bfNumber.add(passOrNotPassDto.getMomNumber()));
                    gjgzcrkmxLcp.modify(mxChange);
                    gjgzcrkmxLcp.save();
                    CompletableFuture.runAsync(() -> {
                        SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                        sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX("1", String.format(FORMAT_TEXT_MSG_ZFDY, userName, "工具工装报废", "工具工装报废"), null);
                    });
                /*    StartProcessPayload startProcessPayload = new StartProcessPayload();
                    startProcessPayload.setDataId(passOrNotPassDto.getID());
                    startProcessPayload.setBizDefKey("61d20f79-8849-4df2-92bc-7352a5590aff");
                    LinkedHashMap<String, Object> params = new LinkedHashMap<>();
                    params.put("startProcessPayload", startProcessPayload);
                    this.rpcClient.invoke(ExecutionResponse.class, SERVICE_ID, SUNAME, params, null);*/
                }
                //续借
                if (isNotEmpty(passOrNotPassDto.getType()) && passOrNotPassDto.getType().equals("4")) {
                    ModifyChangeDetail mxChange = new ModifyChangeDetail(passOrNotPassDto.getMXID());
                    mxChange.getPropertyChanges().put("MomBorrowingStatus", "3");
                    gjgzcrkmxLcp.modify(mxChange);
                    gjgzcrkmxLcp.save();
                }
                //维修   加库存
                /*if (passOrNotPassDto.getType().equals("3")) {
                    IEntityData ckKcData = gjgzkcbLcp.retrieve(passOrNotPassDto.getCkKcID()).getData();
                    BigDecimal momPhysicalInventory = new BigDecimal(ckKcData.getValue("MomPhysicalInventory").toString());
                    ModifyChangeDetail ckKcChange = new ModifyChangeDetail(passOrNotPassDto.getCkKcID());
                    ckKcChange.getPropertyChanges().put("MomPhysicalInventory", momPhysicalInventory.add(passOrNotPassDto.getMomNumber()));
                    gjgzkcbLcp.modify(ckKcChange);
                    gjgzkcbLcp.save();
                }*/
            }
            tran.commit();
            return Result.OK("操作成功！");
        } catch (Throwable e) {
            tran.rollback();
            logger.error("审核操作失败", e);
            return Result.error("操作失败！请稍后重试");
        } finally {
            // 释放分布式锁
            DistributedLockUtil.releaseLockBatch(lockInfos);
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 工具工装待处理列表审核是否通过
     *
     * @param passOrNotPassDtos
     * @return
     */
    @Override
    public Result<?> examinePassOrNotPassNew(List<PassOrNotPassDto> passOrNotPassDtos) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
        IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
        IStandardLcp jyhhLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (PassOrNotPassDto passOrNotPassDto : passOrNotPassDtos) {
                IEntityData jyhhData = jyhhLcp.retrieve(passOrNotPassDto.getID()).getData();
                ModifyChangeDetail detail = new ModifyChangeDetail(jyhhData.getID());
                AssociationInfo info = new AssociationInfo();
                info.setValue("MomProcessUser", userId);
                detail.getPropertyChanges().put("MomProcessUser", info);
                detail.getPropertyChanges().put("MomProcessState", "1");
                detail.getPropertyChanges().put("MomProcessType", passOrNotPassDto.getType().equals("3") ? "1" : passOrNotPassDto.getType().equals("2") ? "0" : "");
                jyhhLcp.modify(detail);
                jyhhLcp.save();
                //报废
                if (passOrNotPassDto.getType().equals("2")) {
                    IEntityData mxData = gjgzcrkmxLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                    BigDecimal bfNumber = new BigDecimal(mxData.getValue("MomScrapQuantity").toString());
                    ModifyChangeDetail mxChange = new ModifyChangeDetail(passOrNotPassDto.getMXID());
                    mxChange.getPropertyChanges().put("MomScrapQuantity", bfNumber.add(passOrNotPassDto.getMomNumber()));
                    gjgzcrkmxLcp.modify(mxChange);
                    gjgzcrkmxLcp.save();
                    CompletableFuture.runAsync(() -> {
                        SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                        sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX("1", String.format(FORMAT_TEXT_MSG_ZFDY, userName, "工具工装报废", "工具工装报废"), null);
                    });
                }
                //维修   加库存
                if (passOrNotPassDto.getType().equals("3")) {
                    IEntityData mxData = gjgzcrkmxLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                    Object value = ((AssociationInfo) mxData.getValue("MomGJKCId")).getValue("MomGJKCId");
                    IEntityData ckKcData = gjgzkcbLcp.retrieve((String) value).getData();
                    BigDecimal momPhysicalInventory = new BigDecimal(ckKcData.getValue("MomPhysicalInventory").toString());
                    ModifyChangeDetail ckKcChange = new ModifyChangeDetail(ckKcData.getID());
                    ckKcChange.getPropertyChanges().put("MomPhysicalInventory", momPhysicalInventory.add(passOrNotPassDto.getMomNumber()));
                    gjgzkcbLcp.modify(ckKcChange);
                    gjgzkcbLcp.save();
                }
            }
            tran.commit();
            return Result.OK("操作成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("操作失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 查询班组根据userid
     *
     * @param userId@return
     */
    @Override
    public Result<?> getTeamGroup(String userId) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getTeamGroupSql(userId);
            List<TeamInfoVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<TeamInfoVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            e.printStackTrace();
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 审批流-----开始提交审批
     *
     * @param startProcessPayload
     * @return
     */
    @Override
    public ExecutionResponse startProcess(StartProcessPayload startProcessPayload) {
        startProcessPayload.setName(null);
        startProcessPayload.setVariables(null);
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("startProcessPayload", startProcessPayload);
        try {
            ExecutionResponse response = this.rpcClient.invoke(ExecutionResponse.class, SERVICE_ID, SUNAME, params, null);
            return response;
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * 审批流-----取消提交审批
     *
     * @param procInstId
     * @return
     */
    @Override
    public Result<?> cancelSubmit(String procInstId) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("procInstId", procInstId);
        try {
            rpcClient.invoke(CANCEL_SERVICE_ID, SUNAME, params, null);
            return Result.OK("取消审批成功");
        } catch (Exception e) {
            return Result.error("取消审批失败");
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 保存带统一编号工具入库信息  103,104,106新需求逻辑
     *
     * @return
     */
    @Override
    public Result<?> saveRKDataWithUniqueNumber(BasicInformationDto basicInformationDto) {
        if (basicInformationDto == null || CollectionUtils.isEmpty(basicInformationDto.getChildList())) {
            return Result.error("对象不能为空！");
        }
        // 执行方法
        return SessionUtils.executeMethodWithSW(() -> {
            ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            IStandardLcp gjgzcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
            IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
            IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
            IStandardLcp gjgzkcmxbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCMXBMETAID.getMetaId());
            IStandardLcp jyhhLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String userName = CAFContext.current.getCurrentSession().getUserName();
            // 处理主表数据
            IEntityData mainData = gjgzcrkLcp.retrieveDefault();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
            String rkCode = generateCode(EntityIdEnum.GJGZCRKMETAID.getMetaId(), "MomNumber", mainData, GJGZ_RK_DEFAULT_ENCODING_RULE);
            updateMainChange(basicInformationDto, mainChange, userName, rkCode);
            gjgzcrkLcp.modify(mainChange);
            gjgzcrkLcp.save();
            // 获取子表数据并按仓库和库区分组
            List<BasicInformationChildDto> childList = basicInformationDto.getChildList();
            Map<String, List<BasicInformationChildDto>> groupedChildren = groupChildrenByKqIDAndWlID(childList);
            // 处理每个分组
            groupedChildren.forEach((key, childGroup) ->
                    {
                        try {
                            processChildGroup(childGroup, basicInformationDto, mainData, gjgzcrkmxLcp, gjgzkcbLcp, gjgzkcmxbLcp, jyhhLcp);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
            );
            // 保存修改
            gjgzcrkmxLcp.save();
            gjgzkcbLcp.save();
            return Result.OK("入库成功！");
        });
    }

    @Override
    public Result<?> saveCKDataWithUniqueNumber(BasicInformationDto basicInformationDto) {
        if (basicInformationDto == null || CollectionUtils.isEmpty(basicInformationDto.getChildList())) {
            return Result.error("出库对象不能为空！");
        }
        // 获取所有涉及的库存ID，用于分布式锁
        List<String> kcIds = basicInformationDto.getChildList().stream()
                .map(BasicInformationChildDto::getKcId)
                .filter(id -> id != null && !id.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        // 获取分布式锁
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }
        try {
            return SessionUtils.executeMethodWithSW(() -> {
                SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
                ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                IStandardLcp gjgzcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
                IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
                IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
                IStandardLcp gjgzkcmxbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCMXBMETAID.getMetaId());
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                String userName = CAFContext.current.getCurrentSession().getUserName();
                // 处理主表数据
                IEntityData mainData = gjgzcrkLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
                String ckCode = generateCode(EntityIdEnum.GJGZCRKMETAID.getMetaId(), "MomNumber", mainData, GJGZ_CK_DEFAULT_ENCODING_RULE);
                updateCKMainChange(basicInformationDto, mainChange, userName, ckCode);
                gjgzcrkLcp.modify(mainChange);
                gjgzcrkLcp.save();
                for (BasicInformationChildDto data : basicInformationDto.getChildList()) {
                    IEntityData childData = gjgzcrkmxLcp.retrieveDefault();
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    childChange.getPropertyChanges().put("ParentID", mainData.getID());
                    AssociationInfo wlAss = new AssociationInfo();
                    wlAss.setValue("MomToolinaId", data.getWlID());
                    childChange.getPropertyChanges().put("MomToolinaId", wlAss);
                    AssociationInfo kqAss = new AssociationInfo();
                    kqAss.setValue("MomReservoirAreaId", data.getKqID());
                    childChange.getPropertyChanges().put("MomReservoirAreaId", kqAss);
                    AssociationInfo hwAss = new AssociationInfo();
                    hwAss.setValue("MomGoodSalLocationId", data.getHwID());
                    childChange.getPropertyChanges().put("MomGoodSalLocationId", hwAss);
                    childChange.getPropertyChanges().put("MomApplicant", data.getMomApplicant());
                    childChange.getPropertyChanges().put("MomAssignmentGroup", data.getTeamGroup());
                    childChange.getPropertyChanges().put("MomNumber", data.getMomNumber());
                    childChange.getPropertyChanges().put("MomNotes", data.getMomNotes());
                    childChange.getPropertyChanges().put("MomBorrowingStatus", data.getMomBorrowingStatus());
                    AssociationInfo kcAss = new AssociationInfo();
                    kcAss.setValue("MomGJKCId", data.getKcId());
                    childChange.getPropertyChanges().put("MomGJKCId", kcAss);
                    gjgzcrkmxLcp.modify(childChange);
                    gjgzcrkmxLcp.save();
                    String queryKC = " SELECT MOMPHYSICALINVENTORY " +
                            " FROM DGMOMPTDGMOMGLSYMGJGZKCB WHERE ID = '" + data.getKcId() + "' ";
                    Object o = getBqlExecuter().executeScalar(queryKC);
                    BigDecimal subtract = new BigDecimal(o.toString()).subtract(data.getMomNumber());
                    if (subtract.compareTo(BigDecimal.ZERO) < 0) {
                        throw new Exception("库存不足，无法操作！");
                    }
                    ModifyChangeDetail kcChange = new ModifyChangeDetail(data.getKcId());
                    kcChange.getPropertyChanges().put("MomPhysicalInventory", subtract);
                    gjgzkcbLcp.modify(kcChange);
                    gjgzkcbLcp.save();
                    List<String> kcmxIds = data.getKcmxIds();
                    if (CollectionUtils.isEmpty(kcmxIds)) {
                        throw new RuntimeException("请选择需要出具的唯一编号工具！");
                    }
                    for (String kcmxId : kcmxIds) {
                        ModifyChangeDetail kcmxChange = new ModifyChangeDetail(kcmxId);
                        kcmxChange.getPropertyChanges().put("MomNumber", BigDecimal.ZERO);
                        kcmxChange.getPropertyChanges().put("MomCrkMxId", childData.getID());
                        gjgzkcmxbLcp.modify(kcmxChange);
                    }
                }
                gjgzkcbLcp.save();
                gjgzkcmxbLcp.save();
                return Result.OK("出库成功！");
            });
        } finally {
            // 释放分布式锁
            DistributedLockUtil.releaseLockBatch(lockInfos);
        }
    }

    public ModifyChangeDetail updateCKMainChange(BasicInformationDto basicInformationDto, ModifyChangeDetail mainChange, String userName, String ckCode) {
        mainChange.getPropertyChanges().put("MomApplicant", userName);
        mainChange.getPropertyChanges().put("MomDocumentStatus", "0");
        mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
        mainChange.getPropertyChanges().put("MomDocumentType", "0");
        mainChange.getPropertyChanges().put("MomType", basicInformationDto.getMomTypeNew());
        mainChange.getPropertyChanges().put("MomHandledBy", userName);
        mainChange.getPropertyChanges().put("MomNumber", ckCode);
        mainChange.getPropertyChanges().put("MomWareHouseID", basicInformationDto.getCkID());
        mainChange.getPropertyChanges().put("MomWorkShopId", basicInformationDto.getShopId());
        mainChange.getPropertyChanges().put("MomNotes", basicInformationDto.getMomNotes());
        mainChange.getPropertyChanges().put("MomWareHouseName", basicInformationDto.getCkName());
        return mainChange;
    }

    @Override
    public Result<?> getKCMXByKcId(String kcID) {
        return SessionUtils.executeMethod(() -> {
            List<KCMXVo> kcDataList = getBqlExecuter().executeSelectStatement(String.format(KCMX_SQL, kcID), new BaseConvertToList<KCMXVo>() {
            });
            return Result.OK(kcDataList, "查询成功！");
        });
    }

    @Override
    public Result<?> getKCMXYFFByKcId(String crkMxID) {
        return SessionUtils.executeMethod(() -> {
            List<KCMXVo> kcDataList = getBqlExecuter().executeSelectStatement(String.format(KCMX_YXF_SQL, crkMxID), new BaseConvertToList<KCMXVo>() {
            });
            return Result.OK(kcDataList, "查询成功！");
        });
    }

    @Override
    public Result<?> toolDistributionNew(List<ToolDistributionDto> toolDistributionDtoList) {
        if (CollectionUtils.isEmpty(toolDistributionDtoList)) {
            return Result.error("下发对象不能为空！");
        }
        // 获取所有涉及的库存ID，用于分布式锁
        List<String> kcIds = toolDistributionDtoList.stream()
                .map(ToolDistributionDto::getKcId)
                .filter(id -> id != null && !id.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        // 获取分布式锁
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }
        try {
            return SessionUtils.executeMethodWithSW(() -> {
                SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
                ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                IStandardLcp gjgzcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
                IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
                IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
                IStandardLcp gjgzkcmxbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCMXBMETAID.getMetaId());
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                String queryPhysicalInventorySql = " SELECT " +
                        "    MOMPHYSICALINVENTORY " +
                        " FROM DGMOMPTDGMOMGLSYMGJGZKCB " +
                        " WHERE ID = '" + toolDistributionDtoList.get(0).getKcId() + "' ";
                Object kc = getBqlExecuter().executeScalar(queryPhysicalInventorySql);
                BigDecimal res = (kc == null ? BigDecimal.ZERO : new BigDecimal(kc.toString()));
                int size = toolDistributionDtoList.size();
                if (res.compareTo(BigDecimal.valueOf(size)) < 0) {
                    throw new Exception("库存不足，暂不能发放！");
                }
                //更新报表
                ModifyChangeDetail bbChange = new ModifyChangeDetail(toolDistributionDtoList.get(0).getKcId());
                bbChange.getPropertyChanges().put("MomPhysicalInventory", res.subtract(BigDecimal.valueOf(size)));
                gjgzkcbLcp.modify(bbChange);
                gjgzkcbLcp.save();
                for (ToolDistributionDto data : toolDistributionDtoList) {
                    BigDecimal momNumber = data.getMomNumber();
                    String mxId = data.getMxId();
                    String sql = " SELECT MOMDISTRIBUTIONNUMBER " +
                            " FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB " +
                            " WHERE ID = '" + mxId + "' ";
                    Object o = getBqlExecuter().executeScalar(sql);
                    BigDecimal momDistributionNumber = o == null ? BigDecimal.ZERO : new BigDecimal(o.toString());
                    BigDecimal add = momNumber.add(momDistributionNumber);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(data.getMxId());
                    if (add.compareTo(data.getApplyNumber()) >= 0) {
                        //更新明细状态为已发放
                        childChange.getPropertyChanges().put("MomDistributionStatus", "2");
                    } else {
                        //更新明细状态为部分发放
                        childChange.getPropertyChanges().put("MomDistributionStatus", "1");
                    }
                    childChange.getPropertyChanges().put("MomDistributionNumber", add);
                    childChange.getPropertyChanges().put("MomBorrowingStatus", data.getMomBorrowingStatus());
                    gjgzcrkmxLcp.modify(childChange);
                    gjgzcrkmxLcp.save();
                    //判断整个单据下的子表数据是否都已经下发
                    String queryStatusSql = queryStatus(data.getMainId());
                    List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(queryStatusSql);
                    //子表总数
                    Integer total = Integer.valueOf(dynamicResultRows.get(0).get("total").toString());
                    //已发放
                    Integer result = Integer.valueOf(dynamicResultRows.get(1).get("total").toString());
                    //主表状态改为  MomDocumentStatus  0
                    if (total.equals(result)) {
                        ModifyChangeDetail mainChange = new ModifyChangeDetail(data.getMainId());
                        mainChange.getPropertyChanges().put("MomDocumentStatus", data.getMomTypeNew().equals("0") ? "2" : "0");
                        gjgzcrkLcp.modify(mainChange);
                        gjgzcrkLcp.save();
                    }
                    //更新库存明细
                    ModifyChangeDetail kcMxChange = new ModifyChangeDetail(data.getKcMxId());
                    kcMxChange.getPropertyChanges().put("MomNumber", BigDecimal.ZERO);
                    kcMxChange.getPropertyChanges().put("MomCrkMxId", mxId);
                    gjgzkcmxbLcp.modify(kcMxChange);
                    gjgzkcmxbLcp.save();
                }
                return Result.OK("发放成功！");
            });
        } finally {
            // 释放分布式锁
            DistributedLockUtil.releaseLockBatch(lockInfos);
        }
    }

    @Override
    public Result<?> examinePassOrNotPassLastest(List<PassOrNotPassNewDto> passOrNotPassDtos) {
        if (CollectionUtils.isEmpty(passOrNotPassDtos)) {
            return Result.error("参数对象不能为空！");
        }
        // 获取所有涉及的库存ID，用于分布式锁
        List<String> kcIds = passOrNotPassDtos.stream()
                .map(PassOrNotPassNewDto::getKcID)
                .filter(id -> id != null && !id.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        // 获取分布式锁
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }
        try {
            return SessionUtils.executeMethodWithSW(() -> {
                SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
                ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
                IStandardLcp gjgzkcbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
                IStandardLcp gjgzkcmxbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCMXBMETAID.getMetaId());
                IStandardLcp jyhhLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                //换入
                for (PassOrNotPassNewDto passOrNotPassDto : passOrNotPassDtos) {
                    //更新借用还回是否通过状态
                    IEntityData jyhhData = jyhhLcp.retrieve(passOrNotPassDto.getID()).getData();
                    ModifyChangeDetail detail = new ModifyChangeDetail(jyhhData.getID());
                    detail.getPropertyChanges().put("MomPassOrNotPass", passOrNotPassDto.getFlag());
                    jyhhLcp.modify(detail);
                    jyhhLcp.save();
                    //不通过-----不执行后续逻辑
                    if (passOrNotPassDto.getFlag().equals("1")) {
                        continue;
                    }
                    //更换
                    if (passOrNotPassDto.getType().equals("0")) {
                        IEntityData data = jyhhLcp.retrieveDefault();
                        ModifyChangeDetail changeDetail = new ModifyChangeDetail(data.getID());
                        changeDetail.getPropertyChanges().put("ParentID", passOrNotPassDto.getMXID());
                        ModifyChangeDetail kcmxChange = new ModifyChangeDetail(passOrNotPassDto.getKcmxID());
                        //换入
                        if (passOrNotPassDto.getHrhcType().equals("0")) {
                            if (passOrNotPassDto.getIsGhBf().equals("1")) {
                                changeDetail.getPropertyChanges().put("MomIsScrapped", "1");
                                IEntityData ckKcData = gjgzkcbLcp.retrieve(passOrNotPassDto.getKcID()).getData();
                                BigDecimal momPhysicalInventory = new BigDecimal(ckKcData.getValue("MomPhysicalInventory").toString());
                                BigDecimal subtract = momPhysicalInventory.subtract(passOrNotPassDto.getMomNumber());
                                if (subtract.compareTo(BigDecimal.ZERO) < 0) {
                                    throw new Exception("库存不足，无法操作，请核对！");
                                }
                                ModifyChangeDetail ckKcChange = new ModifyChangeDetail(passOrNotPassDto.getKcID());
                                ckKcChange.getPropertyChanges().put("MomPhysicalInventory", subtract);
                                gjgzkcbLcp.modify(ckKcChange);
                                gjgzkcbLcp.save();
                                kcmxChange.getPropertyChanges().put("MomIsScrapped", "1");
                                kcmxChange.getPropertyChanges().put("MomNumber", BigDecimal.ZERO);
                            } else {
                                kcmxChange.getPropertyChanges().put("MomNumber", BigDecimal.ONE);
                            }
                            changeDetail.getPropertyChanges().put("MomReplaceReturnState", "0");
                            changeDetail.getPropertyChanges().put("InOrOutStatus", "1");
                            kcmxChange.getPropertyChanges().put("MomLendingStatus", "1");
                            kcmxChange.getPropertyChanges().put("MomCrkMxId", null);
                        }
                        //换出
                        if (passOrNotPassDto.getHrhcType().equals("1")) {
                            changeDetail.getPropertyChanges().put("MomReplaceReturnState", "1");
                            changeDetail.getPropertyChanges().put("InOrOutStatus", "2");
                            kcmxChange.getPropertyChanges().put("MomNumber", BigDecimal.ZERO);
                            kcmxChange.getPropertyChanges().put("MomLendingStatus", "0");
                            kcmxChange.getPropertyChanges().put("MomCrkMxId", passOrNotPassDto.getMXID());
                        }
                        gjgzkcmxbLcp.modify(kcmxChange);
                        gjgzkcmxbLcp.save();
                        AssociationInfo toolAss = new AssociationInfo();
                        toolAss.setValue("MomToolinaId", passOrNotPassDto.getWlId());
                        changeDetail.getPropertyChanges().put("MomToolinaId", toolAss);
                        changeDetail.getPropertyChanges().put("MomReplacementTime", new Date());
                        changeDetail.getPropertyChanges().put("MomNumber", passOrNotPassDto.getMomNumber());
                        AssociationInfo kqInfo = new AssociationInfo();
                        kqInfo.setValue("MomReservoirAreaId", passOrNotPassDto.getKqId());
                        changeDetail.getPropertyChanges().put("MomReservoirAreaId", kqInfo);
                        AssociationInfo whInfo = new AssociationInfo();
                        whInfo.setValue("MomGoodSalLocationId", passOrNotPassDto.getHwId());
                        changeDetail.getPropertyChanges().put("MomGoodSalLocationId", whInfo);
                        changeDetail.getPropertyChanges().put("MomWorkShopId", passOrNotPassDto.getShopId());
                        jyhhLcp.modify(changeDetail);
                        jyhhLcp.save();
                    }
                    //还回
                    if (passOrNotPassDto.getType().equals("1")) {
                        IEntityData ckKcData = gjgzkcbLcp.retrieve(passOrNotPassDto.getKcID()).getData();
                        BigDecimal momPhysicalInventory = new BigDecimal(ckKcData.getValue("MomPhysicalInventory").toString());
                        ModifyChangeDetail ckKcChange = new ModifyChangeDetail(passOrNotPassDto.getKcID());
                        ckKcChange.getPropertyChanges().put("MomPhysicalInventory", momPhysicalInventory.add(passOrNotPassDto.getMomNumber()));
                        gjgzkcbLcp.modify(ckKcChange);
                        gjgzkcbLcp.save();
                        IEntityData mxData = gjgzcrkmxLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                        BigDecimal returnNumber = new BigDecimal(mxData.getValue("MomLendReturnNumber").toString());
                        ModifyChangeDetail mxChange = new ModifyChangeDetail(passOrNotPassDto.getMXID());
                        mxChange.getPropertyChanges().put("MomLendReturnNumber", returnNumber.add(passOrNotPassDto.getMomNumber()));
                        String sql = checkStatusSql(passOrNotPassDto.getMXID());
                        List<DynamicResultRow> rowList = getBqlExecuter().executeSelectStatement(sql);
                        String one = rowList.get(0).get("count").toString();
                        String res = rowList.get(1).get("count").toString();
                        if (one.equals(res)) {
                            mxChange.getPropertyChanges().put("MomReplaceReturnState", "2");
                        } else {
                            mxChange.getPropertyChanges().put("MomReplaceReturnState", "1");
                        }
                        gjgzcrkmxLcp.modify(mxChange);
                        gjgzcrkmxLcp.save();
                        //更新原来的库存明细数据
                        ModifyChangeDetail oldKcmxChange = new ModifyChangeDetail(passOrNotPassDto.getKcmxID());
                        oldKcmxChange.getPropertyChanges().put("MomNumber", passOrNotPassDto.getMomNumber());
                        oldKcmxChange.getPropertyChanges().put("MomCrkMxId", null);
                        oldKcmxChange.getPropertyChanges().put("MomLendingStatus", "1");
                        gjgzkcmxbLcp.modify(oldKcmxChange);
                        gjgzkcmxbLcp.save();
                        IEntityData data = jyhhLcp.retrieveDefault();
                        ModifyChangeDetail changeDetail = new ModifyChangeDetail(data.getID());
                        changeDetail.getPropertyChanges().put("ParentID", passOrNotPassDto.getMXID());
                        changeDetail.getPropertyChanges().put("MomReplaceReturnState", "1");
                        changeDetail.getPropertyChanges().put("MomIsReturn", "1");
                        AssociationInfo toolAss = new AssociationInfo();
                        toolAss.setValue("MomToolinaId", passOrNotPassDto.getWlId());
                        changeDetail.getPropertyChanges().put("MomToolinaId", toolAss);
                        changeDetail.getPropertyChanges().put("MomReplacementTime", new Date());
                        changeDetail.getPropertyChanges().put("MomNumber", passOrNotPassDto.getMomNumber());
                        AssociationInfo kqInfo = new AssociationInfo();
                        kqInfo.setValue("MomReservoirAreaId", passOrNotPassDto.getKqId());
                        changeDetail.getPropertyChanges().put("MomReservoirAreaId", kqInfo);
                        AssociationInfo whInfo = new AssociationInfo();
                        whInfo.setValue("MomGoodSalLocationId", passOrNotPassDto.getHwId());
                        changeDetail.getPropertyChanges().put("MomGoodSalLocationId", whInfo);
                        changeDetail.getPropertyChanges().put("MomWorkShopId", passOrNotPassDto.getShopId());
                        jyhhLcp.modify(changeDetail);
                        jyhhLcp.save();
                    }
                    //报废
                    if (passOrNotPassDto.getType().equals("2")) {
                        IEntityData mxData = gjgzcrkmxLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                        BigDecimal bfNumber = new BigDecimal(mxData.getValue("MomScrapQuantity").toString());
                        ModifyChangeDetail mxChange = new ModifyChangeDetail(passOrNotPassDto.getMXID());
                        mxChange.getPropertyChanges().put("MomScrapQuantity", bfNumber.add(passOrNotPassDto.getMomNumber()));
                        gjgzcrkmxLcp.modify(mxChange);
                        gjgzcrkmxLcp.save();
                        //更新原来的库存明细数据
                        ModifyChangeDetail oldKcmxChange = new ModifyChangeDetail(passOrNotPassDto.getKcmxID());
                        oldKcmxChange.getPropertyChanges().put("MomNumber", passOrNotPassDto.getMomNumber());
                        oldKcmxChange.getPropertyChanges().put("MomCrkMxId", null);
                        oldKcmxChange.getPropertyChanges().put("MomIsScrapped", "1");
                        gjgzkcmxbLcp.modify(oldKcmxChange);
                        gjgzkcmxbLcp.save();
                        /*IEntityData kcData = gjgzkcbLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                        BigDecimal kc = new BigDecimal(kcData.getValue("MomPhysicalInventory") == null ? "0" : kcData.getValue("MomPhysicalInventory").toString());
                        ModifyChangeDetail kcChange = new ModifyChangeDetail(passOrNotPassDto.getKcID());
                        kcChange.getPropertyChanges().put("MomPhysicalInventory", kc.subtract(passOrNotPassDto.getMomNumber()));
                        gjgzkcbLcp.modify(kcChange);
                        gjgzkcbLcp.save();*/
                        IEntityData data = jyhhLcp.retrieveDefault();
                        ModifyChangeDetail changeDetail = new ModifyChangeDetail(data.getID());
                        changeDetail.getPropertyChanges().put("ParentID", passOrNotPassDto.getMXID());
                        changeDetail.getPropertyChanges().put("MomReplaceReturnState", "2");
                        AssociationInfo toolAss = new AssociationInfo();
                        toolAss.setValue("MomToolinaId", passOrNotPassDto.getWlId());
                        changeDetail.getPropertyChanges().put("MomToolinaId", toolAss);
                        changeDetail.getPropertyChanges().put("MomReplacementTime", new Date());
                        changeDetail.getPropertyChanges().put("MomNumber", passOrNotPassDto.getMomNumber());
                        AssociationInfo kqInfo = new AssociationInfo();
                        kqInfo.setValue("MomReservoirAreaId", passOrNotPassDto.getKqId());
                        changeDetail.getPropertyChanges().put("MomReservoirAreaId", kqInfo);
                        AssociationInfo whInfo = new AssociationInfo();
                        whInfo.setValue("MomGoodSalLocationId", passOrNotPassDto.getHwId());
                        changeDetail.getPropertyChanges().put("MomGoodSalLocationId", whInfo);
                        changeDetail.getPropertyChanges().put("MomWorkShopId", passOrNotPassDto.getShopId());
                        changeDetail.getPropertyChanges().put("MomIsScrapped", "1");
                        jyhhLcp.modify(changeDetail);
                        jyhhLcp.save();
                    }
                    //维修
                    if (passOrNotPassDto.getType().equals("3")) {
                        ModifyChangeDetail jyhhChangeDetail = new ModifyChangeDetail(passOrNotPassDto.getID());
                        jyhhChangeDetail.getPropertyChanges().put("MomProcessType", "1");
                        jyhhLcp.modify(jyhhChangeDetail);
                        jyhhLcp.save();
                        IEntityData mxData = gjgzcrkmxLcp.retrieve(passOrNotPassDto.getMXID()).getData();
                        Object value = ((AssociationInfo) mxData.getValue("MomGJKCId")).getValue("MomGJKCId");
                        IEntityData ckKcData = gjgzkcbLcp.retrieve((String) value).getData();
                        BigDecimal momPhysicalInventory = new BigDecimal(ckKcData.getValue("MomPhysicalInventory").toString());
                        ModifyChangeDetail ckKcChange = new ModifyChangeDetail(ckKcData.getID());
                        ckKcChange.getPropertyChanges().put("MomPhysicalInventory", momPhysicalInventory.add(passOrNotPassDto.getMomNumber()));
                        gjgzkcbLcp.modify(ckKcChange);
                        gjgzkcbLcp.save();
                        //更新原来的库存明细数据
                        ModifyChangeDetail oldKcmxChange = new ModifyChangeDetail(passOrNotPassDto.getKcmxID());
                        oldKcmxChange.getPropertyChanges().put("MomNumber", passOrNotPassDto.getMomNumber());
                        oldKcmxChange.getPropertyChanges().put("MomCrkMxId", null);
                        oldKcmxChange.getPropertyChanges().put("MomIsScrapped", "1");
                        gjgzkcmxbLcp.modify(oldKcmxChange);
                        gjgzkcmxbLcp.save();
                        IEntityData data = jyhhLcp.retrieveDefault();
                        ModifyChangeDetail changeDetail = new ModifyChangeDetail(data.getID());
                        changeDetail.getPropertyChanges().put("ParentID", passOrNotPassDto.getMXID());
                        //处理类型  维修
                        changeDetail.getPropertyChanges().put("MomProcessType", "1");
                        changeDetail.getPropertyChanges().put("MomIsRepaired", "1");
                        AssociationInfo toolAss = new AssociationInfo();
                        toolAss.setValue("MomToolinaId", passOrNotPassDto.getWlId());
                        changeDetail.getPropertyChanges().put("MomToolinaId", toolAss);
                        changeDetail.getPropertyChanges().put("MomReplacementTime", new Date());
                        changeDetail.getPropertyChanges().put("MomNumber", passOrNotPassDto.getMomNumber());
                        AssociationInfo kqInfo = new AssociationInfo();
                        kqInfo.setValue("MomReservoirAreaId", passOrNotPassDto.getKqId());
                        changeDetail.getPropertyChanges().put("MomReservoirAreaId", kqInfo);
                        AssociationInfo whInfo = new AssociationInfo();
                        whInfo.setValue("MomGoodSalLocationId", passOrNotPassDto.getHwId());
                        changeDetail.getPropertyChanges().put("MomGoodSalLocationId", whInfo);
                        changeDetail.getPropertyChanges().put("MomWorkShopId", passOrNotPassDto.getShopId());
                        jyhhLcp.modify(changeDetail);
                        jyhhLcp.save();
                    }
                    //续借
                    if (isNotEmpty(passOrNotPassDto.getType()) && passOrNotPassDto.getType().equals("4")) {
                        ModifyChangeDetail mxChange = new ModifyChangeDetail(passOrNotPassDto.getMXID());
                        mxChange.getPropertyChanges().put("MomBorrowingStatus", "3");
                        gjgzcrkmxLcp.modify(mxChange);
                        gjgzcrkmxLcp.save();
                    }
                }
                return Result.OK("操作成功！");
            });
        } finally {
            // 释放分布式锁
            DistributedLockUtil.releaseLockBatch(lockInfos);
        }
    }

    @Override
    public Result<?> importInventory(Attachment attachment) {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp kcbLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
            IStandardLcp kcmxLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCMXBMETAID.getMetaId());
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            InputStream inputStream = attachment.getDataHandler().getInputStream();
            List<InventoryImportDto> list = EasyExcel.read(inputStream)
                    .head(InventoryImportDto.class)
                    .sheet()
                    .doReadSync();

            if (CollectionUtils.isEmpty(list)) {
                throw new RuntimeException("请检查导入文件是否为空文件，或者表头名称是否有误！");
            }
            Map<String, List<InventoryImportDto>> groupedMap = list.stream()
                    .collect(Collectors.groupingBy(
                            dto -> dto.getMomMaterialName() + dto.getMomMaterialCode() + dto.getMomReservoirAreaId() + dto.getMomGoodSalLocationId() + dto.getMomType() + dto.getMomWorkShopId()
                    ));
            int i = 0;
            try {
                i = i + 1;
                for (String key : groupedMap.keySet()) {
                    //查询基础数据id
                    List<InventoryImportDto> inventoryImportDtos = groupedMap.get(key);
                    InventoryImportDto dto = inventoryImportDtos.get(0);
                    String format = String.format(GJGZ_JCXX_SQL, dto.getMomMaterialName().replaceAll(" ", ""),
                            dto.getMomMaterialCode().replaceAll(" ", ""),
                            dto.getMomType() == null ? "" : dto.getMomType().replaceAll(" ", ""), dto.getMomWorkShopId());
                    List<QueryInventoryVo> jcxx = getBqlExecuter().executeSelectStatement(format, new BaseConvertToList<QueryInventoryVo>() {
                    });
                    if (CollectionUtils.isEmpty(jcxx)) {
                        throw new RuntimeException(String.format("请检查基础数据是否维护！工具名称【%s】，工具编码【%s】,工具分类【%s】,查询sql如下：【%s】", dto.getMomMaterialName(), dto.getMomMaterialCode(), dto.getMomType(), format));
                    } else if (jcxx.size() > 1) {
                        throw new RuntimeException(String.format("工具名称【%s】，工具编码【%s】,工具分类【%s】查询到【%s】条基础数据", dto.getMomMaterialName(), dto.getMomMaterialCode(), dto.getMomType(), jcxx.size()));
                    } else {
                        List<QueryInventoryVo> kc = getBqlExecuter().executeSelectStatement(String.format(GJGZ_KCXX_SQL, dto.getMomReservoirAreaId(), dto.getMomGoodSalLocationId(), dto.getMomWorkShopId(), dto.getMomMaterialName().replaceAll(" ", ""), dto.getMomMaterialCode().replaceAll(" ", ""), dto.getMomWorkShopId()), new BaseConvertToList<QueryInventoryVo>() {
                        });
                        BigDecimal sum = inventoryImportDtos.stream().map(InventoryImportDto::getMomNumber).reduce(BigDecimal.ZERO, BigDecimal::add);
                        String gjId = jcxx.get(0).getID();
                        String kcId;
                        //新增库存
                        if (CollectionUtils.isEmpty(kc)) {
                            IEntityData kcData = kcbLcp.retrieveDefault();
                            kcId = kcData.getID();
                            ModifyChangeDetail kcChange = new ModifyChangeDetail(kcData.getID());
                            AssociationInfo kqInfo = new AssociationInfo();
                            kqInfo.setValue("MomReservoirAreaId", dto.getMomReservoirAreaId());
                            kcChange.getPropertyChanges().put("MomReservoirAreaId", kqInfo);
                            AssociationInfo hwInfo = new AssociationInfo();
                            hwInfo.setValue("MomGoodSalLocationId", dto.getMomGoodSalLocationId());
                            kcChange.getPropertyChanges().put("MomGoodSalLocationId", hwInfo);
                            AssociationInfo ckInfo = new AssociationInfo();
                            ckInfo.setValue("MomWareHouseId", dto.getMomWareHouseId());
                            kcChange.getPropertyChanges().put("MomWareHouseId", ckInfo);
                            AssociationInfo gjInfo = new AssociationInfo();
                            gjInfo.setValue("MomToolinaId", gjId);
                            kcChange.getPropertyChanges().put("MomToolinaId", gjInfo);
                            kcChange.getPropertyChanges().put("MomPhysicalInventory", sum);
                            kcChange.getPropertyChanges().put("MomWorkShopId", dto.getMomWorkShopId());
                            kcbLcp.modify(kcChange);
                        } else {
                            QueryInventoryVo vo = kc.get(0);
                            kcId = vo.getID();
                            ModifyChangeDetail kcChange = new ModifyChangeDetail(vo.getID());
                            kcChange.getPropertyChanges().put("MomPhysicalInventory", vo.getMomPhysicalInventory().add(sum));
                            kcbLcp.modify(kcChange);
                        }
                        //唯一编号入库
                        for (InventoryImportDto importDto : inventoryImportDtos) {
                            if (importDto.getMomUniqueNumber() != null && !"".equals(importDto.getMomUniqueNumber())) {
                                IEntityData kcmxData = kcmxLcp.retrieveDefault();
                                ModifyChangeDetail kcmxChange = new ModifyChangeDetail(kcmxData.getID());
                                kcmxChange.getPropertyChanges().put("ParentID", kcId);
                                kcmxChange.getPropertyChanges().put("MomUniqueNumber", importDto.getMomUniqueNumber());
                                kcmxChange.getPropertyChanges().put("MomLendingStatus", "1");
                                kcmxChange.getPropertyChanges().put("MomNumber", BigDecimal.ONE);
                                kcmxChange.getPropertyChanges().put("MomIsScrapped", "0");
                                kcmxLcp.modify(kcmxChange);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                LogUtil.error("循环次数：" + i);
            }
            kcbLcp.save();
            kcmxLcp.save();
            return Result.OK("库存导入成功！");
        });
    }

    @Override
    public Result<?> changeLocation(List<ChangeLocationDto> changeLocationDtos) {
        if (CollectionUtils.isEmpty(changeLocationDtos)) {
            return Result.error("参数对象不能为空！");
        }
        // 获取所有涉及的库存ID，用于分布式锁
        List<String> kcIds = changeLocationDtos.stream()
                .map(ChangeLocationDto::getKcId)
                .filter(id -> id != null && !id.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        // 获取分布式锁
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }
        try {
            return SessionUtils.executeMethodWithSW(() -> {
                IStandardLcp kcbLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
                String userName = CAFContext.current.getCurrentSession().getUserName();
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                for (ChangeLocationDto dto : changeLocationDtos) {
                    String newKcId = handleTargetInventory(dto, kcbLcp);
                    //处理原库存明细
                    clearOriginalInventory(dto, kcbLcp);
                    //更新库存明细
                    updateInventoryDetail(newKcId, userName, dto.getKcId());
                    //更新出入库明细
                    updateCRKDetail(newKcId, userName, dto.getKcId());
                }
                kcbLcp.save();
                return Result.OK("货位更换成功！");
            });
        } finally {
            // 释放分布式锁
            DistributedLockUtil.releaseLockBatch(lockInfos);
        }
    }

    private void updateCRKDetail(String newKcId, String userName, String oldKcId) {
        String sql = String.format(GJGZ_UPDATECRKMX_SQL, newKcId, userName, oldKcId);
        getBqlExecuter().executeBqlStatement(sql);
    }

    @Override
    public Result<?> saveSLData(BasicInformationDto basicInformationDto) {
        if (basicInformationDto == null || CollectionUtils.isEmpty(basicInformationDto.getChildList())) {
            return Result.error("出库对象不能为空！");
        }
        // 获取所有涉及的库存ID，用于分布式锁
        List<String> kcIds = basicInformationDto.getChildList().stream()
                .map(BasicInformationChildDto::getKcId)
                .filter(id -> id != null && !id.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        // 获取分布式锁
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }
        try {
            return SessionUtils.executeMethodWithSW(() -> {
                ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                IStandardLcp gjgzcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
                IStandardLcp gjgzcrkmxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
                IStandardLcp gjgzkcmxbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCMXBMETAID.getMetaId());
                IStandardLcp kcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
                String userName = CAFContext.current.getCurrentSession().getUserName();
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                JpaTransaction tran = JpaTransaction.getTransaction();
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                tran.begin(TransactionPropagation.REQUIRED);
                IEntityData mainData = gjgzcrkLcp.retrieveDefault();
                String ckCode = generateCode(EntityIdEnum.GJGZCRKMETAID.getMetaId(), GJGZ_CODE_FIELD, mainData, GJGZ_CK_DEFAULT_ENCODING_RULE);
                ModifyChangeDetail mainChange = createMainChange(mainData, userName, basicInformationDto, ckCode, "2");
                mainChange.getPropertyChanges().put("MomDocumentStatus", "1");
                gjgzcrkLcp.modify(mainChange);
                gjgzcrkLcp.save();
                for (BasicInformationChildDto data : basicInformationDto.getChildList()) {
                    IEntityData kcData = kcLcp.retrieve(data.getKcId()).getData();
                    Object momPhysicalInventory = kcData.getValue("MomPhysicalInventory");
                    if ("0".equals(momPhysicalInventory)) {
                        throw new Exception("库存为0，不能做申领操作！");
                    }
                    IEntityData childData = gjgzcrkmxLcp.retrieveDefault();
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    childChange.getPropertyChanges().put("ParentID", mainData.getID());
                    AssociationInfo wlAss = new AssociationInfo();
                    wlAss.setValue("MomToolinaId", data.getWlID());
                    childChange.getPropertyChanges().put("MomToolinaId", wlAss);
                    AssociationInfo kqAss = new AssociationInfo();
                    kqAss.setValue("MomReservoirAreaId", data.getKqID());
                    childChange.getPropertyChanges().put("MomReservoirAreaId", kqAss);
                    AssociationInfo hwAss = new AssociationInfo();
                    hwAss.setValue("MomGoodSalLocationId", data.getHwID());
                    childChange.getPropertyChanges().put("MomGoodSalLocationId", hwAss);
                    childChange.getPropertyChanges().put("MomNumber", BigDecimal.ONE);
                    childChange.getPropertyChanges().put("MomReturnTime", data.getMomReturnTime() == null || data.getMomReturnTime().isEmpty() ? null : format.parse(data.getMomReturnTime()));
                    childChange.getPropertyChanges().put("MomApplicationReason", basicInformationDto.getMomNotes());
                    if (data.getMomApplicant() == null || "".equals(data.getMomApplicant())) {
                        throw new Exception("申请人不能为空！");
                    }
                    childChange.getPropertyChanges().put("MomApplicant", data.getMomApplicant());
                    childChange.getPropertyChanges().put("MomAssignmentGroup", data.getTeamGroup());
                    childChange.getPropertyChanges().put("MomNotes", data.getMomNotes());
                    childChange.getPropertyChanges().put("MomBorrowingStatus", data.getMomBorrowingStatus());
                    childChange.getPropertyChanges().put("MomGJKCMXId", data.getKcmxId());
                    AssociationInfo kcAss = new AssociationInfo();
                    kcAss.setValue("MomGJKCId", data.getKcId());
                    childChange.getPropertyChanges().put("MomGJKCId", kcAss);
                    gjgzcrkmxLcp.modify(childChange);
                    ModifyChangeDetail kcmxChange = new ModifyChangeDetail(data.getKcmxId());
                    kcmxChange.getPropertyChanges().put("MomCrkMxId", childData.getID());
                    gjgzkcmxbLcp.modify(kcmxChange);
                }
                gjgzcrkmxLcp.save();
                gjgzkcmxbLcp.save();
                tran.commit();
                return Result.OK("申领成功！");
            });
        } finally {
            // 释放分布式锁
            DistributedLockUtil.releaseLockBatch(lockInfos);
        }
    }

    @Override
    public Result<?> renew(RenewDto renewDto) {
        if (renewDto == null) {
            return Result.error("对象不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jyhhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZJYHHJLBMETAID.getMetaId());
            String userName = CAFContext.current.getCurrentSession().getUserName();
            IEntityData ghData = jyhhLcp.retrieveDefault();
            ModifyChangeDetail ghChange = new ModifyChangeDetail(ghData.getID());
            Map<String, Object> ghChanges = ghChange.getPropertyChanges();
            ghChanges.put("ParentID", renewDto.getMxid());
            ghChanges.put("MomReplaceReturnState", renewDto.getMomReplaceReturnState());
            ghChanges.put("MomGJKCIdGH", renewDto.getKcid());
            ghChanges.put("MomNumber", renewDto.getMomNumber());
            ghChanges.put("MomReplacementTime", new Date());
            ghChanges.put("MomIsReturn", "0");
            ghChanges.put("MomIsScrapped", "0");
            ghChanges.put("MomWorkShopId", renewDto.getMomWorkShopId());
            ghChanges.put("MomKCMXId", renewDto.getKcmxid());
            ghChanges.put("MomToolinaId", createAssociation("MomToolinaId", renewDto.getJid()));
            ghChanges.put("MomReservoirAreaId", createAssociation("MomReservoirAreaId", renewDto.getMomReservoirAreaId()));
            ghChanges.put("MomGoodSalLocationId", createAssociation("MomGoodSalLocationId", renewDto.getMomGoodSalLocationId()));
            jyhhLcp.modify(ghChange);
            jyhhLcp.save();
            return Result.OK("操作成功！");
        });
    }

    @Override
    public Result<?> claimConfirmation(List<ToolDistributionDto> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("参数对象不能为空！");
        }
        List<String> kcIds = list.stream()
                .map(ToolDistributionDto::getKcId)
                .filter(StringUtils::isNotBlank)
                .distinct()
                .collect(Collectors.toList());
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，请稍后重试！");
        }
        try {
            return SessionUtils.executeMethodWithSW(() -> {
                IStandardLcp gjgzcrkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZCRKMETAID.getMetaId());
                IStandardLcp gjgzcrkmxLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
                IStandardLcp gjgzkcmxbLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCMXBMETAID.getMetaId());
                for (ToolDistributionDto data : list) {
                    BigDecimal momNumber = data.getMomNumber();
                    if (momNumber == null || momNumber.compareTo(BigDecimal.ZERO) <= 0) {
                        throw new RuntimeException("发放数量必须大于0！");
                    }
                    // ====== 1. 校验申请数量 ======
                    String sql = "SELECT MOMNUMBER, MOMDISTRIBUTIONNUMBER " +
                            "FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB WHERE ID = '" + data.getMxId() + "'";
                    DynamicResultRow row = getBqlExecuter().executeSelectStatement(sql).get(0);
                    BigDecimal applyNumber = row.get("MOMNUMBER") == null ?
                            BigDecimal.ZERO : new BigDecimal(row.get("MOMNUMBER").toString());
                    BigDecimal distributed = row.get("MOMDISTRIBUTIONNUMBER") == null ?
                            BigDecimal.ZERO : new BigDecimal(row.get("MOMDISTRIBUTIONNUMBER").toString());
                    BigDecimal newTotal = distributed.add(momNumber);
                    if (newTotal.compareTo(applyNumber) > 0) {
                        throw new RuntimeException("发放数量超过申请数量！");
                    }
                    // ====== 2.  原子扣库存（核心） ======
                    String updateStockSql =
                            "UPDATE DGMOMPTDGMOMGLSYMGJGZKCB " +
                                    "SET MOMPHYSICALINVENTORY = MOMPHYSICALINVENTORY - " + momNumber + " " +
                                    "WHERE ID = '" + data.getKcId() + "' " +
                                    "AND MOMPHYSICALINVENTORY >= " + momNumber;

                    int rows = getBqlExecuter().executeBqlStatement(updateStockSql);
                    if (rows == 0) {
                        throw new RuntimeException("库存不足或已被其他人占用！");
                    }
                    // ====== 3. 更新明细 ======
                    ModifyChangeDetail childChange = new ModifyChangeDetail(data.getMxId());
                    if (newTotal.compareTo(applyNumber) == 0) {
                        childChange.getPropertyChanges().put("MomDistributionStatus", "2");
                    } else {
                        childChange.getPropertyChanges().put("MomDistributionStatus", "1");
                    }
                    childChange.getPropertyChanges().put("MomDistributionNumber", newTotal);
                    childChange.getPropertyChanges().put("MomBorrowingStatus", data.getMomBorrowingStatus());
                    gjgzcrkmxLcp.modify(childChange);
                    // ====== 4. 更新主表状态 ======
                    String queryStatusSql = queryStatus(data.getMainId());
                    List<DynamicResultRow> rowsList = getBqlExecuter().executeSelectStatement(queryStatusSql);
                    Integer total = Integer.valueOf(rowsList.get(0).get("total").toString());
                    Integer finished = Integer.valueOf(rowsList.get(1).get("total").toString());
                    if (total.equals(finished)) {
                        ModifyChangeDetail mainChange = new ModifyChangeDetail(data.getMainId());
                        mainChange.getPropertyChanges().put("MomDocumentStatus", "0".equals(data.getMomTypeNew()) ? "2" : "0");
                        gjgzcrkLcp.modify(mainChange);
                    }
                    // ====== 5. 清空库存明细 ======
                    String kcmxsql = "SELECT ID FROM DGMOMPTDGMOMGLSYMGJGZKCMXB " +
                            "WHERE MOMDATASTATE = 0 AND MOMCRKMXID = '" + data.getMxId() + "'";
                    List<KCMXVo> listMx = getBqlExecuter().executeSelectStatement(kcmxsql, new BaseConvertToList<KCMXVo>() {
                    });
                    if (!CollectionUtils.isEmpty(listMx)) {
                        for (KCMXVo vo : listMx) {
                            ModifyChangeDetail detail = new ModifyChangeDetail(vo.getID());
                            detail.getPropertyChanges().put("MomNumber", BigDecimal.ZERO);
                            gjgzkcmxbLcp.modify(detail);
                        }
                    }
                }
                // 统一save（性能优化）
                gjgzcrkmxLcp.save();
                gjgzcrkLcp.save();
                gjgzkcmxbLcp.save();
                return Result.OK("确认成功！");
            });
        } finally {
            DistributedLockUtil.releaseLockBatch(lockInfos);
        }
    }

    @Override
    public Result<?> updateInventory(List<ToolDistributionDto> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("参数对象不能为空！");
        }
        List<String> kcIds = list.stream()
                .map(ToolDistributionDto::getKcId)
                .filter(id -> id != null && !id.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        List<DistributedLockUtil.LockInfo> lockInfos = DistributedLockUtil.tryLockBatch(kcIds, 10, 30);
        if (lockInfos == null) {
            return Result.error("系统繁忙，其他用户正在操作相关库存，请稍后重试！");
        }
        try {
            return SessionUtils.executeMethodWithSW(() -> {
                IStandardLcp kcbLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
                for (ToolDistributionDto dto : list) {
                    ModifyChangeDetail changeDetail = new ModifyChangeDetail(dto.getKcId());
                    changeDetail.getPropertyChanges().put("MomPhysicalInventory", dto.getMomNumber());
                    kcbLcp.modify(changeDetail);
                }
                kcbLcp.save();
                return Result.OK("库存修改成功");
            });
        } finally {
            DistributedLockUtil.releaseLockBatch(lockInfos);
        }
    }

    @Override
    public Result<?> updateNotes(UpdateNotesDto dto) {
        if (dto == null) {
            return Result.error("参数对象不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp mxLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
            ModifyChangeDetail changeDetail = new ModifyChangeDetail(dto.getMxId());
            changeDetail.getPropertyChanges().put("MomNotes", dto.getNotes());
            mxLcp.modify(changeDetail);
            mxLcp.save();
            return Result.OK("备注修改成功");
        });
    }

    @Override
    public Result<?> setInventoryAlert(InventoryAlertDto dto) {
        if (dto == null || StringConvertUtil.isEmpty(dto.getKcId()) || dto.getMomInventoryAlert().compareTo(BigDecimal.ZERO) <= 0) {
            return Result.error("库存id/库存预警值不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp kcLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
            ModifyChangeDetail changeDetail = new ModifyChangeDetail(dto.getKcId());
            changeDetail.getPropertyChanges().put("MomInventoryAlert", dto.getMomInventoryAlert());
            kcLcp.modify(changeDetail);
            kcLcp.save();
            return Result.OK("库存预警值设置成功！");
        });
    }

    @Override
    public Result<?> sendOverdueMsgToZYDF() {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp crkMxLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZCRKMXMETAID.getMetaId());
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getSendOverdueMsgToZYDFSql();
            List<SendOverdueMsgVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SendOverdueMsgVo>() {
            });
            for (SendOverdueMsgVo vo : list) {
                UserExtend applicant = userManager.getExtendByUserId(vo.getMOMAPPLICANTID());
                UserExtend handledBy = userManager.getExtendByUserId(vo.getHANDLEDBYID());
                if (applicant == null || applicant.getMobilePhone() == null) {
                    throw new Exception("请核对用户【" + vo.getMOMAPPLICANT() + "】是否在系统中维护手机号！");
                }
                String mobilePhone = applicant.getMobilePhone();
                if (handledBy == null || handledBy.getMobilePhone() == null) {
                    throw new Exception("请核对用户【" + vo.getHANDLEDBY() + "】是否在系统中维护手机号！");
                }
                String mobilePhone1 = handledBy.getMobilePhone();
                CompletableFuture.runAsync(() -> {
                    SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                    sendMessageCommonMethods.sendMessageToZYDFByPhones(Collections.singletonList(mobilePhone), String.format(FORMAT_OVERDUE_TEXT_MSG_ZFDY, vo.getMOMAPPLICANT(), vo.getMOMMATERIALNAME()), null);
                    sendMessageCommonMethods.sendMessageToZYDFByPhones(Collections.singletonList(mobilePhone1), String.format(FORMAT_OVERDUE_TEXT_MSG_ZFDY, vo.getHANDLEDBY(), vo.getMOMMATERIALNAME()), null);
                });
                ModifyChangeDetail changeDetail = new ModifyChangeDetail(vo.getMXID());
                changeDetail.getPropertyChanges().put("MomIsSendMsg", "1");
                crkMxLcp.modify(changeDetail);
            }
            crkMxLcp.save();
            return Result.OK("超期消息发送成功！");
        });
    }

    @Override
    public Result<?> selectMeasuringToolCheckList(MeasuringToolQuery query) {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = measuringToolCheckSql(query);
            String countSql = measuringToolCheckCountSql(query);
            List<MeasuringToolCheckVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<MeasuringToolCheckVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.parseInt(o.toString()));
        });
    }

    @Override
    public Result<?> modifyMeasuringToolCheck(MeasuringToolCheckVo vo) {
        if (vo == null || StringUtils.isEmpty(vo.getKcId()) || StringUtils.isEmpty(vo.getKcmxId())) {
            return Result.error("库存ID、库存明细ID不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp kcMXLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCMXBMETAID.getMetaId());
            IStandardLcp kcLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.GJGZKCBMETAID.getMetaId());
            if (kcMXLcp == null || kcLcp == null) {
                throw new Exception("获取LCP实例失败，请检查元数据配置！");
            }
            ModifyChangeDetail kcmxChangeDetail = new ModifyChangeDetail(vo.getKcmxId());
            ModifyChangeDetail kcChangeDetail = new ModifyChangeDetail(vo.getKcId());
            handleMeasuringToolStatus(vo, kcmxChangeDetail, kcChangeDetail, kcLcp);
            try {
                kcMXLcp.modify(kcmxChangeDetail);
                kcLcp.modify(kcChangeDetail);
                kcMXLcp.save();
                kcLcp.save();
            } catch (Exception e) {
                throw new Exception("修改量具检定信息失败：" + e.getMessage(), e);
            }
            return Result.OK("修改量具检定信息成功！");
        });
    }

    @Override
    public Result<?> queryCommonTools() {
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<CommonToolsVo> list = getBqlExecuter().executeSelectStatement(SqlConstants.COMMON_TOOLS, new BaseConvertToList<CommonToolsVo>() {
            });
            return Result.OK(list, "查询成功！");

        });
    }

    /**
     * 处理量具报废/正常检定的业务逻辑
     * 抽离独立方法，提升代码可读性和可维护性
     *
     * @param vo               入参VO
     * @param kcmxChangeDetail 库存明细修改明细
     * @param kcChangeDetail   库存修改明细
     * @param kcLcp            库存LCP实例
     */
    private void handleMeasuringToolStatus(MeasuringToolCheckVo vo,
                                           ModifyChangeDetail kcmxChangeDetail,
                                           ModifyChangeDetail kcChangeDetail,
                                           IStandardLcp kcLcp) throws Exception {
        final String SCRAPPED_FLAG = "1";
        final String FIELD_MOM_IS_SCRAPPED = "MomIsScrapped";
        final String FIELD_VERIFICATION_DATE = "VerificationDate";
        final String FIELD_VALIDITY_PERIOD = "ValidityPeriod";
        final String FIELD_MOM_PHYSICAL_INVENTORY = "MomPhysicalInventory";
        final String FIELD_MOM_UNIQUE_NUMBER = "MomUniqueNumber";
        final String FIELD_MOM_NOTES = "MomNotes";
        kcmxChangeDetail.getPropertyChanges().put("IsSentForInspection", vo.getIsSentForInspection());
        if (SCRAPPED_FLAG.equals(vo.getMomIsScrapped())) {
            kcmxChangeDetail.getPropertyChanges().put(FIELD_MOM_IS_SCRAPPED, SCRAPPED_FLAG);
            RespectiveRetrieveResult retrieveResult = kcLcp.retrieve(vo.getKcId());
            if (retrieveResult == null || retrieveResult.getData() == null) {
                throw new Exception("库存ID：" + vo.getKcId() + " 对应的库存记录不存在！");
            }
            Object inventoryObj = retrieveResult.getData().getValue(FIELD_MOM_PHYSICAL_INVENTORY);
            BigDecimal currentInventory = BigDecimal.ZERO;
            if (inventoryObj != null) {
                try {
                    currentInventory = new BigDecimal(inventoryObj.toString());
                } catch (NumberFormatException e) {
                    throw new Exception("库存数量格式异常：" + inventoryObj.toString(), e);
                }
            }
            kcChangeDetail.getPropertyChanges().put(FIELD_MOM_PHYSICAL_INVENTORY, currentInventory.subtract(BigDecimal.ONE));

        } else {
            if (isNotEmpty(vo.getVerificationDate())) {
                Date verificationDate = DateConverter.parseDate(vo.getVerificationDate());
                kcmxChangeDetail.getPropertyChanges().put(FIELD_VERIFICATION_DATE, verificationDate);
            }
            if (isNotEmpty(vo.getValidityPeriod())) {
                Date validityPeriod = DateConverter.parseDate(vo.getValidityPeriod());
                kcmxChangeDetail.getPropertyChanges().put(FIELD_VALIDITY_PERIOD, validityPeriod);
            }
            if (isNotEmpty(vo.getMomUniqueNumber())) {
                String sql = "select\n" +
                        "    count(1) \n" +
                        "from DGMOMPTDGMOMGLSYMGJGZKCMXB\n" +
                        "where MOMDATASTATE = 0 and MomIsScrapped = '0'\n" +
                        "  and PARENTID = '%s'\n" +
                        "  and MOMUNIQUENUMBER = '%s' " +
                        "  AND ID != '%s'";
                String format = String.format(sql, vo.getKcId(), vo.getMomUniqueNumber(), vo.getKcmxId());
                Object o = getBqlExecuter().executeScalar(format);
                if (o != null && Integer.valueOf(o.toString()) > 0) {
                    throw new Exception("唯一编号已经重复！");
                }
                kcmxChangeDetail.getPropertyChanges().put(FIELD_MOM_UNIQUE_NUMBER, vo.getMomUniqueNumber());
            }
            kcmxChangeDetail.getPropertyChanges().put(FIELD_MOM_NOTES, Optional.ofNullable(vo.getMomNotes()).orElse(""));
        }
    }

    private String measuringToolCheckCountSql(MeasuringToolQuery query) {
        String condition = measuringToolCheckCondition(query);
        return " with applicant_data as (select m.ID MXID,\n" +
                "                               m.MOMAPPLICANT,\n" +
                "                               g.MOMDOCUMENTTIME,\n" +
                "                               m.MOMGJKCMXID,\n" +
                "                               g.ID\n" +
                "                        FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB m\n" +
                "                                 LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB g ON m.PARENTID = g.ID\n" +
                "                        WHERE m.MOMDATASTATE = 0\n" +
                "                          AND (g.MOMDOCUMENTTYPE IN ('2', '4') OR m.MOMDISTRIBUTIONSTATUS = '2')\n" +
                "                          AND g.MOMWORKSHOPID = '3192aa47-9441-44ad-b494-87a3d17d3c9a'),\n" +
                "     base_data as (SELECT k.ID  KCID,\n" +
                "                          km.ID KCMXID,\n" +
                "                          km.MOMCRKMXID,\n" +
                "                          j.ID  TOOLID,\n" +
                "                          j.MOMMATERIALNAME,\n" +
                "                          j.MOMSPECIFICATION,\n" +
                "                          j.MOMMODELNUMBER,\n" +
                "                          j.MOMMATERIALCODE,\n" +
                "                          j.MOMMATERIALTYPE,\n" +
                "                          km.MOMUNIQUENUMBER,\n" +
                "                          km.MOMISSCRAPPED,\n" +
                "                          km.MOMLENDINGSTATUS,\n" +
                "                          km.VERIFICATIONDATE,\n" +
                "                          km.IsSentForInspection,\n" +
                "                          km.VALIDITYPERIOD,\n" +
                "                          km.MOMNOTES\n" +
                "                   FROM DGMOMPTDGMOMGLSYMGJGZKCMXB km\n" +
                "                            LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON km.PARENTID = k.ID\n" +
                "                            LEFT JOIN DGMOMPTDGMOMGLSYMGJGZJCXXB j ON j.ID = k.MOMTOOLINAID\n" +
                "                   WHERE km.MOMDATASTATE = 0\n" +
                "                     AND k.MOMWORKSHOPID = '3192aa47-9441-44ad-b494-87a3d17d3c9a'),\n" +
                "     res_data AS (SELECT b.KCID,\n" +
                "                         b.KCMXID,\n" +
                "                         b.TOOLID,\n" +
                "                         b.MOMMATERIALNAME,\n" +
                "                         b.MOMSPECIFICATION,\n" +
                "                         b.MOMMODELNUMBER,\n" +
                "                         b.MOMMATERIALCODE,\n" +
                "                         b.MOMMATERIALTYPE,\n" +
                "                         b.MOMUNIQUENUMBER,\n" +
                "                         b.MOMISSCRAPPED,\n" +
                "                         b.MOMLENDINGSTATUS,\n" +
                "                         b.IsSentForInspection,\n" +
                "                         b.MOMNOTES,\n" +
                "                         b.VERIFICATIONDATE,\n" +
                "                         b.VALIDITYPERIOD,\n" +
                "                         NVL(a.MOMAPPLICANT, a2.MOMAPPLICANT)                                                                                     MOMAPPLICANT,\n" +
                "                         NVL(a.MOMDOCUMENTTIME, a2.MOMDOCUMENTTIME)                                                                               MOMDOCUMENTTIME,\n" +
                "                         ROW_NUMBER() OVER ( PARTITION BY b.MOMUNIQUENUMBER ORDER BY NVL(a.MOMDOCUMENTTIME, a2.MOMDOCUMENTTIME) DESC NULLS LAST ) rn\n" +
                "                  FROM base_data b\n" +
                "                           LEFT JOIN applicant_data a ON b.MOMCRKMXID = a.MXID\n" +
                "                           LEFT JOIN applicant_data a2 ON b.KCMXID = a2.MOMGJKCMXID\n" +
                "                  WHERE 1 = 1)\n" +
                "   SELECT COUNT(1) COUNT\n" +
                "   FROM res_data b\n" +
                "   WHERE rn = 1\n" + condition;
    }

    private String measuringToolCheckSql(MeasuringToolQuery query) {
        String condition = measuringToolCheckCondition(query);
        return " with applicant_data as (select m.ID MXID,\n" +
                "                               m.MOMAPPLICANT,\n" +
                "                               m.MOMGJKCMXID,\n" +
                "                               g.MOMDOCUMENTTIME,\n" +
                "                               g.ID\n" +
                "                        FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB m\n" +
                "                                 LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB g ON m.PARENTID = g.ID\n" +
                "                        WHERE m.MOMDATASTATE = 0\n" +
                "                          AND (g.MOMDOCUMENTTYPE IN ('2', '4') OR m.MOMDISTRIBUTIONSTATUS = '2')\n" +
                "                          AND g.MOMWORKSHOPID = '3192aa47-9441-44ad-b494-87a3d17d3c9a'),\n" +
                "     base_data as (SELECT k.ID  KCID,\n" +
                "                          km.ID KCMXID,\n" +
                "                          km.MOMCRKMXID,\n" +
                "                          j.ID  TOOLID,\n" +
                "                          j.MOMMATERIALNAME,\n" +
                "                          j.MOMSPECIFICATION,\n" +
                "                          j.MOMMODELNUMBER,\n" +
                "                          j.MOMMATERIALCODE,\n" +
                "                          j.MOMMATERIALTYPE,\n" +
                "                          km.MOMUNIQUENUMBER,\n" +
                "                          km.MOMISSCRAPPED,\n" +
                "                          km.MOMLENDINGSTATUS,\n" +
                "                          km.VERIFICATIONDATE,\n" +
                "                          km.VALIDITYPERIOD,\n" +
                "                          km.IsSentForInspection,\n" +
                "                          km.MOMNOTES\n" +
                "                   FROM DGMOMPTDGMOMGLSYMGJGZKCMXB km\n" +
                "                            LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON km.PARENTID = k.ID\n" +
                "                            LEFT JOIN DGMOMPTDGMOMGLSYMGJGZJCXXB j ON j.ID = k.MOMTOOLINAID\n" +
                "                   WHERE km.MOMDATASTATE = 0\n" +
                "                     AND k.MOMWORKSHOPID = '3192aa47-9441-44ad-b494-87a3d17d3c9a'),     " +
                "     res_data AS (SELECT b.KCID,\n" +
                "                         b.KCMXID,\n" +
                "                         b.TOOLID,\n" +
                "                         b.MOMMATERIALNAME,\n" +
                "                         b.MOMSPECIFICATION,\n" +
                "                         b.MOMMODELNUMBER,\n" +
                "                         b.MOMMATERIALCODE,\n" +
                "                         b.MOMMATERIALTYPE,\n" +
                "                         b.MOMUNIQUENUMBER,\n" +
                "                         b.MOMISSCRAPPED,\n" +
                "                         b.MOMLENDINGSTATUS,\n" +
                "                         b.IsSentForInspection,\n" +
                "                         b.MOMNOTES,\n" +
                "                         b.VERIFICATIONDATE,\n" +
                "                         b.VALIDITYPERIOD,\n" +
                "                         NVL(a.MOMAPPLICANT, a2.MOMAPPLICANT)                                                                                     MOMAPPLICANT,\n" +
                "                         NVL(a.MOMDOCUMENTTIME, a2.MOMDOCUMENTTIME)                                                                               MOMDOCUMENTTIME,\n" +
                "                         ROW_NUMBER() OVER ( PARTITION BY b.MOMUNIQUENUMBER ORDER BY NVL(a.MOMDOCUMENTTIME, a2.MOMDOCUMENTTIME) DESC NULLS LAST ) rn\n" +
                "                  FROM base_data b\n" +
                "                           LEFT JOIN applicant_data a ON b.MOMCRKMXID = a.MXID\n" +
                "                           LEFT JOIN applicant_data a2 ON b.KCMXID = a2.MOMGJKCMXID\n" +
                "                  WHERE 1 = 1)\n" +
                "SELECT b.KCID,\n" +
                "       b.KCMXID,\n" +
                "       b.TOOLID,\n" +
                "       b.MOMMATERIALNAME,\n" +
                "       b.MOMSPECIFICATION,\n" +
                "       b.MOMMODELNUMBER,\n" +
                "       b.MOMMATERIALCODE,\n" +
                "       b.MOMMATERIALTYPE,\n" +
                "       b.MOMUNIQUENUMBER,\n" +
                "       b.MOMISSCRAPPED,\n" +
                "       b.MOMLENDINGSTATUS,\n" +
                "       b.IsSentForInspection,\n" +
                "       b.MOMNOTES,\n" +
                "       TO_CHAR(VERIFICATIONDATE, 'YYYY-MM-DD')           VERIFICATIONDATE,\n" +
                "       TO_CHAR(VALIDITYPERIOD, 'YYYY-MM-DD')             VALIDITYPERIOD,\n" +
                "       b.MOMAPPLICANT,\n" +
                "       TO_CHAR(MOMDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS') MOMDOCUMENTTIME\n" +
                "FROM res_data b\n" +
                "WHERE rn = 1 " + condition + "OFFSET (" + query.getPageNum() + " - 1) * " + query.getPageSize() + " ROWS FETCH NEXT " + query.getPageSize() + " ROWS ONLY ";

    }

    private String measuringToolCheckCondition(MeasuringToolQuery query) {
        String str = "";
        if (isNotEmpty(query.getMomMaterialName())) {
            str += "   AND b.MOMMATERIALNAME LIKE '%" + query.getMomMaterialName() + "%' ";
        }
        if (isNotEmpty(query.getMomSpecification())) {
            str += "   AND b.MOMSPECIFICATION LIKE '%" + query.getMomSpecification() + "%' ";
        }
        if (isNotEmpty(query.getMomModelNumber())) {
            str += "   AND b.MOMMODELNUMBER LIKE '%" + query.getMomModelNumber() + "%' ";
        }
        if (isNotEmpty(query.getMomMaterialCode())) {
            str += "   AND b.MOMMATERIALCODE LIKE '%" + query.getMomMaterialCode() + "%' ";
        }
        if (isNotEmpty(query.getMomUniqueNumber())) {
            str += "   AND b.MOMUNIQUENUMBER LIKE '%" + query.getMomUniqueNumber() + "%' ";
        }
        if (isNotEmpty(query.getMomIsScrapped())) {
            str += "   AND b.MOMISSCRAPPED = '" + query.getMomIsScrapped() + "' ";
        }
        if (isNotEmpty(query.getIsSentForInspection())) {
            str += "   AND b.ISSENTFORINSPECTION = '" + query.getIsSentForInspection() + "' ";
        }
        if (isNotEmpty(query.getValidityPeriod())) {
            str += "  AND TO_CHAR(b.VALIDITYPERIOD, 'YYYY-MM') = '" + query.getValidityPeriod() + "' ";
        }
        if (Boolean.TRUE.equals(query.getIsOverdue())) {
            str += "   AND TRUNC(b.VALIDITYPERIOD) <= TRUNC(SYSDATE) + 7 ";
        }
        return str;
    }

    private String getSendOverdueMsgToZYDFSql() {
        return " with base_data as (SELECT a.ID              MXID,\n" +
                "                          a.MOMMATERIALNAME,\n" +
                "                          a.MOMMATERIALCODE,\n" +
                "                          a.MOMAPPLICANT,\n" +
                "                          a.MOMASSIGNMENTGROUP,\n" +
                "                          a.MOMDOCUMENTTIME MOMDOCUMENTTIME,\n" +
                "                          a.HANDLEDBY\n" +
                "                   FROM (SELECT j.MOMMATERIALNAME,\n" +
                "                                j.MOMMATERIALCODE,\n" +
                "                                m.ID,\n" +
                "                                m.MOMAPPLICANT,\n" +
                "                                m.MOMASSIGNMENTGROUP,\n" +
                "                                g.MOMDOCUMENTTIME,\n" +
                "                                m.MOMLENDRETURNNUMBER,\n" +
                "                                m.MOMSCRAPQUANTITY,\n" +
                "                                m.MOMCREATEEDIT_LASTCHANGEDBY HANDLEDBY\n" +
                "                         FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB m\n" +
                "                                  LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB g ON m.PARENTID = g.ID\n" +
                "                                  LEFT JOIN DGMOMPTDGMOMGLSYMGJGZJCXXB j ON j.ID = m.MOMTOOLINAID\n" +
                "                                  LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON k.ID = m.MOMGJKCID\n" +
                "                                  LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCMXB km ON km.MOMCRKMXID = m.ID\n" +
                "                         WHERE m.MOMDATASTATE = 0\n" +
                "                           AND g.MOMWORKSHOPID = '3192aa47-9441-44ad-b494-87a3d17d3c9a'\n" +
                "                           AND (g.MOMDOCUMENTTYPE IN ('2', '4') OR m.MOMDISTRIBUTIONSTATUS = '2')\n" +
                "                           AND m.MOMBORROWINGSTATUS = '2'\n" +
                "                           AND nvl(m.MomIsSendMsg, '0') = '0'\n" +
                "                           AND TRUNC(g.MOMDOCUMENTTIME) <= TRUNC(SYSDATE) - 15\n" +
                "                         ORDER BY g.MOMDOCUMENTTIME DESC) a\n" +
                "                   WHERE a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY = 0),\n" +
                "     team_employee as (select b.MOMTEAMNAME,\n" +
                "                              u.NAME_CHS,\n" +
                "                              u.ID\n" +
                "                       from DGMOMPTDGMOMGLHQYBZGL b\n" +
                "                                left join DGMOMPTABOUTUSERS a on a.PARENTID = b.ID\n" +
                "                                left join GSPUSER u on u.ID = a.MOMEMPLOYEEID\n" +
                "                       where b.MOMASSOCIATEDFACTORY = '3192aa47-9441-44ad-b494-87a3d17d3c9a')\n" +
                "select b.MXID,\n" +
                "       b.MOMMATERIALNAME,\n" +
                "       b.MOMMATERIALCODE,\n" +
                "       b.MOMAPPLICANT,\n" +
                "       t.ID  MOMAPPLICANTID,\n" +
                "       b.HANDLEDBY,\n" +
                "       t1.ID HANDLEDBYID,\n" +
                "       TO_CHAR(b.MOMDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS') MOMDOCUMENTTIME\n" +
                "from base_data b\n" +
                "         left join team_employee t on b.MOMAPPLICANT = t.NAME_CHS\n" +
                "         left join team_employee t1 on b.HANDLEDBY = t1.NAME_CHS ";
    }


    /**
     * 处理目标库存：如果不存在则新建，否则累加数量
     */
    private String handleTargetInventory(ChangeLocationDto dto, IStandardLcp kcbLcp) {
        List<QueryInventoryVo> kcList = getBqlExecuter().executeSelectStatement(
                String.format(GJGZ_KC_SQL, dto.getKqId(), dto.getHwId(), dto.getToolId()),
                new BaseConvertToList<QueryInventoryVo>() {
                }
        );
        if (CollectionUtils.isEmpty(kcList)) {
            return createNewInventory(dto, kcbLcp);
        }
        QueryInventoryVo vo = kcList.get(0);
        if (dto.getKcId().equals(vo.getID())) {
            throw new IllegalArgumentException("不能换到相同库区，相同货位下！");
        }
        modifyInventory(vo.getID(), "MomPhysicalInventory", vo.getMomPhysicalInventory().add(dto.getNumber()), kcbLcp);
        return vo.getID();
    }

    /**
     * 新建一条库存数据
     */
    private String createNewInventory(ChangeLocationDto dto, IStandardLcp kcbLcp) {
        IEntityData kcData = kcbLcp.retrieveDefault();
        String newKcId = kcData.getID();
        ModifyChangeDetail kcChange = new ModifyChangeDetail(newKcId);
        kcChange.getPropertyChanges().put("MomPhysicalInventory", dto.getNumber());
        kcChange.getPropertyChanges().put("MomWorkShopId", dto.getWorkShopId());
        kcChange.getPropertyChanges().put("MomReservoirAreaId", association("MomReservoirAreaId", dto.getKqId()));
        kcChange.getPropertyChanges().put("MomWareHouseId", association("MomWareHouseId", dto.getCkId()));
        kcChange.getPropertyChanges().put("MomGoodSalLocationId", association("MomGoodSalLocationId", dto.getHwId()));
        kcChange.getPropertyChanges().put("MomToolinaId", association("MomToolinaId", dto.getToolId()));
        kcbLcp.modify(kcChange);
        return newKcId;
    }

    /**
     * 原库存数量清零
     */
    private void clearOriginalInventory(ChangeLocationDto dto, IStandardLcp kcbLcp) {
        ModifyChangeDetail change = new ModifyChangeDetail(dto.getKcId());
        change.getPropertyChanges().put("MomPhysicalInventory", BigDecimal.ZERO);
        change.getPropertyChanges().put("MomDataState", true);
        kcbLcp.modify(change);
    }

    /**
     * 更新库存明细表
     */
    private void updateInventoryDetail(String newKcId, String userName, String oldKcId) {
        String sql = String.format(GJGZ_UPDATEKCMX_SQL, newKcId, userName, oldKcId);
        getBqlExecuter().executeBqlStatement(sql);
    }

    /**
     * 公共方法：修改库存字段
     */
    private void modifyInventory(String kcId, String field, Object value, IStandardLcp kcbLcp) {
        ModifyChangeDetail change = new ModifyChangeDetail(kcId);
        change.getPropertyChanges().put(field, value);
        kcbLcp.modify(change);
    }

    /**
     * 构造关联对象
     */
    private AssociationInfo association(String key, String value) {
        AssociationInfo ass = new AssociationInfo();
        ass.setValue(key, value);
        return ass;
    }

    private Map<String, List<BasicInformationChildDto>> groupChildrenByKqIDAndWlID
            (List<BasicInformationChildDto> childList) {
        return childList.stream()
                .collect(Collectors.groupingBy(e -> e.getKqID() + e.getWlID()));
    }

    private void processChildGroup(List<BasicInformationChildDto> childGroup, BasicInformationDto
            basicInformationDto, IEntityData mainData, IStandardLcp gjgzcrkmxLcp, IStandardLcp gjgzkcbLcp, IStandardLcp
                                           gjgzkcmxbLcp, IStandardLcp jyhhLcp) throws Exception {
        int sum = childGroup.size();
        BasicInformationChildDto childDto = childGroup.get(0);
        String queryKCDataSql = queryKCDataSql(childDto, basicInformationDto.getCkID(), basicInformationDto.getShopId());
        List<KCDataInfoVo> kcDataList = getBqlExecuter().executeSelectStatement(queryKCDataSql, new BaseConvertToList<KCDataInfoVo>() {
        });
        // 获取库存数据
        BigDecimal momPhysicalInventory = BigDecimal.ZERO;
        String kcId = "";
        if (!CollectionUtils.isEmpty(kcDataList)) {
            momPhysicalInventory = kcDataList.get(0).getMOMPHYSICALINVENTORY();
            kcId = kcDataList.get(0).getID();
            List<String> momNumbers = childGroup.stream()
                    .map(BasicInformationChildDto::getMomUniqueNumber)
                    .filter(StringUtils::isNotBlank)  // Apache Commons Lang3
                    .collect(Collectors.toList());
            String format = String.format(KCMX_WYZCHECK_SQL, kcId, StringConvertUtil.listConvertInString(momNumbers));
            Object o = getBqlExecuter().executeScalar(format);
            if (o != null && Integer.valueOf(o.toString()) > 0) {
                throw new Exception("统一编号已经重复！");
            }
        } else {
            IEntityData kcData = gjgzkcbLcp.retrieveDefault();
            kcId = kcData.getID();
        }
        // 修改库存记录
        ModifyChangeDetail kcChange = new ModifyChangeDetail(kcId);
        kcChange.getPropertyChanges().put("MomPhysicalInventory", momPhysicalInventory.add(BigDecimal.valueOf(sum)));
        kcChange.getPropertyChanges().put("MomWorkShopId", basicInformationDto.getShopId());
        AssociationInfo kqAss = new AssociationInfo();
        kqAss.setValue("MomReservoirAreaId", childDto.getKqID());
        kcChange.getPropertyChanges().put("MomReservoirAreaId", kqAss);
        AssociationInfo ckAss = new AssociationInfo();
        ckAss.setValue("MomWareHouseId", basicInformationDto.getCkID());
        kcChange.getPropertyChanges().put("MomWareHouseId", ckAss);
        AssociationInfo hwAss = new AssociationInfo();
        hwAss.setValue("MomGoodSalLocationId", childDto.getHwID());
        kcChange.getPropertyChanges().put("MomGoodSalLocationId", hwAss);
        AssociationInfo wlAss = new AssociationInfo();
        wlAss.setValue("MomToolinaId", childDto.getWlID());
        kcChange.getPropertyChanges().put("MomToolinaId", wlAss);
        String finalKcId = kcId;
        childGroup.forEach(data ->
                {
                    try {
                        processSingleChild(data, mainData, finalKcId, gjgzcrkmxLcp, gjgzkcmxbLcp, jyhhLcp, basicInformationDto);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
        );
        gjgzkcbLcp.retrieve(kcId);
        gjgzkcbLcp.modify(kcChange);

    }


    private void processSingleChild(BasicInformationChildDto data, IEntityData mainData, String kcId, IStandardLcp
            gjgzcrkmxLcp, IStandardLcp gjgzkcmxbLcp, IStandardLcp jyhhLcp, BasicInformationDto basicInformationDto) throws
            Exception {
        IEntityData kcmxData = gjgzkcmxbLcp.retrieveDefault();
        ModifyChangeDetail kcmxChange = new ModifyChangeDetail(kcmxData.getID());
        if (basicInformationDto.getType() != null) {
            IEntityData ghData = jyhhLcp.retrieveDefault();
            ModifyChangeDetail ghChange = new ModifyChangeDetail(ghData.getID());
            ghChange.getPropertyChanges().put("ParentID", data.getChildId());
            ghChange.getPropertyChanges().put("MomReplaceReturnState", basicInformationDto.getType().equals("0") ? "0" : "1");
            AssociationInfo toolAss = new AssociationInfo();
            toolAss.setValue("MomToolinaId", data.getWlID());
            ghChange.getPropertyChanges().put("MomToolinaId", toolAss);
            ghChange.getPropertyChanges().put("MomReplacementTime", new Date());
            ghChange.getPropertyChanges().put("MomGJKCIdGH", data.getKcId());
            ghChange.getPropertyChanges().put("MomReplacement", data.getMomReplacement());
            ghChange.getPropertyChanges().put("MomReplaceReason", data.getReplaceReason());
            ghChange.getPropertyChanges().put("MomNumber", data.getMomNumber());
            AssociationInfo kqAss = new AssociationInfo();
            kqAss.setValue("MomReservoirAreaId", data.getKqID());
            AssociationInfo hwAss = new AssociationInfo();
            hwAss.setValue("MomGoodSalLocationId", data.getHwID());
            ghChange.getPropertyChanges().put("MomReservoirAreaId", kqAss);
            ghChange.getPropertyChanges().put("MomGoodSalLocationId", hwAss);
            ghChange.getPropertyChanges().put("MomWorkShopId", basicInformationDto.getShopId());
            ghChange.getPropertyChanges().put("MomKCMXId", kcmxData.getID());
            jyhhLcp.modify(ghChange);
            jyhhLcp.save();
        }
        // 创建子表变更集
        IEntityData childData = gjgzcrkmxLcp.retrieveDefault();
        ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
        childChange.getPropertyChanges().put("ParentID", mainData.getID());
        childChange.getPropertyChanges().put("MomToolinaId", createAssociation("MomToolinaId", data.getWlID()));
        childChange.getPropertyChanges().put("MomReservoirAreaId", createAssociation("MomReservoirAreaId", data.getKqID()));
        childChange.getPropertyChanges().put("MomGoodSalLocationId", createAssociation("MomGoodSalLocationId", data.getHwID()));
        childChange.getPropertyChanges().put("MomNumber", data.getMomNumber());
        childChange.getPropertyChanges().put("MomNotes", data.getMomNotes());
        childChange.getPropertyChanges().put("MomGJKCId", createAssociation("MomGJKCId", kcId));
        kcmxChange.getPropertyChanges().put("ParentID", kcId);
        kcmxChange.getPropertyChanges().put("MomUniqueNumber", data.getMomUniqueNumber());
        kcmxChange.getPropertyChanges().put("MomNumber", data.getMomNumber());
        kcmxChange.getPropertyChanges().put("MomLendingStatus", "1");
        childChange.getPropertyChanges().put("MomGJKCMXId", kcmxData.getID());
        gjgzkcmxbLcp.modify(kcmxChange);
        gjgzcrkmxLcp.modify(childChange);

    }

    private AssociationInfo createAssociation(String propertyName, String value) {
        AssociationInfo association = new AssociationInfo();
        association.setValue(propertyName, value);
        return association;
    }


    private ModifyChangeDetail updateMainChange(BasicInformationDto basicInformationDto, ModifyChangeDetail
            mainChange, String userName, String code) {
        mainChange.getPropertyChanges().put("MomApplicant", userName);
        mainChange.getPropertyChanges().put("MomDocumentStatus", "0");
        mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
        mainChange.getPropertyChanges().put("MomDocumentType", "0");
        mainChange.getPropertyChanges().put("MomType", basicInformationDto.getMomTypeNew());
        mainChange.getPropertyChanges().put("MomHandledBy", userName);
        mainChange.getPropertyChanges().put("MomNumber", code);
        mainChange.getPropertyChanges().put("MomWareHouseID", basicInformationDto.getCkID());
        mainChange.getPropertyChanges().put("MomWorkShopId", basicInformationDto.getShopId());
        mainChange.getPropertyChanges().put("MomNotes", basicInformationDto.getMomNotes());
        mainChange.getPropertyChanges().put("MomWareHouseName", basicInformationDto.getCkName());
        return mainChange;
    }

    private String getTeamGroupSql(String userId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT team.id ID,\n" +
                "       team.MOMTEAMNAME\n" +
                "FROM DGMOMPTDGMOMGLHQYBZGL team,\n" +
                "     DGMOMPTABOUTUSERS users,\n" +
                "     GSPUSER gusers\n" +
                "WHERE team.momdatastate = '0'\n" +
                "  AND team.id = users.PARENTID\n" +
                "  AND gusers.id = users.MOMEMPLOYEEID\n" +
                "  AND users.momdatastate = '0'\n" +
                "  AND users.MOMEMPLOYEEID = '" + userId + "' " +
                "  ORDER BY team.MOMCREATEEDIT_LASTCHANGEDBY ASC ");
        return sb.toString();
    }

    private String getJYHHListCountSql(ApplicationQuery applicationQuery) {
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        String filterStr = buildJYHHListConditions(applicationQuery);
        String sql = "  WITH JYHHB_SUM AS (SELECT PARENTID,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '0'\n" +
                "                                         AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                                         AND MOMPASSORNOTPASS IS NULL\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYREPLACEMENTNUMBER,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '1'\n" +
                "                                         AND MomIsReturn = '0'\n" +
                "                                         AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                                         AND MOMPASSORNOTPASS IS NULL\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYRETURNNUMBER,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '1'\n" +
                "                                         AND MomIsReturn = '0'\n" +
                "                                         AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYRETURNNUMBERTOTAL,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '2'\n" +
                "                                         AND MomIsScrapped = '0'\n" +
                "                                         AND MOMPASSORNOTPASS IS NULL\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYSCRAPPINGNUMBER,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '3'\n" +
                "                                         AND MOMPASSORNOTPASS IS NULL\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYXJNUMBER,\n" +
                "                         SUM(\n" +
                "                                  CASE\n" +
                "                                      WHEN MOMREPLACERETURNSTATE = '3'\n" +
                "                                          AND MOMPASSORNOTPASS IS NOT NULL\n" +
                "                                          THEN MOMNUMBER\n" +
                "                                      ELSE 0\n" +
                "                                      END\n" +
                "                          ) AS XJHANDLENUMBER\n" +
                "                  FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "                  WHERE MOMDATASTATE = 0\n" +
                "                  GROUP BY PARENTID)\n" +
                "SELECT COUNT(1) COUNT \n" +
                " FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB m\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB g   ON g.ID = m.PARENTID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZJCXXB j ON j.ID = m.MOMTOOLINAID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON k.ID = m.MOMGJKCID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCMXB km1  ON km1.ID = m.MOMGJKCMXID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCMXB km2  ON km2.MOMCRKMXID = m.ID\n" +
                "         LEFT JOIN JYHHB_SUM jy  ON jy.PARENTID = m.ID\n" +
                "WHERE m.MOMDATASTATE = 0\n" +
                "  AND m.MOMDISTRIBUTIONSTATUS = '2'\n" +
                "  AND g.MOMDOCUMENTSTATUS IN ('1', '2')\n" +
                "  AND g.MOMDOCUMENTTYPE = '2' " +
                "  AND g.MOMWORKSHOPID IN (" + defaultCJInfo + ")  " + filterStr;
        return sql;
    }

    private static boolean isNotEmpty(String str) {
        return str != null && !str.isEmpty();
    }

    private String getJYHHListSql(ApplicationQuery applicationQuery) {
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        String filterStr = buildJYHHListConditions(applicationQuery);
        String sql = "  WITH JYHHB_SUM AS (SELECT PARENTID,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '0'\n" +
                "                                         AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                                         AND MOMPASSORNOTPASS IS NULL\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYREPLACEMENTNUMBER,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '1'\n" +
                "                                         AND MomIsReturn = '0'\n" +
                "                                         AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                                         AND MOMPASSORNOTPASS IS NULL\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYRETURNNUMBER,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '1'\n" +
                "                                         AND MomIsReturn = '0'\n" +
                "                                         AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYRETURNNUMBERTOTAL,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '2'\n" +
                "                                         AND MomIsScrapped = '0'\n" +
                "                                         AND MOMPASSORNOTPASS IS NULL\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYSCRAPPINGNUMBER,\n" +
                "                         SUM(\n" +
                "                                 CASE\n" +
                "                                     WHEN MOMREPLACERETURNSTATE = '3'\n" +
                "                                         AND MOMPASSORNOTPASS IS NULL\n" +
                "                                         THEN MOMNUMBER\n" +
                "                                     ELSE 0\n" +
                "                                     END\n" +
                "                         ) AS APPLYXJNUMBER, \n" +
                "                         SUM(\n" +
                "                                  CASE\n" +
                "                                      WHEN MOMREPLACERETURNSTATE = '3'\n" +
                "                                          AND MOMPASSORNOTPASS IS NOT NULL\n" +
                "                                          THEN MOMNUMBER\n" +
                "                                      ELSE 0\n" +
                "                                      END\n" +
                "                          ) AS XJHANDLENUMBER\n" +
                "                  FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "                  WHERE MOMDATASTATE = 0\n" +
                "                  GROUP BY PARENTID)\n" +
                "SELECT m.ID                                                MXID,\n" +
                "       g.ID                                                MAINID,\n" +
                "       k.ID                                                KCID,\n" +
                "       j.ID                                                JID,\n" +
                "       j.MOMMATERIALNAME,\n" +
                "       j.MOMMATERIALCODE,\n" +
                "       j.MOMMATERIALTYPE,\n" +
                "       j.MOMSPECIFICATION,\n" +
                "       j.MOMMODELNUMBER,\n" +
                "       j.MOMUNIT,\n" +
                "       j.MOMTYPE,\n" +
                "       m.MOMNUMBER,\n" +
                "       TO_CHAR(g.MOMDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS') MOMDOCUMENTTIME,\n" +
                "       TO_CHAR(m.MOMRETURNTIME, 'YYYY-MM-DD HH24:MI:SS')   MOMRETURNTIME,\n" +
                "       m.MOMAPPLICANT,\n" +
                "       m.MOMASSIGNMENTGROUP,\n" +
                "       m.MOMCREATEEDIT_LASTCHANGEDBY                       MOMHANDLEDBY,\n" +
                "       m.MOMAPPLICATIONREASON,\n" +
                "       m.MOMREPLACERETURNSTATE,\n" +
                "       m.MOMLENDRETURNNUMBER,\n" +
                "       m.MOMSCRAPQUANTITY,\n" +
                "       m.MOMREPLACENUMBER,\n" +
                "       m.MomReservoirAreaId,\n" +
                "       m.MomGoodSalLocationId,\n" +
                "       m.MOMBORROWINGSTATUS,\n" +
                "       m.MOMNOTES,\n" +
                "       k.MOMPHYSICALINVENTORY,\n" +
                "       NVL(jy.APPLYREPLACEMENTNUMBER, 0)                   APPLYREPLACEMENTNUMBER,\n" +
                "       NVL(jy.APPLYRETURNNUMBER, 0)                        APPLYRETURNNUMBER,\n" +
                "       NVL(jy.APPLYSCRAPPINGNUMBER, 0)                     APPLYSCRAPPINGNUMBER,\n" +
                "       NVL(km1.MOMUNIQUENUMBER, km2.MOMUNIQUENUMBER)                            MOMUNIQUENUMBER,\n" +
                "       NVL(km1.ID,  km2.ID)                                         KCMXID,\n" +
                "       NVL(jy.APPLYRETURNNUMBERTOTAL, 0)                   APPLYRETURNNUMBERTOTAL,\n" +
                "       NVL(jy.APPLYXJNUMBER, 0)                            APPLYXJNUMBER,\n" +
                "       NVL(jy.XJHANDLENUMBER, 0)                           XJHANDLENUMBER \n" +
                " FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB m\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB g   ON g.ID = m.PARENTID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZJCXXB j ON j.ID = m.MOMTOOLINAID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON k.ID = m.MOMGJKCID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCMXB km1  ON km1.ID = m.MOMGJKCMXID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCMXB km2  ON km2.MOMCRKMXID = m.ID\n" +
                "         LEFT JOIN JYHHB_SUM jy  ON jy.PARENTID = m.ID\n" +
                "WHERE m.MOMDATASTATE = 0\n" +
                "  AND m.MOMDISTRIBUTIONSTATUS = '2'\n" +
                "  AND g.MOMDOCUMENTSTATUS IN ('1', '2')\n" +
                "  AND g.MOMDOCUMENTTYPE = '2' " +
                "  AND g.MOMWORKSHOPID IN (" + defaultCJInfo + ")  " + filterStr +
                "ORDER BY g.MOMDOCUMENTTIME DESC\n" +
                "OFFSET " + (applicationQuery.getCurrentPage() - 1) * applicationQuery.getPageSize() + " ROWS FETCH NEXT " + applicationQuery.getPageSize() + " ROWS ONLY";
        return sql;
    }


    private String buildJYHHListConditions(ApplicationQuery applicationQuery) {
        StringBuilder sb = new StringBuilder();
        if (applicationQuery.getMomBorrowingStatus() != null && !"".equals(applicationQuery.getMomBorrowingStatus())) {
            sb.append(" AND  m.MOMBORROWINGSTATUS = '" + applicationQuery.getMomBorrowingStatus() + "' ");
        }
        if (applicationQuery.getToolType() != null && !"".equals(applicationQuery.getToolType())) {
            sb.append(" AND  j.MOMTYPE LIKE '%" + applicationQuery.getMomApplicant() + "%' ");
        }
        if (applicationQuery.getMomMaterialName() != null && !"".equals(applicationQuery.getMomMaterialName())) {
            sb.append(" AND  j.MOMMATERIALNAME LIKE '%" + applicationQuery.getMomMaterialName() + "%' ");
        }
        if (applicationQuery.getMomSpecification() != null && !"".equals(applicationQuery.getMomSpecification())) {
            sb.append(" AND  j.MOMSPECIFICATION LIKE '%" + applicationQuery.getMomSpecification() + "%' ");
        }
        if (applicationQuery.getMomMaterialType() != null && !"".equals(applicationQuery.getMomMaterialType())) {
            sb.append(" AND j.MOMMATERIALTYPE LIKE '%" + applicationQuery.getMomMaterialType() + "%' ");
        }
        if (applicationQuery.getMomMaterialCode() != null && !"".equals(applicationQuery.getMomMaterialCode())) {
            sb.append(" AND j.MOMMATERIALCODE LIKE '%" + applicationQuery.getMomMaterialCode() + "%' ");
        }
        if (applicationQuery.getMomApplicant() != null && !"".equals(applicationQuery.getMomApplicant())) {
            sb.append(" AND m.MOMAPPLICANT = '" + applicationQuery.getMomApplicant() + "'");
        }
        if (applicationQuery.getMxId() != null && !"".equals(applicationQuery.getMxId())) {
            sb.append(" AND m.ID = '" + applicationQuery.getMxId() + "' ");
        }
        if (applicationQuery.getTeamGroup() != null && !"".equals(applicationQuery.getTeamGroup())) {
            sb.append(" AND m.MOMASSIGNMENTGROUP LIKE '%" + applicationQuery.getTeamGroup() + "%' ");
        }
        if (applicationQuery.getStartTime() != null && !"".equals(applicationQuery.getStartTime())) {
            sb.append(" AND g.MOMDOCUMENTTIME >= TO_DATE('" + applicationQuery.getStartTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (applicationQuery.getEndTime() != null && !"".equals(applicationQuery.getEndTime())) {
            sb.append(" AND g.MOMDOCUMENTTIME <= TO_DATE('" + applicationQuery.getEndTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (isNotEmpty(applicationQuery.getIsZero()) && "1".equals(applicationQuery.getIsZero())) {
            sb.append(" AND (NVL(jy.APPLYREPLACEMENTNUMBER, 0) > 0\n" +
                    "        OR NVL(jy.APPLYRETURNNUMBER, 0) > 0\n" +
                    "        OR NVL(jy.APPLYSCRAPPINGNUMBER, 0) > 0\n" +
                    "        OR NVL(jy.APPLYXJNUMBER, 0) > 0) ");
        }
        String returnStatus = applicationQuery.getReturnStatus();
        if (isNotEmpty(returnStatus)) {
            switch (returnStatus) {
                case "0":
                    sb.append(" AND m.MOMNUMBER = m.MOMLENDRETURNNUMBER + m.MOMSCRAPQUANTITY AND m.MOMNUMBER > 0 ");
                    break;
                case "1":
                    sb.append(" AND m.MOMLENDRETURNNUMBER + m.MOMSCRAPQUANTITY = 0 ");
                    break;
                case "2":
                    sb.append(" AND (m.MOMNUMBER > m.MOMLENDRETURNNUMBER + m.MOMSCRAPQUANTITY AND m.MOMLENDRETURNNUMBER + m.MOMSCRAPQUANTITY > 0) ");
                    break;
                default:
                    LogUtil.error("无效的returnStatus: " + returnStatus);
            }
        }
        return sb.toString();
    }

    private String queryStatus(String mainId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT count(1) TOTAL " +
                "   FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB " +
                "   WHERE PARENTID = '" + mainId + "' " +
                "   UNION ALL " +
                "   (SELECT count(1) TOTAL " +
                "   FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB " +
                "   WHERE PARENTID = '" + mainId + "' " +
                "   AND MOMDISTRIBUTIONSTATUS = '2') ");
        return sb.toString();
    }


    private String getApplicationListCountSql(ApplicationQuery applicationQuery) {
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        String filterStr = buildApplicationListFilter(applicationQuery);
        StringBuilder condition = new StringBuilder();
        String returnStatus = applicationQuery.getReturnStatus();
        if (isNotEmpty(returnStatus)) {
            switch (returnStatus) {
                case "0":
                    condition.append(" AND a.MOMNUMBER = a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY AND a.MOMNUMBER > 0 ");
                    break;
                case "1":
                    condition.append(" AND a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY = 0 ");
                    break;
                case "2":
                    condition.append(" AND (a.MOMNUMBER > a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY AND a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY > 0) ");
                    break;
                default:
                    LogUtil.error("无效的returnStatus: " + returnStatus);
            }
        }
        String selectColumns = "   COUNT(1) COUNT \n";
        String fromWhere = " FROM (SELECT m.ID                          MXID,\n" +
                "             g.ID                          MAINID,\n" +
                "             k.ID                          KCID,\n" +
                "             g.MOMNUMBER                   MOMCODENUMBER,\n" +
                "             j.MOMMATERIALNAME,\n" +
                "             j.MOMSPECIFICATION,\n" +
                "             j.MOMMODELNUMBER,\n" +
                "             j.MOMMATERIALCODE,\n" +
                "             j.MOMMATERIALTYPE,\n" +
                "             j.MOMUNIT,\n" +
                "             j.MOMTYPENEW,\n" +
                "             m.MOMDISTRIBUTIONSTATUS,\n" +
                "             m.MOMAPPLICANT,\n" +
                "             m.MOMASSIGNMENTGROUP,\n" +
                "             g.MOMDOCUMENTTIME,\n" +
                "             m.MOMNUMBER,\n" +
                "             m.MOMDISTRIBUTIONNUMBER,\n" +
                "             k.MOMPHYSICALINVENTORY,\n" +
                "             m.MOMNOTES,\n" +
                "             m.MOMRETURNTIME,\n" +
                "             m.MOMAPPLICATIONREASON,\n" +
                "             m.MOMBORROWINGSTATUS,\n" +
                "             m.MOMLENDRETURNNUMBER,\n" +
                "             m.MOMSCRAPQUANTITY,\n" +
                "             m.MOMREPLACENUMBER,\n" +
                "             m.MOMCREATEEDIT_LASTCHANGEDBY HANDLEDBY,\n" +
                "             km.MOMUNIQUENUMBER,\n" +
                "             km.ID KCMXID,\n" +
                "             (SELECT NVL(SUM(MOMNUMBER), 0)\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "              WHERE MOMDATASTATE = 0\n" +
                "                AND PARENTID = m.ID\n" +
                "                AND MOMREPLACERETURNSTATE = '0'\n" +
                "                AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                AND MOMPASSORNOTPASS IS NULL)        APPLYREPLACEMENTNUMBER,\n" +
                "             (SELECT NVL(SUM(MOMNUMBER), 0)\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "              WHERE MOMDATASTATE = 0\n" +
                "                AND PARENTID = m.ID\n" +
                "                AND MOMREPLACERETURNSTATE = '1'\n" +
                "                AND MomIsReturn = '0'\n" +
                "                AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                AND MOMPASSORNOTPASS IS NULL)        APPLYRETURNNUMBER,\n" +
                "             (SELECT NVL(SUM(MOMNUMBER), 0)\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "              WHERE MOMDATASTATE = 0\n" +
                "                AND PARENTID = m.ID\n" +
                "                AND MOMREPLACERETURNSTATE = '1'\n" +
                "                AND MomIsReturn = '0'\n" +
                "                AND InOrOutStatus NOT IN ('1', '2')) APPLYRETURNNUMBERTOTAL,\n" +
                "             (SELECT NVL(SUM(MOMNUMBER), 0)\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "              WHERE MOMDATASTATE = 0\n" +
                "                AND PARENTID = m.ID\n" +
                "                AND MOMREPLACERETURNSTATE = '2'\n" +
                "                AND MOMPASSORNOTPASS IS NULL)        APPLYSCRAPPINGNUMBER" +
                "      FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB m\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB g ON m.PARENTID = g.ID\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZJCXXB j ON j.ID = m.MOMTOOLINAID\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON k.ID = m.MOMGJKCID\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCMXB km ON km.MOMCRKMXID = m.ID " +
                "      WHERE m.MOMDATASTATE = 0 \n" +
                "        AND g.MOMWORKSHOPID IN (" + defaultCJInfo + ")  " +
                "        AND (g.MOMDOCUMENTTYPE IN ('2','4') OR m.MOMDISTRIBUTIONSTATUS = '2') " + filterStr +
                "   ORDER BY g.MOMDOCUMENTTIME DESC ) a WHERE 1=1 " + condition;

        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql;
    }

    private String getApplicationListSql(ApplicationQuery applicationQuery) {
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        String filterStr = buildApplicationListFilter(applicationQuery);
        StringBuilder condition = new StringBuilder();
        String returnStatus = applicationQuery.getReturnStatus();
        if (isNotEmpty(returnStatus)) {
            switch (returnStatus) {
                case "0":
                    condition.append(" AND a.MOMNUMBER = a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY AND a.MOMNUMBER > 0");
                    break;
                case "1":
                    condition.append(" AND a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY = 0 ");
                    break;
                case "2":
                    condition.append(" AND (a.MOMNUMBER > a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY AND a.MOMLENDRETURNNUMBER + a.MOMSCRAPQUANTITY > 0) ");
                    break;
                default:
                    LogUtil.error("无效的returnStatus: " + returnStatus);
            }
        }
        String selectColumns = "  a.MXID,\n" +
                "       a.MAINID,\n" +
                "       a.KCID,\n" +
                "       a.MOMCODENUMBER,\n" +
                "       a.MOMMATERIALNAME,\n" +
                "       a.MOMSPECIFICATION,\n" +
                "       a.MOMMODELNUMBER,\n" +
                "       a.MOMMATERIALCODE,\n" +
                "       a.MOMMATERIALTYPE,\n" +
                "       a.MOMUNIT,\n" +
                "       a.MOMTYPENEW,\n" +
                "       a.MOMDISTRIBUTIONSTATUS,\n" +
                "       a.MOMAPPLICANT,\n" +
                "       a.MOMASSIGNMENTGROUP,\n" +
                "       TO_CHAR(a.MOMDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS') MOMDOCUMENTTIME,\n" +
                "       a.MOMNUMBER,\n" +
                "       a.MOMDISTRIBUTIONNUMBER,\n" +
                "       a.MOMPHYSICALINVENTORY,\n" +
                "       a.MOMNOTES,\n" +
                "       TO_CHAR(a.MOMRETURNTIME, 'YYYY-MM-DD HH24:MI:SS')   MOMRETURNTIME,\n" +
                "       a.MOMAPPLICATIONREASON,\n" +
                "       a.MOMBORROWINGSTATUS,\n" +
                "       a.HANDLEDBY, \n" +
                "       a.MOMUNIQUENUMBER, \n" +
                "       a.KCMXID, \n" +
                "       a.MOMLENDRETURNNUMBER,\n" +
                "       a.MOMSCRAPQUANTITY,\n" +
                "       a.MOMREPLACENUMBER,\n" +
                "       a.APPLYREPLACEMENTNUMBER,\n" +
                "       a.APPLYRETURNNUMBER,\n" +
                "       a.APPLYRETURNNUMBERTOTAL,\n" +
                "       a.APPLYSCRAPPINGNUMBER";
        String fromWhere = "FROM (SELECT m.ID                          MXID,\n" +
                "             g.ID                          MAINID,\n" +
                "             k.ID                          KCID,\n" +
                "             g.MOMNUMBER                   MOMCODENUMBER,\n" +
                "             j.MOMMATERIALNAME,\n" +
                "             j.MOMSPECIFICATION,\n" +
                "             j.MOMMODELNUMBER,\n" +
                "             j.MOMMATERIALCODE,\n" +
                "             j.MOMMATERIALTYPE,\n" +
                "             j.MOMUNIT,\n" +
                "             j.MOMTYPENEW,\n" +
                "             m.MOMDISTRIBUTIONSTATUS,\n" +
                "             m.MOMAPPLICANT,\n" +
                "             m.MOMASSIGNMENTGROUP,\n" +
                "             g.MOMDOCUMENTTIME,\n" +
                "             m.MOMNUMBER,\n" +
                "             m.MOMDISTRIBUTIONNUMBER,\n" +
                "             k.MOMPHYSICALINVENTORY,\n" +
                "             m.MOMNOTES,\n" +
                "             m.MOMRETURNTIME,\n" +
                "             m.MOMAPPLICATIONREASON,\n" +
                "             m.MOMLENDRETURNNUMBER,\n" +
                "             m.MOMSCRAPQUANTITY,\n" +
                "             m.MOMREPLACENUMBER," +
                "             m.MOMBORROWINGSTATUS,\n" +
                "             m.MOMCREATEEDIT_LASTCHANGEDBY HANDLEDBY,\n" +
                "             NVL(km1.MOMUNIQUENUMBER, km2.MOMUNIQUENUMBER)       MOMUNIQUENUMBER,\n" +
                "             NVL(km1.ID, km2.ID)                                 KCMXID, \n" +
                "(SELECT NVL(SUM(MOMNUMBER), 0)\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "              WHERE MOMDATASTATE = 0\n" +
                "                AND PARENTID = m.ID\n" +
                "                AND MOMREPLACERETURNSTATE = '0'\n" +
                "                AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                AND MOMPASSORNOTPASS IS NULL)        APPLYREPLACEMENTNUMBER,\n" +
                "             (SELECT NVL(SUM(MOMNUMBER), 0)\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "              WHERE MOMDATASTATE = 0\n" +
                "                AND PARENTID = m.ID\n" +
                "                AND MOMREPLACERETURNSTATE = '1'\n" +
                "                AND MomIsReturn = '0'\n" +
                "                AND InOrOutStatus NOT IN ('1', '2')\n" +
                "                AND MOMPASSORNOTPASS IS NULL)        APPLYRETURNNUMBER,\n" +
                "             (SELECT NVL(SUM(MOMNUMBER), 0)\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "              WHERE MOMDATASTATE = 0\n" +
                "                AND PARENTID = m.ID\n" +
                "                AND MOMREPLACERETURNSTATE = '1'\n" +
                "                AND MomIsReturn = '0'\n" +
                "                AND InOrOutStatus NOT IN ('1', '2')) APPLYRETURNNUMBERTOTAL,\n" +
                "             (SELECT NVL(SUM(MOMNUMBER), 0)\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZJYHHB\n" +
                "              WHERE MOMDATASTATE = 0\n" +
                "                AND PARENTID = m.ID\n" +
                "                AND MOMREPLACERETURNSTATE = '2'\n" +
                "                AND MOMPASSORNOTPASS IS NULL)        APPLYSCRAPPINGNUMBER" +
                "      FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB m\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB g ON m.PARENTID = g.ID\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZJCXXB j ON j.ID = m.MOMTOOLINAID\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON k.ID = m.MOMGJKCID\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCMXB km1 ON km1.ID = m.MOMGJKCMXID\n" +
                "               LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCMXB km2 ON km2.MOMCRKMXID = m.ID \n" +
                "      WHERE m.MOMDATASTATE = 0 \n" +
                "        AND g.MOMWORKSHOPID IN (" + defaultCJInfo + ")  " +
                "        AND (g.MOMDOCUMENTTYPE IN ('2','4') OR m.MOMDISTRIBUTIONSTATUS = '2') " + filterStr +
                "   ORDER BY g.MOMDOCUMENTTIME DESC ) a where 1=1 " + condition;
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", applicationQuery.getCurrentPage(), applicationQuery.getPageSize());
        return sql;
    }

    private String buildApplicationListFilter(ApplicationQuery applicationQuery) {
        StringBuilder sb = new StringBuilder();
        if (applicationQuery.getCodeNumber() != null && !"".equals(applicationQuery.getCodeNumber())) {
            sb.append(" AND g.MOMNUMBER LIKE '%" + applicationQuery.getCodeNumber() + "%' ");
        }
        if (applicationQuery.getMomUniqueNumber() != null && !"".equals(applicationQuery.getMomUniqueNumber())) {
            sb.append(" AND km.MOMUNIQUENUMBER LIKE '%" + applicationQuery.getMomUniqueNumber() + "%' ");
        }
        if (applicationQuery.getMomMaterialType() != null && !"".equals(applicationQuery.getMomMaterialType())) {
            sb.append(" AND j.MOMMATERIALTYPE LIKE '%" + applicationQuery.getMomMaterialType() + "%' ");
        }
        if (applicationQuery.getMomMaterialCode() != null && !"".equals(applicationQuery.getMomMaterialCode())) {
            sb.append(" AND j.MOMMATERIALCODE LIKE '%" + applicationQuery.getMomMaterialCode() + "%' ");
        }
        if (applicationQuery.getMomSpecification() != null && !"".equals(applicationQuery.getMomSpecification())) {
            sb.append(" AND j.MOMSPECIFICATION LIKE '%" + applicationQuery.getMomSpecification() + "%' ");
        }
        if (applicationQuery.getMomMaterialName() != null && !"".equals(applicationQuery.getMomMaterialName())) {
            sb.append(" AND j.MOMMATERIALNAME LIKE '%" + applicationQuery.getMomMaterialName() + "%' ");
        }
        if (applicationQuery.getMomApplicant() != null && !"".equals(applicationQuery.getMomApplicant())) {
            sb.append(" AND m.MOMAPPLICANT = '" + applicationQuery.getMomApplicant() + "' ");
        }
        if (applicationQuery.getTeamGroup() != null && !"".equals(applicationQuery.getTeamGroup())) {
            sb.append(" AND m.MOMASSIGNMENTGROUP LIKE '%" + applicationQuery.getTeamGroup() + "%' ");
        }
        if (applicationQuery.getMomApplicationReason() != null && !"".equals(applicationQuery.getMomApplicationReason())) {
            sb.append(" AND m.MOMAPPLICATIONREASON LIKE '%" + applicationQuery.getMomApplicationReason() + "%' ");
        }
        if (applicationQuery.getDocStatus() != null && !"".equals(applicationQuery.getDocStatus())) {
            sb.append(" AND m.MOMDISTRIBUTIONSTATUS = '" + applicationQuery.getDocStatus() + "' ");
        }
        if (applicationQuery.getMomBorrowingStatus() != null && !"".equals(applicationQuery.getMomBorrowingStatus())) {
            sb.append(" AND m.MOMBORROWINGSTATUS = '" + applicationQuery.getMomBorrowingStatus() + "' ");
        }
        if (applicationQuery.getStartTime() != null && !"".equals(applicationQuery.getStartTime())) {
            sb.append(" AND g.MOMDOCUMENTTIME >= TO_DATE('" + applicationQuery.getStartTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (applicationQuery.getEndTime() != null && !"".equals(applicationQuery.getEndTime())) {
            sb.append(" AND g.MOMDOCUMENTTIME <= TO_DATE('" + applicationQuery.getEndTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        return sb.toString();
    }

    private String getKCListCountSql(KCDataQuery kcDataQuery) {
        StringBuilder sb = new StringBuilder();
        String getQueryConditions = getQueryConditions(kcDataQuery);
        String getMainSql = getMainSql(kcDataQuery);
        getMainSql += " SELECT COUNT(1) COUNT\n" +
                " FROM main_data res\n" +
                " WHERE 1 = 1";
        sb.append(getMainSql + getQueryConditions);
        return sb.toString();
    }

    private String getKCListSql(KCDataQuery kcDataQuery) {
        StringBuilder sb = new StringBuilder();
        String getQueryConditions = getQueryConditions(kcDataQuery);
        String getMainSql = getMainSql(kcDataQuery);
        getMainSql += " SELECT res.KID,\n" +
                "       res.JID,\n" +
                "       res.MOMMATERIALCODE,\n" +
                "       res.MOMMATERIALNAME,\n" +
                "       res.MOMMATERIALTYPE,\n" +
                "       res.MOMMODELNUMBER,\n" +
                "       res.MOMSPECIFICATION,\n" +
                "       res.MOMTYPE,\n" +
                "       res.MOMUNIT,\n" +
                "       res.MOMTYPENEW,\n" +
                "       NVL(res.MOMPHYSICALINVENTORY, 0) AS MOMPHYSICALINVENTORY,\n" +
                "       res.HWID,\n" +
                "       res.MOMGOODSALLOCATION,\n" +
                "       res.MOMWAREHOUSEID,\n" +
                "       res.MOMRESERVOIRAREAID,\n" +
                "       res.MOMRESERVOIRAREANAME,\n" +
                "       res.MOMINVENTORYALERT,\n" +
                "       res.LASTCHANGEDBY,\n" +
                "       TO_CHAR(res.MOMZXRKDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS') MOMZXRKDOCUMENTTIME,\n" +
                "       TO_CHAR(res.MOMZXCKDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS') MOMZXCKDOCUMENTTIME,\n" +
                "       res.MOMZXRKNUMBER,\n" +
                "       res.MOMZXCKNUMBER,\n" +
                "       res.MOMLJRKNUMBER,\n" +
                "       res.MOMLJCKNUMBER\n" +
                " FROM main_data res\n" +
                " WHERE 1 = 1";
        sb.append(getMainSql + getQueryConditions);
        if (kcDataQuery.getIsSort() != null && kcDataQuery.getIsSort()) {
            sb.append(" ORDER BY ");
            if ((kcDataQuery.getLastRKTimeSort() != null && !"".equals(kcDataQuery.getLastRKTimeSort())) && (kcDataQuery.getLastCKTimeSort() == null || "".equals(kcDataQuery.getLastCKTimeSort()))) {
                sb.append(" NVL(res.MOMZXRKDOCUMENTTIME, TO_DATE('2024-01-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS')) " + kcDataQuery.getLastRKTimeSort() + " ");
            } else if ((kcDataQuery.getLastCKTimeSort() != null && !"".equals(kcDataQuery.getLastCKTimeSort())) && (kcDataQuery.getLastRKTimeSort() == null || "".equals(kcDataQuery.getLastRKTimeSort()))) {
                sb.append(" NVL(res.MOMZXCKDOCUMENTTIME, TO_DATE('2024-01-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS')) " + kcDataQuery.getLastCKTimeSort() + " ");
            } else {
                sb.append(" NVL(res.MOMZXRKDOCUMENTTIME, TO_DATE('2024-01-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS')) " + kcDataQuery.getLastRKTimeSort() + " ," +
                        " NVL(res.MOMZXCKDOCUMENTTIME, TO_DATE('2024-01-01 00:00:00', 'YYYY-MM-DD HH24:MI:SS')) " + kcDataQuery.getLastCKTimeSort() + " ");
            }
        }
        sb.append(" OFFSET (" + kcDataQuery.getCurrentPage() + " - 1) * " +
                kcDataQuery.getPageSize() + " ROWS FETCH NEXT " + kcDataQuery.getPageSize() + " ROWS ONLY ");
        return sb.toString();
    }

    private String getMainSql(KCDataQuery kcDataQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" WITH latest_rk_time AS (SELECT g.MOMTOOLINAID         AS JID,\n" +
                "                               g.MOMGJKCID               kcId,\n" +
                "                               MAX(m.MOMDOCUMENTTIME) AS MOMZXRKDOCUMENTTIME\n" +
                "                        FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                                 LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m\n" +
                "                                           ON g.PARENTID = m.ID\n" +
                "                        WHERE g.MOMDATASTATE = 0\n" +
                "                          AND m.MOMDATASTATE = 0\n" +
                "                          AND m.MOMDOCUMENTTYPE = '0'\n" +
                "                        GROUP BY g.MomGJKCId, g.MOMTOOLINAID),\n" +
                "     latest_ck_time AS (SELECT g.MOMTOOLINAID         AS JID,\n" +
                "                               g.MOMGJKCID               kcId,\n" +
                "                               MAX(m.MOMDOCUMENTTIME) AS MOMZXCKDOCUMENTTIME\n" +
                "                        FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                                 LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m\n" +
                "                                           ON g.PARENTID = m.ID\n" +
                "                        WHERE g.MOMDATASTATE = 0\n" +
                "                          AND m.MOMDATASTATE = 0\n" +
                "                          AND (m.MOMDOCUMENTTYPE = '1' OR m.MOMDOCUMENTTYPE = '2')\n" +
                "                        GROUP BY g.MomGJKCId, g.MOMTOOLINAID),\n" +
                "     latest_rk_number AS (SELECT NVL(t.MOMNUMBER, 0) MOMZXRKNUMBER,\n" +
                "                                 t.MOMTOOLINAID,\n" +
                "                                 t.MOMGJKCID         kcId\n" +
                "                          FROM (SELECT NVL(g.MOMNUMBER, 0)                                                                                   MOMNUMBER,\n" +
                "                                       g.MomGJKCId,\n" +
                "                                       g.MOMTOOLINAID,\n" +
                "                                       row_number() over (partition by g.MomGJKCId, g.MOMTOOLINAID order by g.MOMCREATEEDIT_CREATEDON desc ) rn\n" +
                "                                FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                                         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "                                WHERE g.MOMDATASTATE = 0\n" +
                "                                  AND m.MOMDATASTATE = 0\n" +
                "                                  AND m.MOMDOCUMENTTYPE = '0') t\n" +
                "                          WHERE t.rn = 1),\n" +
                "     latest_ck_number AS (SELECT NVL(t.MOMNUMBER, 0) MOMZXCKNUMBER,\n" +
                "                                 t.MOMTOOLINAID,\n" +
                "                                 t.MOMGJKCID         kcId\n" +
                "                          FROM (SELECT NVL(g.MOMNUMBER, 0)                                                                                   MOMNUMBER,\n" +
                "                                       g.MomGJKCId,\n" +
                "                                       g.MOMTOOLINAID,\n" +
                "                                       row_number() over (partition by g.MomGJKCId, g.MOMTOOLINAID order by g.MOMCREATEEDIT_CREATEDON desc ) rn\n" +
                "                                FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                                         LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "                                WHERE g.MOMDATASTATE = 0\n" +
                "                                  AND m.MOMDATASTATE = 0\n" +
                "                                  AND (m.MOMDOCUMENTTYPE = '1' OR m.MOMDOCUMENTTYPE = '2')) t\n" +
                "                          WHERE t.rn = 1),\n" +
                "     latest_ljrk_number AS (SELECT SUM(g.MOMNUMBER)  MOMLJRKNUMBER,\n" +
                "                                   g.MOMTOOLINAID AS JID,\n" +
                "                                   g.MOMGJKCID       kcId\n" +
                "                            FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                                     LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "                            WHERE g.MOMDATASTATE = 0\n" +
                "                              AND m.MOMDATASTATE = 0\n" +
                "                              AND m.MOMDOCUMENTTYPE = '0'\n" +
                "                            GROUP BY g.MomGJKCId, g.MOMTOOLINAID),\n" +
                "     latest_ljck_number AS (SELECT SUM(g.MOMNUMBER)  MOMLJCKNUMBER,\n" +
                "                                   g.MOMTOOLINAID AS JID,\n" +
                "                                   g.MOMGJKCID       kcId\n" +
                "                            FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                                     LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "                            WHERE g.MOMDATASTATE = 0\n" +
                "                              AND m.MOMDATASTATE = 0\n" +
                "                              AND (m.MOMDOCUMENTTYPE = '1' OR\n" +
                "                                   (m.MOMDOCUMENTTYPE = '2' AND g.MOMDISTRIBUTIONSTATUS = '2' AND\n" +
                "                                    g.MOMREPLACERETURNSTATE = '0'))\n" +
                "                            GROUP BY g.MomGJKCId, g.MOMTOOLINAID),\n" +
                "-- 主数据查询（包含所有关联表和过滤条件）\n" +
                "     main_data AS (SELECT k.ID                                                      KID,\n" +
                "                          j.ID                                                      JID,\n" +
                "                          j.MOMMATERIALCODE,\n" +
                "                          j.MOMMATERIALNAME,\n" +
                "                          j.MOMMATERIALTYPE,\n" +
                "                          j.MOMMODELNUMBER,\n" +
                "                          j.MOMSPECIFICATION,\n" +
                "                          j.MOMTYPE,\n" +
                "                          j.MOMUNIT,\n" +
                "                          j.MOMTYPENEW,\n" +
                "                          k.MOMPHYSICALINVENTORY,\n" +
                "                          h.ID                                                      HWID,\n" +
                "                          h.MOMGOODSALLOCATION,\n" +
                "                          k.MOMWAREHOUSEID,\n" +
                "                          k.MOMRESERVOIRAREAID,\n" +
                "                          q.MOMRESERVOIRAREANAME,\n" +
                "                          k.MOMWORKSHOPID,\n" +
                "                          k.MOMINVENTORYALERT,\n" +
                "                          k.MOMCREATEEDIT_LASTCHANGEDBY                             LASTCHANGEDBY,\n" +
                "                          lrt.MOMZXRKDOCUMENTTIME,\n" +
                "                          lct.MOMZXCKDOCUMENTTIME,\n" +
                "                          lrn.MOMZXRKNUMBER,\n" +
                "                          lcn.MOMZXCKNUMBER,\n" +
                "                          ljrn.MOMLJRKNUMBER,\n" +
                "                          ljcn.MOMLJCKNUMBER\n" +
                "                   FROM DGMOMPTDGMOMGLSYMGJGZJCXXB j\n" +
                "                            LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON k.MOMTOOLINAID = j.ID AND k.MOMDATASTATE = 0\n" +
                "                            LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX h ON h.ID = k.MOMGOODSALLOCATIONID\n" +
                "                            LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON q.ID = k.MOMRESERVOIRAREAID\n" +
                "                            LEFT JOIN latest_rk_time lrt ON lrt.kcId = k.ID\n" +
                "                            LEFT JOIN latest_ck_time lct ON lct.kcId = k.ID\n" +
                "                            LEFT JOIN latest_rk_number lrn ON lrn.kcId = k.ID\n" +
                "                            LEFT JOIN latest_ck_number lcn ON lcn.kcId = k.ID\n" +
                "                            LEFT JOIN latest_ljrk_number ljrn ON ljrn.kcId = k.ID\n" +
                "                            LEFT JOIN latest_ljck_number ljcn ON ljcn.kcId = k.ID\n" +
                "                   WHERE j.MOMDATASTATE = 0\n" +
                "                     AND j.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "'\n" +
                "                   )\n");
        return sb.toString();
    }

    private String getQueryConditions(KCDataQuery kcDataQuery) {
        StringBuilder sb = new StringBuilder();
        if (kcDataQuery.getIsZero() != null && !"".equals(kcDataQuery.getIsZero()) && kcDataQuery.getIsZero().equals("1")) {
            sb.append(" AND NVL(res.MOMPHYSICALINVENTORY,0) > 0 ");
        }
        if (kcDataQuery.getRkStartTime() != null && !"".equals(kcDataQuery.getRkStartTime())) {
            sb.append(" AND res.MOMZXRKDOCUMENTTIME >= to_date('" + kcDataQuery.getRkStartTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (kcDataQuery.getRkEndTime() != null && !"".equals(kcDataQuery.getRkEndTime())) {
            sb.append(" AND res.MOMZXRKDOCUMENTTIME <= to_date('" + kcDataQuery.getRkEndTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (kcDataQuery.getCkId() != null && !"".equals(kcDataQuery.getCkId())) {
            sb.append(" AND res.MOMWAREHOUSEID = '" + kcDataQuery.getCkId() + "' ");
        }
        if (kcDataQuery.getType() != null && kcDataQuery.getType().equals("ck")) {
            if (kcDataQuery.getMomModelNumber() != null && !"".equals(kcDataQuery.getMomModelNumber())) {
                sb.append(" AND (res.MOMMODELNUMBER LIKE '%" + kcDataQuery.getMomModelNumber() + "%' " +
                        " OR res.MOMMATERIALTYPE LIKE '%" + kcDataQuery.getMomModelNumber() + "%' " +
                        " OR res.MOMMATERIALNAME LIKE '%" + kcDataQuery.getMomModelNumber() + "%' " +
                        " OR res.MOMMATERIALCODE LIKE '%" + kcDataQuery.getMomModelNumber() + "%' " +
                        " OR res.MOMSPECIFICATION LIKE '%" + kcDataQuery.getMomModelNumber() + "%') ");
            }
        } else {
            if (kcDataQuery.getMomModelNumber() != null && !"".equals(kcDataQuery.getMomModelNumber())) {
                sb.append("  AND res.MOMMODELNUMBER LIKE '%" + kcDataQuery.getMomModelNumber() + "%'  ");
            }
            if (kcDataQuery.getMomMaterialName() != null && !"".equals(kcDataQuery.getMomMaterialName())) {
                sb.append(" AND res.MOMMATERIALNAME LIKE '%" + kcDataQuery.getMomMaterialName() + "%' ");
            }
            if (kcDataQuery.getMomMaterialType() != null && !"".equals(kcDataQuery.getMomMaterialType())) {
                sb.append(" AND res.MOMMATERIALTYPE LIKE '%" + kcDataQuery.getMomMaterialType() + "%' ");
            }
            if (kcDataQuery.getMomTypeNew() != null && !"".equals(kcDataQuery.getMomTypeNew())) {
                sb.append(" AND res.MOMTYPENEW = '" + kcDataQuery.getMomTypeNew() + "' ");
            }
            if (kcDataQuery.getMomMaterialCode() != null && !"".equals(kcDataQuery.getMomMaterialCode())) {
                sb.append(" AND res.MOMMATERIALCODE LIKE '%" + kcDataQuery.getMomMaterialCode() + "%' ");
            }
            if (kcDataQuery.getHwName() != null && !"".equals(kcDataQuery.getHwName())) {
                sb.append(" AND res.MOMGOODSALLOCATION LIKE '%" + kcDataQuery.getHwName() + "%' ");
            }
            if (kcDataQuery.getMomType() != null && !"".equals(kcDataQuery.getMomType())) {
                sb.append(" AND res.MOMTYPE IN (" + kcDataQuery.getMomType() + ") ");
            }
        }
        return sb.toString();
    }

    private String splicingChildQuery(KCDataQuery kcDataQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append("       NVL((SELECT t.MOMNUMBER\n" +
                "            FROM (SELECT g.MOMNUMBER\n" +
                "                  FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                           LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "                  WHERE g.MOMDATASTATE = 0\n" +
                "                    AND m.MOMDATASTATE = 0\n" +
                "                    AND m.MOMDOCUMENTTYPE = '0'\n" +
                "                    AND g.MOMTOOLINAID = res.JID\n" +
                "                    AND g.MOMGJKCID = res.KID\n" +
                "                    AND m.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "' \n" +
                "                  ORDER BY m.MOMDOCUMENTTIME DESC) t\n" +
                "            WHERE ROWNUM = 1), 0)       MOMZXRKNUMBER,\n" +
                "       (SELECT TO_CHAR(t.MOMDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS')\n" +
                "        FROM (SELECT m.MOMDOCUMENTTIME\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                       LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "              WHERE g.MOMDATASTATE = 0\n" +
                "                AND m.MOMDATASTATE = 0\n" +
                "                AND m.MOMDOCUMENTTYPE = '0'\n" +
                "                AND g.MOMTOOLINAID = res.JID\n" +
                "                AND g.MOMGJKCID = res.KID\n" +
                "                AND m.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "'\n" +
                "              ORDER BY m.MOMDOCUMENTTIME DESC) t\n" +
                "        WHERE ROWNUM = 1)                                                       MOMZXRKDOCUMENTTIME," +
                "       (SELECT TO_CHAR(t.MOMDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS')\n" +
                "        FROM (SELECT m.MOMDOCUMENTTIME\n" +
                "              FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                       LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "              WHERE g.MOMDATASTATE = 0\n" +
                "                AND m.MOMDATASTATE = 0\n" +
                "                AND (m.MOMDOCUMENTTYPE = '1' OR m.MOMDOCUMENTTYPE = '2')\n" +
                "                AND g.MOMTOOLINAID = res.JID\n" +
                "                AND g.MOMGJKCID = res.KID\n" +
                "                AND m.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "' \n" +
                "              ORDER BY m.MOMDOCUMENTTIME DESC) t\n" +
                "        WHERE ROWNUM = 1)               MOMZXCKDOCUMENTTIME,\n" +
                "       NVL((SELECT t.MOMNUMBER\n" +
                "            FROM (SELECT g.MOMNUMBER\n" +
                "                  FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                           LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "                  WHERE g.MOMDATASTATE = 0\n" +
                "                    AND m.MOMDATASTATE = 0\n" +
                "                    AND (m.MOMDOCUMENTTYPE = '1' OR m.MOMDOCUMENTTYPE = '2')\n" +
                "                    AND g.MOMTOOLINAID = res.JID\n" +
                "                    AND g.MOMGJKCID = res.KID\n" +
                "                    AND m.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "' \n" +
                "                  ORDER BY m.MOMDOCUMENTTIME DESC) t\n" +
                "            WHERE ROWNUM = 1), 0)       MOMZXCKNUMBER,\n" +
                "       (SELECT NVL(SUM(m.MOMNUMBER - m.MOMDISTRIBUTIONNUMBER), 0) DISTRIBUTEDNUMBER\n" +
                "        FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB m\n" +
                "                 LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB g ON g.ID = m.PARENTID\n" +
                "        WHERE m.MOMDATASTATE = 0\n" +
                "          AND g.MOMDOCUMENTSTATUS IN ('1', '2')\n" +
                "          AND g.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "' \n" +
                "          AND (g.MOMDOCUMENTTYPE = '2' OR m.MOMDISTRIBUTIONSTATUS = '2')\n" +
                "          AND m.MOMGJKCID = res.KID)    DISTRIBUTEDNUMBER,\n" +
                "       NVL((SELECT SUM(g.MOMNUMBER) MOMLJRKNUMBER\n" +
                "            FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                     LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "            WHERE g.MOMDATASTATE = 0\n" +
                "              AND m.MOMDATASTATE = 0\n" +
                "              AND m.MOMDOCUMENTTYPE = '0'\n" +
                "              AND g.MOMTOOLINAID = res.JID\n" +
                "              AND g.MOMGJKCID = res.KID\n" +
                "              AND m.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "' \n" +
                "           ), 0)                        MOMLJRKNUMBER,\n" +
                "       NVL((SELECT SUM(g.MOMNUMBER) MOMLJCKNUMBER\n" +
                "            FROM DGMOMPTDGMOMGLSYMGJGZCRKMXB g\n" +
                "                     LEFT JOIN DGMOMPTDGMOMGLSYMGJGZCRKB m ON g.PARENTID = m.ID\n" +
                "            WHERE g.MOMDATASTATE = 0\n" +
                "                AND m.MOMDATASTATE = 0\n" +
                "                AND ( m.MOMDOCUMENTTYPE = '1' OR ( m.MOMDOCUMENTTYPE = '2' AND g.MOMDISTRIBUTIONSTATUS = '2' AND g.MOMREPLACERETURNSTATE = '0' ) ) \n" +
                "                AND g.MOMTOOLINAID = res.JID\n" +
                "                AND g.MOMGJKCID = res.KID\n" +
                "                AND m.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "' \n" +
                "           ), 0)                        MOMLJCKNUMBER ");
        return sb.toString();
    }

    private String insertRKDataSql(BasicInformationChildDto child, String ckId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" INSERT INTO DGMOMPTDGMOMGLSYMGJGZKCB (ID,MOMPHYSICALINVENTORY,MOMRESERVOIRAREAID,MOMWAREHOUSEID,MOMGOODSALLOCATIONID,MOMTOOLINAID,MOMDATASTATE,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_LASTCHANGEDBY,MOMCREATEEDIT_LASTCHANGEDON) " +
                "VALUES ('" + child.getKcId() + "'," + child.getMomNumber() + ",'" + child.getKqID() + "','" + ckId + "','" + child.getHwID() + "','" + child.getWlID() + "',0,'SYM',SYSDATE,'SYM',SYSDATE) ");
        return sb.toString();
    }

    private String updateKCNumberSql(KCDataInfoVo kcDataInfoVo, BigDecimal momNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE  " +
                "    DGMOMPTDGMOMGLSYMGJGZKCB  " +
                " SET MOMPHYSICALINVENTORY = " + kcDataInfoVo.getMOMPHYSICALINVENTORY().add(momNumber) + " " +
                " WHERE ID = '" + kcDataInfoVo.getID() + "' ");
        return sb.toString();
    }

    private String queryKCDataSql(BasicInformationChildDto child, String ckID, String cjId) {

        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                "  ID,MOMPHYSICALINVENTORY  " +
                "FROM DGMOMPTDGMOMGLSYMGJGZKCB  " +
                "WHERE MOMDATASTATE = 0  " +
                "  AND MOMWAREHOUSEID = '" + ckID + "'  " +
                "  AND MOMRESERVOIRAREAID = '" + child.getKqID() + "'  " +
                "  AND MOMTOOLINAID = '" + child.getWlID() + "' " +
                "  AND MomWorkShopId = '" + cjId + "'");
        if (child.getHwID() != null && !"".equals(child.getWlID())) {
            sb.append("  AND MOMGOODSALLOCATIONID = '" + child.getHwID() + "' ");
        }
        return sb.toString();
    }

    private String saveRKChildDataSql(BasicInformationChildDto child, String id) {
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE DGMOMPTDGMOMGLSYMGJGZCRKMXB  " +
                "    SET ID = '" + UUID.randomUUID().toString() + "',  " +
                "    PARENTID = '" + id + "',  " +
                "    MomToolinaId = '" + child.getWlID() + "',  " +
                "    MomReservoirAreaId = '" + child.getKqID() + "',  " +
                "    MomGoodsalLocationId = '" + child.getHwID() + "',  " +
                "    MomNumber = '" + child.getMomNumber() + "',  " +
                "    MomGJKCId = '" + child.getKcId() + "',  " +
                "    MomNotes = '" + child.getMomNotes() + "',  " +
                "    MOMCREATEEDIT_CREATEDBY = 'sym',  " +
                "    MOMCREATEEDIT_CREATEDON = sysdate,  " +
                "    MOMCREATEEDIT_LASTCHANGEDBY = 'sym',  " +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,  " +
                "    MOMDATASTATE = 0 ");
        return sb.toString();
    }

    private String saveRKDataSql(BasicInformationDto data) {
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE DGMOMPTDGMOMGLSYMGJGZCRKB " +
                "SET ID = '', " +
                "    MOMAPPLICANT = 'sym', " +
                "    MomDocumentStatus = '0', " +
                "    MomDocumentTime = sysdate, " +
                "    MomDocumentType = '0', " +
                "    MomNumber = '" + data.getCodeNumber() + "', " +
                "    MomWareHouseID = '" + data.getCkID() + "', " +
                "    MomWareHouseName = '" + data.getCkName() + "'" +
                "    MomWorkShopId = '', " +
                "    MomNotes = '" + data.getMomNotes() + "', " +
                "    MOMCREATEEDIT_CREATEDBY = 'sym', " +
                "    MOMCREATEEDIT_CREATEDON = sysdate, " +
                "    MOMCREATEEDIT_LASTCHANGEDBY = 'sym', " +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate, " +
                "    MOMDATASTATE = 0 ");
        return sb.toString();
    }

    private String getBasicInformationSql(BasicInformationQuery basicInformationQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT res.ID ," +
                "       res.MOMMATERIALCODE, " +
                "       res.MOMMATERIALNAME, " +
                "       res.MOMMATERIALTYPE, " +
                "       res.MOMMODELNUMBER, " +
                "       res.MOMSPECIFICATION, " +
                "       res.MOMTYPE, " +
                "       res.MOMUNIT, " +
                "       res.MOMREMARK " +
                "  FROM (SELECT ID, " +
                "       MOMMATERIALCODE, " +
                "       MOMMATERIALNAME, " +
                "       MOMMATERIALTYPE, " +
                "       MOMMODELNUMBER, " +
                "       MOMSPECIFICATION, " +
                "       MOMTYPE, " +
                "       MOMUNIT, " +
                "       MOMREMARK ," +
                "       ROWNUM  rn" +
                " FROM DGMOMPTDGMOMGLSYMGJGZJCXXB " +
                " WHERE MOMDATASTATE = 0 and MOMWORKSHOPID = '" + basicInformationQuery.getCjId() + "' ");
        if (basicInformationQuery.getMomMaterialCode() != null && !"".equals(basicInformationQuery.getMomMaterialCode())) {
            sb.append(" AND MOMMATERIALCODE LIKE '%" + basicInformationQuery.getMomMaterialCode() + "%' ");
        }
        if (basicInformationQuery.getMomMaterialName() != null && !"".equals(basicInformationQuery.getMomMaterialName())) {
            sb.append(" AND MOMMATERIALNAME LIKE '%" + basicInformationQuery.getMomMaterialName() + "%' ");
        }
        if (basicInformationQuery.getMomMaterialType() != null && !"".equals(basicInformationQuery.getMomMaterialType())) {
            sb.append(" AND MOMMATERIALTYPE LIKE '%" + basicInformationQuery.getMomMaterialType() + "%' ");
        }
        if (basicInformationQuery.getMomModelNumber() != null && !"".equals(basicInformationQuery.getMomModelNumber())) {
            sb.append(" AND (MOMMODELNUMBER LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' OR " +
                    " MOMMATERIALCODE LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' OR  " +
                    " MOMMATERIALNAME LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' OR " +
                    " MOMMATERIALTYPE LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' OR " +
                    " MOMSPECIFICATION LIKE '%" + basicInformationQuery.getMomModelNumber() + "%' ) ");
        }
        if (basicInformationQuery.getMomSpecification() != null && !"".equals(basicInformationQuery.getMomSpecification())) {
            sb.append(" AND MOMSPECIFICATION LIKE '%" + basicInformationQuery.getMomSpecification() + "%' ");
        }
        if (basicInformationQuery.getMomType() != null && !"".equals(basicInformationQuery.getMomType())) {
            sb.append(" AND MOMTYPE LIKE '%" + basicInformationQuery.getMomType() + "%' ");
        }
        if (basicInformationQuery.getMomTypeNew() != null && !"".equals(basicInformationQuery.getMomTypeNew())) {
            sb.append(" AND MOMTYPENEW = '" + basicInformationQuery.getMomTypeNew() + "' ");
        }
        if (basicInformationQuery.getMomUnit() != null && !"".equals(basicInformationQuery.getMomUnit())) {
            sb.append(" AND MOMUNIT LIKE '%" + basicInformationQuery.getMomUnit() + "%' ");
        }
        sb.append(" AND ROWNUM <= (" + basicInformationQuery.getCurrentPage() + " * " + basicInformationQuery.getPageSize() + ")  ) res  " +
                "  WHERE res.rn > ((" + basicInformationQuery.getCurrentPage() + " - 1) * " + basicInformationQuery.getPageSize() + ") ");
        return sb.toString();
    }

    private String getTypeSql(KCDataQuery kcDataQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT DISTINCT j.MOMTYPE MOMMATERIALTYPE " +
                " FROM DGMOMPTDGMOMGLSYMGJGZJCXXB j" +
                " LEFT JOIN DGMOMPTDGMOMGLSYMGJGZKCB k ON k.MOMTOOLINAID = j.ID  " +
                " WHERE j.MOMDATASTATE = 0 " +
                " AND j.MOMTYPE IS NOT NULL AND k.MOMWORKSHOPID = '" + kcDataQuery.getCjId() + "'");
        if (kcDataQuery.getIsZero() != null && !"".equals(kcDataQuery.getIsZero()) && kcDataQuery.getIsZero().equals("1")) {
            sb.append("  AND k.MOMPHYSICALINVENTORY > 0");
        }
        if (kcDataQuery.getMomTypeNew() != null && !"".equals(kcDataQuery.getMomTypeNew())) {
            sb.append("  AND j.MOMTYPENEW = '" + kcDataQuery.getMomTypeNew() + "'");
        }
        return sb.toString();
    }
}
