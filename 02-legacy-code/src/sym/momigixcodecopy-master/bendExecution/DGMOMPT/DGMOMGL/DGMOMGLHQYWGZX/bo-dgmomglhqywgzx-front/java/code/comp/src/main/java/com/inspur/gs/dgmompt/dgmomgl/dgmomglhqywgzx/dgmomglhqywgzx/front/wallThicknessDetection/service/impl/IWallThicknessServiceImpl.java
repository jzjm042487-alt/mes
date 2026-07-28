package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.service.impl;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.PartListDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.dto.AddCheckChildDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.dto.AddCheckEndDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.dto.AddCheckMainDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.query.GetDataBydetectionSiteQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.query.WallThicknessMainQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.service.IWallThicknessService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.vo.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 壁厚检测
 *
 * @Author sym
 * @name IWallThicknessServiceImpl
 * @title null.java
 * @Date 2024:11:18 11:34:01
 **/
public class IWallThicknessServiceImpl extends BaseService implements IWallThicknessService {

    @Override
    public IBqlExecuter getBqlExecuter() {
        super.getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        return super.getBqlExecuter();
    }

    private Logger logger = LoggerFactory.getLogger(IWallThicknessServiceImpl.class);

    /**
     * 查询壁厚检测首页列表
     *
     * @param query
     * @return
     */
    @Override
    public Result<?> getBHHomeList(WallThicknessMainQuery query) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getBHHomeListSql(query);
            List<WallThicknessMainVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WallThicknessMainVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getBHHomeListSql(WallThicknessMainQuery query) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select res.MOMJOBNUMBER,\n" +
                "       res.MOMCOMPONENTDRAWINGNO\n" +
                "from (\n" +
                "         select x.MOMJOBNUMBER,\n" +
                "                x.MOMCOMPONENTDRAWINGNO,\n" +
                "                x.MOMPARTDRAWINGNUMBER,\n" +
                "                x.MOMBATCHNO,\n" +
                "                row_number() over (partition by x.MOMJOBNUMBER,x.MOMCOMPONENTDRAWINGNO order by x.MOMBATCHNO) rn\n" +
                "         from DGMOMPTDGMOMGLLJEJKGLXBK x\n" +
                "                  left join DGMOMPTDGMOMGLSYMBHJCB b on b.MomXBKId = x.ID and NVL(b.MOMTYPE,'0') = '0' \n" +
                "         where x.MOMDATASTATE = '0'\n" +
                "           and x.MOMMATERIALFORM = '2'\n" +
                "           and NVL(x.MOMISTERMINATION, '0') != '1'" +
                "           and x.WORKSHOPLD = '" + (StringConvertUtil.isEmpty(query.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : query.getMomWorkShopId()) + "'\n" +
                "     ) res\n" +
                "where res.rn = 1 ");
        if (query.getJobNumber() != null && !"".equals(query.getJobNumber())) {
            sb.append("  and res.MOMJOBNUMBER like '%" + query.getJobNumber() + "%' ");
        }
        if (query.getPartsDrawingNumber() != null && !"".equals(query.getPartsDrawingNumber())) {
            sb.append("  and res.MOMCOMPONENTDRAWINGNO like '%" + query.getPartsDrawingNumber() + "%' ");
        }
        return sb.toString();
    }

    /**
     * 查询主列表数据
     *
     * @param wallThicknessMainQuery
     * @return
     */
    @Override
    public Result<?> getMainList(WallThicknessMainQuery wallThicknessMainQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String getTypeSql = getMainListSql(wallThicknessMainQuery);
            String getMainListCountSql = getMainListCountSql(wallThicknessMainQuery);
            List<WallThicknessMainVo> mainDataList = getBqlExecuter().executeSelectStatement(getTypeSql, new BaseConvertToList<WallThicknessMainVo>() {
            });
            Object o = getBqlExecuter().executeScalar(getMainListCountSql);
            return Result.OK(mainDataList, "查询成功", o == null ? 0 : Integer.valueOf(o.toString()));
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 任务终止
     *
     * @param wallThicknessMainQuery
     * @return
     */
    @Override
    public Result<?> taskTerminationYd(WallThicknessMainQuery wallThicknessMainQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp xbkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (wallThicknessMainQuery == null) {
            return Result.error("查询参数对象不能为空！");
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String sql = checkTaskTerminationSql(wallThicknessMainQuery);
            List<TaskTerminationVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<TaskTerminationVo>() {
            });
            if (CollectionUtils.isEmpty(mainDataList)) {
                throw new Exception("此部件号下未查询到相关检测任务！");
            }
            List<TaskTerminationVo> collect = mainDataList.stream().filter(e -> e.getMOMISYDCHECK() != null && e.getMOMISYDCHECK().equals("1")).collect(Collectors.toList());
            if (!collect.isEmpty()) {
                throw new Exception("此部件号下有需要做检测的任务，任务终止失败！");
            } else {
                for (TaskTerminationVo vo : mainDataList) {
                    ModifyChangeDetail detail = new ModifyChangeDetail(vo.getXBKID());
                    detail.getPropertyChanges().put("MomYDIsTermination", "1");
                    xbkLcp.modify(detail);
                }
            }
            xbkLcp.save();
            tran.commit();
            return Result.OK("任务终止成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("任务终止失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String checkTaskTerminationSql(WallThicknessMainQuery wallThicknessMainQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" WITH MaxSSBJBB AS (\n" +
                "    SELECT DRAWING, MAX(SSBJBB) AS MaxSSBJBB\n" +
                "    FROM DGMOMPTDGFGMCOMPONENT\n" +
                "    GROUP BY DRAWING\n" +
                "),\n" +
                "     FilteredComponents AS (\n" +
                "         SELECT MRL,\n" +
                "                DRAWING,\n" +
                "                LEN,\n" +
                "                ROW_NUMBER() OVER (PARTITION BY DRAWING ORDER BY LEN DESC) AS rn\n" +
                "         FROM DGMOMPTDGFGMCOMPONENT c\n" +
                "         WHERE c.LJLB IN ('筒身', '减温器筒身', '管子')\n" +
                "           AND EXISTS(\n" +
                "                 SELECT 1\n" +
                "                 FROM MaxSSBJBB m\n" +
                "                 WHERE c.DRAWING = m.DRAWING\n" +
                "                   AND c.SSBJBB = m.MaxSSBJBB\n" +
                "             )\n" +
                "     ),\n" +
                "     Result AS (\n" +
                "         SELECT DRAWING, MRL\n" +
                "         FROM FilteredComponents\n" +
                "         WHERE rn = 1\n" +
                "     )\n" +
                "SELECT x.ID XBKID,\n" +
                "       r.MRL,\n" +
                "       x.MOMJOBNUMBER,\n" +
                "       x.MOMCOMPONENTDRAWINGNO,\n" +
                "       x.MOMPARTDRAWINGNUMBER,\n" +
                "       c.MOMISYDCHECK \n" +
                "FROM DGMOMPTDGMOMGLLJEJKGLXBK x\n" +
                "         LEFT JOIN Result r ON r.DRAWING = x.MOMPARTDRAWINGNUMBER\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLHQYCZGL c ON c.MOMMATERIALQUALITY = r.MRL AND c.MOMWORKSHOP = '" + (StringConvertUtil.isEmpty(wallThicknessMainQuery.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : wallThicknessMainQuery.getMomWorkShopId()) + "'\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMBHJCB b ON b.MomXBKId = x.ID\n" +
                "WHERE x.MOMDATASTATE = '0'\n" +
                "  AND x.MOMMATERIALFORM = '2'\n" +
                "  AND NVL(x.MOMYDISTERMINATION, '0') != '1'\n" +
//                "  AND NVL(b.MOMTYPE, '0') = '" + wallThicknessMainQuery.getType() + "'\n" +
                "  AND NVL(b.MOMDATASTATE, 0) = 0\n" +
                "  AND NVL(b.MOMEXECUTIONSTATUS, '0') = '0'\n" +
                "  AND x.WORKSHOPLD = '" + (StringConvertUtil.isEmpty(wallThicknessMainQuery.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : wallThicknessMainQuery.getMomWorkShopId()) + "'\n" +
                "  and x.MOMJOBNUMBER = '" + wallThicknessMainQuery.getJobNumber() + "'\n" +
                "  and x.MOMCOMPONENTDRAWINGNO = '" + wallThicknessMainQuery.getPartsDrawingNumber() + "'\n ");
        return sb.toString();
    }

    private String getMainListCountSql(WallThicknessMainQuery wallThicknessMainQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select COUNT(1) COUNT" +
                " from DGMOMPTDGMOMGLLJEJKGLXBK x\n" +
                " left join  DGMOMPTDGMOMGLSYMBHJCB b on b.MomXBKId = x.ID and NVL(b.MOMTYPE,'0') = '0' \n" +
                " where x.MOMDATASTATE = '0'\n" +
                " and x.MOMMATERIALFORM = '2'\n" +
                " and NVL(x.MOMISTERMINATION,'0') != '1'\n" +
                " and nvl(b.MOMDATASTATE,0) = 0" +
                " and NVL(b.MOMEXECUTIONSTATUS,'0') = '" + wallThicknessMainQuery.getMomExecutionStatus() + "'\n" +
                " and x.WORKSHOPLD = '" + (StringConvertUtil.isEmpty(wallThicknessMainQuery.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : wallThicknessMainQuery.getMomWorkShopId()) + "'\n" +
                " ");
        if (wallThicknessMainQuery.getJobNumber() != null && !"".equals(wallThicknessMainQuery.getJobNumber())) {
            sb.append(" and x.MOMJOBNUMBER LIKE '%" + wallThicknessMainQuery.getJobNumber() + "%' ");
        }
        if (wallThicknessMainQuery.getPartsDrawingNumber() != null && !"".equals(wallThicknessMainQuery.getPartsDrawingNumber())) {
            sb.append(" and x.MOMCOMPONENTDRAWINGNO LIKE '%" + wallThicknessMainQuery.getPartsDrawingNumber() + "%' ");
        }
        if (wallThicknessMainQuery.getProcessNumber() != null && !"".equals(wallThicknessMainQuery.getProcessNumber())) {
            sb.append(" and x.MOMBATCHNO LIKE '%" + wallThicknessMainQuery.getProcessNumber() + "%' ");
        }
        return sb.toString();
    }

    /**
     * 保存检测数据
     *
     * @param addCheckMainDataDto
     * @return
     */
    @Override
    public Result<?> addCheckData(AddCheckMainDataDto addCheckMainDataDto) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp bhjcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BHJCBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (addCheckMainDataDto == null) {
            return Result.error("参数对象不能为空！");
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ZoneId zone = ZoneId.of("Asia/Shanghai");
            //新增
            if (addCheckMainDataDto.getId() == null || "".equals(addCheckMainDataDto.getId())) {
                IEntityData mainData = bhjcLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
                AssociationInfo ass = new AssociationInfo();
                ass.setValue("MomReportWorker", userId);
                mainChange.getPropertyChanges().put("MomReportWorker", ass);
                mainChange.getPropertyChanges().put("MomReportTime", addCheckMainDataDto.getMomReportTime() == null ? new Date() : Date.from(addCheckMainDataDto.getMomReportTime().atZone(zone).toInstant()));
                mainChange.getPropertyChanges().put("MomExecutionStatus", addCheckMainDataDto.getMomExecutionStatus());
                mainChange.getPropertyChanges().put("MomXBKId", addCheckMainDataDto.getMomXBKId());
                mainChange.getPropertyChanges().put("MomYQId", addCheckMainDataDto.getMomYQId());
                mainChange.getPropertyChanges().put("MomInspectionStandards", addCheckMainDataDto.getMomInspectionStandards());
                mainChange.getPropertyChanges().put("MomJobnumber", addCheckMainDataDto.getMomJobnumber());
                mainChange.getPropertyChanges().put("MomPartNumber", addCheckMainDataDto.getMomPartNumber());
                mainChange.getPropertyChanges().put("MomComponentNumber", addCheckMainDataDto.getMomComponentNumber());
                mainChange.getPropertyChanges().put("MomBatchNo", addCheckMainDataDto.getMomBatchNo());
                mainChange.getPropertyChanges().put("MomType", "0");
                mainChange.getPropertyChanges().put("MomWorkShopId", StringConvertUtil.isEmpty(addCheckMainDataDto.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101 : addCheckMainDataDto.getMomWorkShopId());
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMGLSYMBHJCBMX");
                ArrayList<String> list = new ArrayList<>();
                list.add(mainData.getID());
                for (AddCheckChildDataDto addCheckChildDataDto : addCheckMainDataDto.getList()) {
                    IEntityData childData = bhjcLcp.retrieveDefaultChild(nodeCodes, list);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    childChange.getPropertyChanges().put("MomDetectingLocation", addCheckChildDataDto.getMomDetectingLocation());
                    mainChange.addChildChangeSet("DGMOMGLSYMBHJCBMX", childChange);
                    ArrayList<String> nodeCodes1 = new ArrayList<>();
                    nodeCodes1.add("DGMOMGLSYMBHJCBJGB");
                    for (AddCheckEndDataDto addCheckEndDataDto : addCheckChildDataDto.getChildList()) {
                        IEntityData endData = bhjcLcp.retrieveDefaultChild(nodeCodes1, list);
                        ModifyChangeDetail endChange = new ModifyChangeDetail(endData.getID());
                        endChange.getPropertyChanges().put("MomBHJCMXId", childData.getID());
                        endChange.getPropertyChanges().put("MomData1", addCheckEndDataDto.getMomData1());
                        endChange.getPropertyChanges().put("MomData2", addCheckEndDataDto.getMomData2());
                        endChange.getPropertyChanges().put("MomData3", addCheckEndDataDto.getMomData3());
                        endChange.getPropertyChanges().put("MomData4", addCheckEndDataDto.getMomData4());
                        endChange.getPropertyChanges().put("MomEndCap", addCheckEndDataDto.getMomEndCap());
                        endChange.getPropertyChanges().put("MomIsQualified", addCheckEndDataDto.getMomIsQualified());
                        endChange.getPropertyChanges().put("MomDetectionTime", new Date());
                        AssociationInfo associationInfo = new AssociationInfo();
                        associationInfo.setValue("MomDetectionUser", userId);
                        endChange.getPropertyChanges().put("MomDetectionUser", associationInfo);
                        endChange.getPropertyChanges().put("DetectionUser", userName);
                        endChange.getPropertyChanges().put("MomComponentId", addCheckEndDataDto.getMomComponentId());
                        endChange.getPropertyChanges().put("MomMaterialQuality", addCheckEndDataDto.getMomMaterialQuality());
                        endChange.getPropertyChanges().put("MomSpecifications", addCheckEndDataDto.getMomSpecifications());
                        mainChange.addChildChangeSet("DGMOMGLSYMBHJCBJGB", endChange);
                    }
                }
                bhjcLcp.modify(mainChange);
            }
            //修改
            else {
                ModifyChangeDetail mainChange = new ModifyChangeDetail(addCheckMainDataDto.getId());
                AssociationInfo ass = new AssociationInfo();
                ass.setValue("MomReportWorker", userId);
                mainChange.getPropertyChanges().put("MomReportWorker", ass);
                mainChange.getPropertyChanges().put("MomReportTime", new Date());
                mainChange.getPropertyChanges().put("MomExecutionStatus", addCheckMainDataDto.getMomExecutionStatus());
                mainChange.getPropertyChanges().put("MomXBKId", addCheckMainDataDto.getMomXBKId());
                mainChange.getPropertyChanges().put("MomYQId", addCheckMainDataDto.getMomYQId());
                mainChange.getPropertyChanges().put("MomInspectionStandards", addCheckMainDataDto.getMomInspectionStandards());
                mainChange.getPropertyChanges().put("MomJobnumber", addCheckMainDataDto.getMomJobnumber());
                mainChange.getPropertyChanges().put("MomPartNumber", addCheckMainDataDto.getMomPartNumber());
                mainChange.getPropertyChanges().put("MomWorkShopId", StringConvertUtil.isEmpty(addCheckMainDataDto.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101 : addCheckMainDataDto.getMomWorkShopId());
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMGLSYMBHJCBMX");
                ArrayList<String> list = new ArrayList<>();
                list.add(addCheckMainDataDto.getId());
                for (AddCheckChildDataDto addCheckChildDataDto : addCheckMainDataDto.getList()) {
                    if (addCheckChildDataDto.getId() == null || "".equals(addCheckChildDataDto.getId())) {
                        IEntityData childData = bhjcLcp.retrieveDefaultChild(nodeCodes, list);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                        childChange.getPropertyChanges().put("MomDetectingLocation", addCheckChildDataDto.getMomDetectingLocation());
                        mainChange.addChildChangeSet("DGMOMGLSYMBHJCBMX", childChange);
                        ArrayList<String> nodeCodes1 = new ArrayList<>();
                        nodeCodes1.add("DGMOMGLSYMBHJCBJGB");
                        for (AddCheckEndDataDto addCheckEndDataDto : addCheckChildDataDto.getChildList()) {
                            IEntityData endData = bhjcLcp.retrieveDefaultChild(nodeCodes1, list);
                            ModifyChangeDetail endChange = new ModifyChangeDetail(endData.getID());
                            endChange.getPropertyChanges().put("MomBHJCMXId", childData.getID());
                            endChange.getPropertyChanges().put("MomData1", addCheckEndDataDto.getMomData1());
                            endChange.getPropertyChanges().put("MomData2", addCheckEndDataDto.getMomData2());
                            endChange.getPropertyChanges().put("MomData3", addCheckEndDataDto.getMomData3());
                            endChange.getPropertyChanges().put("MomData4", addCheckEndDataDto.getMomData4());
                            endChange.getPropertyChanges().put("MomEndCap", addCheckEndDataDto.getMomEndCap());
                            endChange.getPropertyChanges().put("MomIsQualified", addCheckEndDataDto.getMomIsQualified());
                            endChange.getPropertyChanges().put("MomDetectionTime", new Date());
                            AssociationInfo associationInfo = new AssociationInfo();
                            associationInfo.setValue("MomDetectionUser", userId);
                            endChange.getPropertyChanges().put("MomDetectionUser", associationInfo);
                            endChange.getPropertyChanges().put("DetectionUser", userName);
                            endChange.getPropertyChanges().put("MomComponentId", addCheckEndDataDto.getMomComponentId());
                            endChange.getPropertyChanges().put("MomMaterialQuality", addCheckEndDataDto.getMomMaterialQuality());
                            endChange.getPropertyChanges().put("MomSpecifications", addCheckEndDataDto.getMomSpecifications());
                            mainChange.addChildChangeSet("DGMOMGLSYMBHJCBJGB", endChange);
                        }
                    } else {
                        ModifyChangeDetail childChange = new ModifyChangeDetail(addCheckChildDataDto.getId());
                        childChange.getPropertyChanges().put("MomDetectingLocation", addCheckChildDataDto.getMomDetectingLocation());
                        childChange.getPropertyChanges().put("MomDataState", addCheckChildDataDto.getMomDataState());
                        mainChange.addChildChangeSet("DGMOMGLSYMBHJCBMX", childChange);
                        ArrayList<String> nodeCodes1 = new ArrayList<>();
                        nodeCodes1.add("DGMOMGLSYMBHJCBJGB");
                        for (AddCheckEndDataDto addCheckEndDataDto : addCheckChildDataDto.getChildList()) {
                            if (addCheckEndDataDto.getId() == null || "".equals(addCheckEndDataDto.getId())) {
                                IEntityData endData = bhjcLcp.retrieveDefaultChild(nodeCodes1, list);
                                ModifyChangeDetail endChange = new ModifyChangeDetail(endData.getID());
                                endChange.getPropertyChanges().put("MomBHJCMXId", addCheckChildDataDto.getId());
                                endChange.getPropertyChanges().put("MomData1", addCheckEndDataDto.getMomData1());
                                endChange.getPropertyChanges().put("MomData2", addCheckEndDataDto.getMomData2());
                                endChange.getPropertyChanges().put("MomData3", addCheckEndDataDto.getMomData3());
                                endChange.getPropertyChanges().put("MomData4", addCheckEndDataDto.getMomData4());
                                endChange.getPropertyChanges().put("MomEndCap", addCheckEndDataDto.getMomEndCap());
                                endChange.getPropertyChanges().put("MomIsQualified", addCheckEndDataDto.getMomIsQualified());
                                endChange.getPropertyChanges().put("MomDetectionTime", new Date());
                                AssociationInfo associationInfo = new AssociationInfo();
                                associationInfo.setValue("MomDetectionUser", userId);
                                endChange.getPropertyChanges().put("MomDetectionUser", associationInfo);
                                endChange.getPropertyChanges().put("DetectionUser", userName);
                                endChange.getPropertyChanges().put("MomComponentId", addCheckEndDataDto.getMomComponentId());
                                endChange.getPropertyChanges().put("MomMaterialQuality", addCheckEndDataDto.getMomMaterialQuality());
                                endChange.getPropertyChanges().put("MomSpecifications", addCheckEndDataDto.getMomSpecifications());
                                mainChange.addChildChangeSet("DGMOMGLSYMBHJCBJGB", endChange);
                            } else {
                                ModifyChangeDetail endChange = new ModifyChangeDetail(addCheckEndDataDto.getId());
                                endChange.getPropertyChanges().put("MomBHJCMXId", addCheckChildDataDto.getId());
                                endChange.getPropertyChanges().put("MomDataState", addCheckEndDataDto.getMomDataState());
                                endChange.getPropertyChanges().put("MomData1", addCheckEndDataDto.getMomData1());
                                endChange.getPropertyChanges().put("MomData2", addCheckEndDataDto.getMomData2());
                                endChange.getPropertyChanges().put("MomData3", addCheckEndDataDto.getMomData3());
                                endChange.getPropertyChanges().put("MomData4", addCheckEndDataDto.getMomData4());
                                endChange.getPropertyChanges().put("MomEndCap", addCheckEndDataDto.getMomEndCap());
                                endChange.getPropertyChanges().put("MomIsQualified", addCheckEndDataDto.getMomIsQualified());
                                endChange.getPropertyChanges().put("MomDetectionTime", new Date());
                                AssociationInfo associationInfo = new AssociationInfo();
                                associationInfo.setValue("MomDetectionUser", userId);
                                endChange.getPropertyChanges().put("MomDetectionUser", associationInfo);
                                endChange.getPropertyChanges().put("DetectionUser", userName);
                                endChange.getPropertyChanges().put("MomComponentId", addCheckEndDataDto.getMomComponentId());
                                endChange.getPropertyChanges().put("MomMaterialQuality", addCheckEndDataDto.getMomMaterialQuality());
                                endChange.getPropertyChanges().put("MomSpecifications", addCheckEndDataDto.getMomSpecifications());
                                mainChange.addChildChangeSet("DGMOMGLSYMBHJCBJGB", endChange);
                            }
                        }
                    }
                }
                bhjcLcp.modify(mainChange);
            }
            bhjcLcp.save();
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
     * 查询验收标准名称-----batchId : 分批ID
     *
     * @param batchId@return
     */
    @Override
    public Result<?> getQCStandardName(String batchId) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String getQCStandardNameSql = getQCStandardNameSql(batchId);
            List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(getQCStandardNameSql);
            List<String> res = new ArrayList<>();
            if (dynamicResultRows != null && dynamicResultRows.size() > 0) {
                res = dynamicResultRows.stream()
                        .map(e -> e.getValues().stream()
                                .filter(a -> a != null && !"".equals(a))
                                .map(Object::toString)
                                .collect(Collectors.toList()))
                        .flatMap(List::stream)
                        .collect(Collectors.toList());
            }
            return Result.OK(res, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 根据壁厚任务主表ID查看详情-----mainId : 壁厚检测表ID
     *
     * @param mainId@return
     */
    @Override
    public Result<?> getDetailbyMainId(String mainId, String flag) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String getDetailbyMainIdSql = getDetailbyMainIdSql(mainId);
            List<GetDetailByMainIdVo> mainDataList = getBqlExecuter().executeSelectStatement(getDetailbyMainIdSql, new BaseConvertToList<GetDetailByMainIdVo>() {
            });
            Map<String, Object> mainMap = new HashMap<>();
            if (!CollectionUtils.isEmpty(mainDataList)) {
                GetDetailByMainIdVo mainData = mainDataList.get(0);
                mainMap.put("id", mainData.getID());
                mainMap.put("TestingInstrumName", mainData.getTESTINGINSTRUMNAME());
                mainMap.put("MomInspectionStandards", mainData.getMOMINSPECTIONSTANDARDS());
                mainMap.put("MomJobnumber", mainData.getMOMJOBNUMBER());
                mainMap.put("MomPartNumber", mainData.getMOMPARTNUMBER());
                mainMap.put("MomComponentNumber", mainData.getMOMCOMPONENTNUMBER());
                mainMap.put("MomBatchNo", mainData.getMOMBATCHNO());
                mainMap.put("MomYQId", mainData.getMOMYQID());
                mainMap.put("MomCheckForm", mainData.getMOMCHECKFORM());
                mainMap.put("MomMarker", mainData.getMomMarker());
                Map<String, List<GetDetailByMainIdVo>> collect = mainDataList.stream()
                        .collect(Collectors.groupingBy(GetDetailByMainIdVo::getMOMDETECTINGLOCATION));
                Set<String> keys = collect.keySet();
                List<Object> list = new ArrayList<>();
                for (String key : keys) {
                    List<GetDetailByMainIdVo> getDetailByMainIdVos = collect.get(key);
                    List<Object> childList = new ArrayList<>();
                    for (GetDetailByMainIdVo childData : getDetailByMainIdVos) {
                        Map<String, Object> childMap = new HashMap<>();
                        childMap.put("id", childData.getJGID());
                        childMap.put("MomData1", childData.getMOMDATA1());
                        childMap.put("MomData2", childData.getMOMDATA2());
                        childMap.put("MomData3", childData.getMOMDATA3());
                        childMap.put("MomData4", childData.getMOMDATA4());
                        childMap.put("MomEndCap", childData.getMOMENDCAP());
                        childMap.put("MomIsQualified", childData.getMOMISQUALIFIED());
                        childMap.put("MomDetectionTime", childData.getMOMDETECTIONTIME());
                        childMap.put("DetectionUser", childData.getDETECTIONUSE());
                        childMap.put("MomMaterialQuality", childData.getMOMMATERIALQUALITY());
                        childMap.put("MomSpecifications", childData.getMOMSPECIFICATIONS());
                        childMap.put("MomIsEnd", childData.getMOMISEND());
                        childMap.put("MOMYQID", childData.getMOMYQID1());
                        childMap.put("TESTINGINSTRUMNAME", childData.getTESTINGINSTRUMNAME1());
                        childMap.put("MomComponentId", childData.getMOMCOMPONENTID());
                        GetDataBydetectionSiteVo data = fzData(childData);
                        childMap.put("compName", data.getCOMPNAME());
                        String getQueryScopeSql = getQueryScopeSql(data, flag);
                        childMap.put("mrbl", null);
                        childMap.put("jcxx", null);
                        childMap.put("jcsx", null);
                        List<GetDefaultValueVo> sxxList = getBqlExecuter().executeSelectStatement(getQueryScopeSql, new BaseConvertToList<GetDefaultValueVo>() {
                        });
                        if (!CollectionUtils.isEmpty(sxxList)) {
                            List<GetDefaultValueVo> res = sxxList.stream()
                                    .filter(e -> e.getMOMJOBNUMBER() != null && e.getMOMJOBNUMBER().equals(mainData.getMOMJOBNUMBER())
                                            && e.getMOMPARTSDRAWINGNUMBER() != null && e.getMOMPARTSDRAWINGNUMBER().equals(mainData.getMOMPARTNUMBER()))
                                    .collect(Collectors.toList());
                            if (!CollectionUtils.isEmpty(res)) {
                                GetDefaultValueVo siteVo = res.get(0);
                                childMap.put("mrbl", siteVo.getMRBL());
                                childMap.put("jcxx", siteVo.getJCXX());
                                childMap.put("jcsx", siteVo.getJCSX());
                                childMap.put("bcz", siteVo.getBCZ());
                                childMap.put("momjobnumber", siteVo.getMOMJOBNUMBER());
                                childMap.put("mompartsdrawingnumber", siteVo.getMOMPARTSDRAWINGNUMBER());
                            } else {
                                List<GetDefaultValueVo> filteredList = sxxList.stream()
                                        .filter(e -> data.getMRL().equals(e.getMRL()) && e.getJCSX() != null
                                                && e.getJCXX() != null && e.getMOMJOBNUMBER() == null && e.getMOMPARTSDRAWINGNUMBER() == null)
                                        .collect(Collectors.toList());
                                if (!CollectionUtils.isEmpty(filteredList)) {
                                    GetDefaultValueVo siteVo = filteredList.get(0);
                                    childMap.put("mrbl", siteVo.getMRBL());
                                    childMap.put("jcxx", siteVo.getJCXX());
                                    childMap.put("jcsx", siteVo.getJCSX());
                                    childMap.put("bcz", siteVo.getBCZ());
                                    childMap.put("momjobnumber", siteVo.getMOMJOBNUMBER());
                                    childMap.put("mompartsdrawingnumber", siteVo.getMOMPARTSDRAWINGNUMBER());
                                } else {
                                    GetDefaultValueVo siteVo = sxxList.get(0);
                                    childMap.put("mrbl", siteVo.getMRBL());
                                    childMap.put("jcxx", siteVo.getJCXX());
                                    childMap.put("jcsx", siteVo.getJCSX());
                                    childMap.put("bcz", siteVo.getBCZ());
                                    childMap.put("momjobnumber", siteVo.getMOMJOBNUMBER());
                                    childMap.put("mompartsdrawingnumber", siteVo.getMOMPARTSDRAWINGNUMBER());
                                }
                            }
                        } else {
                            if (CollectionUtils.isEmpty(childList)) {
                                String mr = getMRBL(flag, data.getMomWorkShopId());
                                Object o = getBqlExecuter().executeScalar(mr);
                                childMap.put("mrbl", o == null ? "" : o.toString());
                            }
                        }
                        childList.add(childMap);
                    }
                    Map<String, Object> childMap = new HashMap<>();
                    childMap.put("id", getDetailByMainIdVos.get(0).getMXID());
                    childMap.put(key, childList);
                    list.add(childMap);
                }
                mainMap.put("childData", list);
            }
            return Result.OK(mainMap, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 任务终止 壁厚
     *
     * @param wallThicknessMainQuery
     * @return
     */
    @Override
    public Result<?> taskTermination(WallThicknessMainQuery wallThicknessMainQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp xbkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (wallThicknessMainQuery == null) {
            return Result.error("参数不能为空！");
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String sql = " SELECT ID\n" +
                    "FROM DGMOMPTDGMOMGLLJEJKGLXBK x\n" +
                    "WHERE x.MOMDATASTATE = '0'\n" +
                    "  AND x.MOMMATERIALFORM = '2' \n" +
                    "  AND x.WORKSHOPLD = '" + (StringConvertUtil.isEmpty(wallThicknessMainQuery.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : wallThicknessMainQuery.getMomWorkShopId()) + "'\n" +
                    "  AND NVL(x.MOMISTERMINATION, '0') != '1'\n" +
                    "  AND x.MOMCOMPONENTDRAWINGNO = '" + wallThicknessMainQuery.getPartsDrawingNumber() + "' " +
                    "  AND x.MOMJOBNUMBER = '" + wallThicknessMainQuery.getJobNumber() + "' ";
            List<GetDetailByMainIdVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GetDetailByMainIdVo>() {
            });
            if (CollectionUtils.isEmpty(mainDataList)) {
                throw new Exception("未查询到线边库数据！");
            }
            List<String> ids = mainDataList.stream().map(e -> e.getID()).collect(Collectors.toList());
            for (String id : ids) {
                ModifyChangeDetail detail = new ModifyChangeDetail(id);
                detail.getPropertyChanges().put("MomIsTermination", "1");
                xbkLcp.modify(detail);
            }
            xbkLcp.save();
            tran.commit();
            return Result.OK("任务终止成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("任务终止失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private GetDataBydetectionSiteVo fzData(GetDetailByMainIdVo childData) {
        GetDataBydetectionSiteVo data = new GetDataBydetectionSiteVo();
        data.setMRL(childData.getMOMMATERIALQUALITY());
        String momspecifications = childData.getMOMSPECIFICATIONS();
        // 获取φ和×之间的值
        int startIndex = momspecifications.indexOf('φ') + 1; // 'φ'后的索引
        int endIndex = momspecifications.indexOf('×'); // '×'的索引
        String wj = momspecifications.substring(startIndex, endIndex);
        // 获取×后的值
        String bh = momspecifications.substring(endIndex + 1);
        data.setDIAMETER(wj);
        data.setWALLTHICK(bh);
        String sql = " select COMPNAME\n" +
                "from DGMOMPTDGFGMCOMPONENT\n" +
                "where ID = '" + childData.getMOMCOMPONENTID() + "' ";
        Object o = getBqlExecuter().executeScalar(sql);
        data.setCOMPNAME((String) o);
        data.setMomWorkShopId(childData.getMomWorkShopId());
        return data;
    }

    private String getDetailbyMainIdSql(String mainId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT j.ID,m.ID MXID,g.ID JGID,\n" +
                "       j.MOMJOBNUMBER,\n" +
                "       j.MOMPARTNUMBER,\n" +
                "       j.MOMCOMPONENTNUMBER,\n" +
                "       j.MOMBATCHNO,\n" +
                "       j.MOMYQID,\n" +
                "       j.MOMINSPECTIONSTANDARDS,\n" +
                "       j.MOMCHECKFORM,\n" +
                "       p.TESTINGINSTRUMNAME,\n" +
                "       g.MOMMATERIALQUALITY,\n" +
                "       g.MOMSPECIFICATIONS,\n" +
                "       m.MOMDETECTINGLOCATION,\n" +
                "       g.MOMDATA1,\n" +
                "       g.MOMDATA2,\n" +
                "       g.MOMDATA3,\n" +
                "       g.MOMDATA4,\n" +
                "       g.MOMENDCAP,\n" +
                "       g.MOMISQUALIFIED,\n" +
                "       g.MOMCOMPONENTID,\n" +
                "       g.MOMYQID MOMYQID1,\n" +
                "       p.TESTINGINSTRUMNAME TESTINGINSTRUMNAME1,\n" +
                "       TO_CHAR(g.MOMDETECTIONTIME,'YYYY-MM-DD HH24:MI:SS')  MOMDETECTIONTIME,\n" +
                "       g.DETECTIONUSER,\n" +
                "       g.MOMISEND,\n" +
                "       j.MomWorkShopId,\n" +
                "       j.MomMarker\n" +
                "FROM DGMOMPTDGMOMGLSYMBHJCBJGB g\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMBHJCBMX m ON g.MOMBHJCMXID = m.ID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMBHJCB j ON j.ID = m.PARENTID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLHQYJCYQPZ p ON p.ID = j.MOMYQID \n" +
                "         LEFT JOIN DGMOMPTDGMOMGLHQYJCYQPZ pz ON pz.ID = g.MOMYQID \n" +
                "WHERE j.MOMDATASTATE = 0\n" +
                "  AND m.MOMDATASTATE = 0\n" +
                "  AND j.MOMDATASTATE = 0\n" +
                "  AND j.ID = '" + mainId + "' ");
        return sb.toString();
    }

    /**
     * 根据检测部位查询材质-----detectionSite : 检测部位（筒身，管子，端盖，异径管，三通，弯管）
     *
     * @param query
     * @return
     */
    @Override
    public Result<?> getDataBydetectionSite(GetDataBydetectionSiteQuery query) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String getDataBydetectionSiteSql = getDataBydetectionSiteSql(query);
            List<GetDataBydetectionSiteVo> res = getBqlExecuter().executeSelectStatement(getDataBydetectionSiteSql, new BaseConvertToList<GetDataBydetectionSiteVo>() {
            });
            String shopId = (StringConvertUtil.isEmpty(query.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : query.getMomWorkShopId());
            for (GetDataBydetectionSiteVo data : res) {
                data.setMomWorkShopId(shopId);
                String getQueryScopeSql = getQueryScopeSql(data, query.getFlag());
                List<GetDefaultValueVo> childList = getBqlExecuter().executeSelectStatement(getQueryScopeSql, new BaseConvertToList<GetDefaultValueVo>() {
                });
                if (CollectionUtils.isEmpty(childList)) {
                    String mr = getMRBL(query.getFlag(), query.getMomWorkShopId());
                    Object o = getBqlExecuter().executeScalar(mr);
                    data.setMRBL(o == null ? "" : o.toString());
                }
                if (childList != null && !childList.isEmpty()) {
                    List<GetDefaultValueVo> list = childList.stream()
                            .filter(e -> e.getMOMJOBNUMBER() != null && e.getMOMJOBNUMBER().equals(query.getMomJobnumber()) && e.getMOMPARTSDRAWINGNUMBER() != null && e.getMOMPARTSDRAWINGNUMBER().equals(query.getMomPartNumber()))
                            .collect(Collectors.toList());
                    if (!list.isEmpty()) {
                        GetDefaultValueVo getDataBydetectionSiteVo = list.get(0);
                        data.setMRBL(getDataBydetectionSiteVo.getMRBL());
                        data.setBCZ(getDataBydetectionSiteVo.getBCZ());
                        data.setJCXX(getDataBydetectionSiteVo.getJCXX());
                        data.setJCSX(getDataBydetectionSiteVo.getJCSX());
                        data.setMOMJOBNUMBER(getDataBydetectionSiteVo.getMOMJOBNUMBER());
                        data.setMOMPARTSDRAWINGNUMBER(getDataBydetectionSiteVo.getMOMPARTSDRAWINGNUMBER());
                    } else {
                        List<GetDefaultValueVo> filteredList = childList.stream()
                                .filter(e -> (e.getMOMMATERIALQUALITY().equals(data.getMRL()) || e.getMOMYTHMATERIAL().equals(data.getMRL())) && e.getJCSX() != null && e.getJCXX() != null && e.getMOMJOBNUMBER() == null && e.getMOMPARTSDRAWINGNUMBER() == null)
                                .collect(Collectors.toList());
                        if (filteredList.isEmpty()) {
                            GetDefaultValueVo getDataBydetectionSiteVo = childList.get(0);
                            data.setMRBL(getDataBydetectionSiteVo.getMRBL());
                            data.setBCZ(getDataBydetectionSiteVo.getBCZ());
                            data.setMOMJOBNUMBER(getDataBydetectionSiteVo.getMOMJOBNUMBER());
                            data.setMOMPARTSDRAWINGNUMBER(getDataBydetectionSiteVo.getMOMPARTSDRAWINGNUMBER());
                        } else {
                            GetDefaultValueVo siteVo = filteredList.get(0);
                            data.setMRBL(siteVo.getMRBL());
                            data.setBCZ(siteVo.getBCZ());
                            data.setJCXX(siteVo.getJCXX());
                            data.setJCSX(siteVo.getJCSX());
                            data.setMOMJOBNUMBER(siteVo.getMOMJOBNUMBER());
                            data.setMOMPARTSDRAWINGNUMBER(siteVo.getMOMPARTSDRAWINGNUMBER());
                        }
                    }
                }
            }
            return Result.OK(res, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getMRBL(String flag, String momWorkShopId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select f.MRBL\n" +
                " from DGMOMPTDGMOMGLFGMWALLTHICKNESS f\n" +
                " where f.MOMDATASTATE = 0\n" +
                "  and f.MOMCJID = '" + momWorkShopId + "'\n" +
                "  and f.MOMJCLE = '" + flag + "'\n" +
                "  and ROWNUM = 1 ");
        return sb.toString();
    }

    /**
     * 根据部件号查询部件下的所有筒身
     *
     * @param partNumber
     * @return
     */
    @Override
    public Result<?> getTSByBjhBH(String partNumber) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getTSByBjhBHSql(partNumber);
            List<PartListDto> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<PartListDto>() {
            });
            return Result.OK(mainDataList, "查询成功！");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getTSByBjhBHSql(String partNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID,\n" +
                "       DRAWING,\n" +
                "       COMPCODE,\n" +
                "       MRL,\n" +
                "       WALLTHICK,\n" +
                "       DIAMETER,\n" +
                "       LJLB\n" +
                "FROM DGMOMPTDGFGMCOMPONENT\n" +
                "WHERE SSBJGUID IN (SELECT SSBJGUID\n" +
                "                   FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                   WHERE DRAWING = '" + partNumber + "'\n" +
                "                     AND SSBJBB = (SELECT MAX(SSBJBB) SSBJBB\n" +
                "                                   FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                   WHERE DRAWING = '" + partNumber + "'))\n" +
                "  AND (LJLB IN ('筒身','减温器筒身','管子','异径管','三通','弯头')" +
                "  OR COMPNAME LIKE '%管子%' \n" +
                "  OR COMPNAME LIKE '%筒身%' \n" +
                "  OR COMPNAME LIKE '%三通%' \n" +
                "  OR COMPNAME LIKE '%弯头%' \n" +
                "  OR COMPNAME LIKE '%异径管%' )\n" +
                "ORDER BY ZJLXH ");
        return sb.toString();
    }

    /**
     * 查询硬度检测首页列表
     *
     * @param query
     * @return
     */
    @Override
    public Result<?> getYDHomeList(WallThicknessMainQuery query) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getYDHomeListSql(query);
            List<WallThicknessMainVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WallThicknessMainVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 硬度选择列表查询
     *
     * @param query
     * @return
     */
    @Override
    public Result<?> getYDSelectList(WallThicknessMainQuery query) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
          /*  if (StringConvertUtil.isEmpty(query.getMomWorkShopId())) {
                throw new Exception("车间ID不能为空！");
            }*/
            String sql = getYDSelectListSql(query);
            List<WallThicknessMainVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WallThicknessMainVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 硬度检测查询筒身数据条数
     *
     * @param batchId
     * @return
     */
    @Override
    public Result<?> getYDTSCount(String batchId) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getYDTSCountSql(batchId);
            Object o = getBqlExecuter().executeScalar(sql);
            String sql1 = getMomMarkerSql(batchId);
            List<TSCountVo> res = getBqlExecuter().executeSelectStatement(sql1, new BaseConvertToList<TSCountVo>() {
            });
            return Result.OK(res, "查询成功", Integer.valueOf(o == null ? "0" : o.toString()));
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getMomMarkerSql(String batchId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select MOMMARKER,hfCount\n" +
                "from (select *\n" +
                "      from (select p.MOMMARKER,\n" +
                "                   (select count(1)\n" +
                "                    from DGMOMPTDGMOMGLLJJTSBMB\n" +
                "                    where MOMDATASTATE = 0\n" +
                "                      and MOMSPELLINGID = p.ID) hfCount\n" +
                "            from DGMOMPTDGMOMGLLXWLGLLJPFBMX m\n" +
                "                     left join DGMOMPTDGMOMGLLXWLGLLJPFB p on m.PARENTID = p.ID\n" +
                "                     left join DGMOMPTDGMOMGLHQYSCZXBHBZMX b on b.ID = p.MOMBHBZMXID\n" +
                "            where m.MOMDATASTATE = 0\n" +
                "              and p.MOMDATASTATE = 0\n" +
                "              and b.MOMDATASTATE = 0\n" +
                "              and b.MOMCOMPONENTBATCHID = '" + batchId + "'))\n" +
                "where rownum = 1");
        return sb.toString();
    }

    /**
     * 根据部件号查询部件下的所有筒身
     *
     * @param partNumber
     * @return
     */
    @Override
    public Result<?> getTSByBjh(String partNumber) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getTSByBjhSql(partNumber);
            List<PartListDto> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<PartListDto>() {
            });
            return Result.OK(mainDataList, "查询成功！");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getTSByBjhSql(String partNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID,\n" +
                "       DRAWING,\n" +
                "       COMPCODE,\n" +
                "       MRL,\n" +
                "       WALLTHICK,\n" +
                "       DIAMETER,\n" +
                "       LJLB\n" +
                "FROM DGMOMPTDGFGMCOMPONENT\n" +
                "WHERE SSBJGUID IN (SELECT SSBJGUID\n" +
                "                   FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                   WHERE DRAWING = '" + partNumber + "'\n" +
                "                     AND SSBJBB = (SELECT MAX(SSBJBB) SSBJBB\n" +
                "                                   FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                   WHERE DRAWING = '" + partNumber + "'))\n" +
                "  AND LJLB IN ('筒身','减温器筒身','管子','筒节')\n" +
                "ORDER BY ZJLXH ");
        return sb.toString();
    }

    /**
     * 保存硬度检测数据
     *
     * @param addCheckMainDataDto
     * @return
     */
    @Override
    public Result<?> addYDCheckData(AddCheckMainDataDto addCheckMainDataDto) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp bhjcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BHJCBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        if (addCheckMainDataDto == null) {
            return Result.error("参数对象不能为空！");
        }
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ZoneId zone = ZoneId.of("Asia/Shanghai");
            //新增
            if (addCheckMainDataDto.getId() == null || "".equals(addCheckMainDataDto.getId())) {
                IEntityData mainData = bhjcLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
                AssociationInfo ass = new AssociationInfo();
                ass.setValue("MomReportWorker", userId);
                mainChange.getPropertyChanges().put("MomReportWorker", ass);
                mainChange.getPropertyChanges().put("MomReportTime", addCheckMainDataDto.getMomReportTime() == null ? new Date() : Date.from(addCheckMainDataDto.getMomReportTime().atZone(zone).toInstant()));
                mainChange.getPropertyChanges().put("MomExecutionStatus", addCheckMainDataDto.getMomExecutionStatus());
                mainChange.getPropertyChanges().put("MomXBKId", addCheckMainDataDto.getMomXBKId());
                mainChange.getPropertyChanges().put("MomYQId", addCheckMainDataDto.getMomYQId());
                mainChange.getPropertyChanges().put("MomInspectionStandards", addCheckMainDataDto.getMomInspectionStandards());
                mainChange.getPropertyChanges().put("MomJobnumber", addCheckMainDataDto.getMomJobnumber());
                mainChange.getPropertyChanges().put("MomPartNumber", addCheckMainDataDto.getMomPartNumber());
                mainChange.getPropertyChanges().put("MomComponentNumber", addCheckMainDataDto.getMomComponentNumber());
                mainChange.getPropertyChanges().put("MomBatchNo", addCheckMainDataDto.getMomBatchNo());
                mainChange.getPropertyChanges().put("MomType", "1");
                mainChange.getPropertyChanges().put("MomCheckForm", addCheckMainDataDto.getMomCheckForm());
                mainChange.getPropertyChanges().put("MomMarker", addCheckMainDataDto.getMomMarker());
                mainChange.getPropertyChanges().put("MomWorkShopId", StringConvertUtil.isEmpty(addCheckMainDataDto.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : addCheckMainDataDto.getMomWorkShopId());
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMGLSYMBHJCBMX");
                ArrayList<String> list = new ArrayList<>();
                list.add(mainData.getID());
                for (AddCheckChildDataDto addCheckChildDataDto : addCheckMainDataDto.getList()) {
                    IEntityData childData = bhjcLcp.retrieveDefaultChild(nodeCodes, list);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    childChange.getPropertyChanges().put("MomDetectingLocation", addCheckChildDataDto.getMomDetectingLocation());
                    mainChange.addChildChangeSet("DGMOMGLSYMBHJCBMX", childChange);
                    ArrayList<String> nodeCodes1 = new ArrayList<>();
                    nodeCodes1.add("DGMOMGLSYMBHJCBJGB");
                    for (AddCheckEndDataDto addCheckEndDataDto : addCheckChildDataDto.getChildList()) {
                        IEntityData endData = bhjcLcp.retrieveDefaultChild(nodeCodes1, list);
                        ModifyChangeDetail endChange = new ModifyChangeDetail(endData.getID());
                        endChange.getPropertyChanges().put("MomBHJCMXId", childData.getID());
                        endChange.getPropertyChanges().put("MomYQId", addCheckEndDataDto.getMomYQId());
                        endChange.getPropertyChanges().put("MomData1", addCheckEndDataDto.getMomData1());
                        endChange.getPropertyChanges().put("MomData2", addCheckEndDataDto.getMomData2());
                        endChange.getPropertyChanges().put("MomData3", addCheckEndDataDto.getMomData3());
                        endChange.getPropertyChanges().put("MomData4", addCheckEndDataDto.getMomData4());
                        endChange.getPropertyChanges().put("MomEndCap", addCheckEndDataDto.getMomEndCap());
                        endChange.getPropertyChanges().put("MomIsQualified", addCheckEndDataDto.getMomIsQualified());
                        endChange.getPropertyChanges().put("MomDetectionTime", new Date());
                        AssociationInfo associationInfo = new AssociationInfo();
                        associationInfo.setValue("MomDetectionUser", userId);
                        endChange.getPropertyChanges().put("MomDetectionUser", associationInfo);
                        endChange.getPropertyChanges().put("DetectionUser", userName);
                        endChange.getPropertyChanges().put("MomComponentId", addCheckEndDataDto.getMomComponentId());
                        endChange.getPropertyChanges().put("MomMaterialQuality", addCheckEndDataDto.getMomMaterialQuality());
                        endChange.getPropertyChanges().put("MomSpecifications", addCheckEndDataDto.getMomSpecifications());
                        endChange.getPropertyChanges().put("MomIsEnd", addCheckEndDataDto.getMomIsEnd());
                        mainChange.addChildChangeSet("DGMOMGLSYMBHJCBJGB", endChange);
                    }
                }
                bhjcLcp.modify(mainChange);
            }
            //修改
            else {
                ModifyChangeDetail mainChange = new ModifyChangeDetail(addCheckMainDataDto.getId());
                AssociationInfo ass = new AssociationInfo();
                ass.setValue("MomReportWorker", userId);
                mainChange.getPropertyChanges().put("MomReportWorker", ass);
                mainChange.getPropertyChanges().put("MomReportTime", new Date());
                mainChange.getPropertyChanges().put("MomExecutionStatus", addCheckMainDataDto.getMomExecutionStatus());
                mainChange.getPropertyChanges().put("MomXBKId", addCheckMainDataDto.getMomXBKId());
                mainChange.getPropertyChanges().put("MomYQId", addCheckMainDataDto.getMomYQId());
                mainChange.getPropertyChanges().put("MomInspectionStandards", addCheckMainDataDto.getMomInspectionStandards());
                mainChange.getPropertyChanges().put("MomJobnumber", addCheckMainDataDto.getMomJobnumber());
                mainChange.getPropertyChanges().put("MomPartNumber", addCheckMainDataDto.getMomPartNumber());
                mainChange.getPropertyChanges().put("MomCheckForm", addCheckMainDataDto.getMomCheckForm());
                mainChange.getPropertyChanges().put("MomWorkShopId", StringConvertUtil.isEmpty(addCheckMainDataDto.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : addCheckMainDataDto.getMomWorkShopId());
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMGLSYMBHJCBMX");
                ArrayList<String> list = new ArrayList<>();
                list.add(addCheckMainDataDto.getId());
                for (AddCheckChildDataDto addCheckChildDataDto : addCheckMainDataDto.getList()) {
                    if (addCheckChildDataDto.getId() == null || "".equals(addCheckChildDataDto.getId())) {
                        IEntityData childData = bhjcLcp.retrieveDefaultChild(nodeCodes, list);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                        childChange.getPropertyChanges().put("MomDetectingLocation", addCheckChildDataDto.getMomDetectingLocation());
                        mainChange.addChildChangeSet("DGMOMGLSYMBHJCBMX", childChange);
                        ArrayList<String> nodeCodes1 = new ArrayList<>();
                        nodeCodes1.add("DGMOMGLSYMBHJCBJGB");
                        for (AddCheckEndDataDto addCheckEndDataDto : addCheckChildDataDto.getChildList()) {
                            IEntityData endData = bhjcLcp.retrieveDefaultChild(nodeCodes1, list);
                            ModifyChangeDetail endChange = new ModifyChangeDetail(endData.getID());
                            endChange.getPropertyChanges().put("MomBHJCMXId", childData.getID());
                            endChange.getPropertyChanges().put("MomYQId", addCheckEndDataDto.getMomYQId());
                            endChange.getPropertyChanges().put("MomData1", addCheckEndDataDto.getMomData1());
                            endChange.getPropertyChanges().put("MomData2", addCheckEndDataDto.getMomData2());
                            endChange.getPropertyChanges().put("MomData3", addCheckEndDataDto.getMomData3());
                            endChange.getPropertyChanges().put("MomData4", addCheckEndDataDto.getMomData4());
                            endChange.getPropertyChanges().put("MomEndCap", addCheckEndDataDto.getMomEndCap());
                            endChange.getPropertyChanges().put("MomIsQualified", addCheckEndDataDto.getMomIsQualified());
                            endChange.getPropertyChanges().put("MomDetectionTime", new Date());
                            AssociationInfo associationInfo = new AssociationInfo();
                            associationInfo.setValue("MomDetectionUser", userId);
                            endChange.getPropertyChanges().put("MomDetectionUser", associationInfo);
                            endChange.getPropertyChanges().put("DetectionUser", userName);
                            endChange.getPropertyChanges().put("MomComponentId", addCheckEndDataDto.getMomComponentId());
                            endChange.getPropertyChanges().put("MomMaterialQuality", addCheckEndDataDto.getMomMaterialQuality());
                            endChange.getPropertyChanges().put("MomSpecifications", addCheckEndDataDto.getMomSpecifications());
                            endChange.getPropertyChanges().put("MomIsEnd", addCheckEndDataDto.getMomIsEnd());
                            mainChange.addChildChangeSet("DGMOMGLSYMBHJCBJGB", endChange);
                        }
                    } else {
                        ModifyChangeDetail childChange = new ModifyChangeDetail(addCheckChildDataDto.getId());
                        childChange.getPropertyChanges().put("MomDetectingLocation", addCheckChildDataDto.getMomDetectingLocation());
                        childChange.getPropertyChanges().put("MomDataState", addCheckChildDataDto.getMomDataState());
                        mainChange.addChildChangeSet("DGMOMGLSYMBHJCBMX", childChange);
                        ArrayList<String> nodeCodes1 = new ArrayList<>();
                        nodeCodes1.add("DGMOMGLSYMBHJCBJGB");
                        for (AddCheckEndDataDto addCheckEndDataDto : addCheckChildDataDto.getChildList()) {
                            if (addCheckEndDataDto.getId() == null || "".equals(addCheckEndDataDto.getId())) {
                                IEntityData endData = bhjcLcp.retrieveDefaultChild(nodeCodes1, list);
                                ModifyChangeDetail endChange = new ModifyChangeDetail(endData.getID());
                                endChange.getPropertyChanges().put("MomBHJCMXId", addCheckChildDataDto.getId());
                                endChange.getPropertyChanges().put("MomYQId", addCheckEndDataDto.getMomYQId());
                                endChange.getPropertyChanges().put("MomData1", addCheckEndDataDto.getMomData1());
                                endChange.getPropertyChanges().put("MomData2", addCheckEndDataDto.getMomData2());
                                endChange.getPropertyChanges().put("MomData3", addCheckEndDataDto.getMomData3());
                                endChange.getPropertyChanges().put("MomData4", addCheckEndDataDto.getMomData4());
                                endChange.getPropertyChanges().put("MomEndCap", addCheckEndDataDto.getMomEndCap());
                                endChange.getPropertyChanges().put("MomIsQualified", addCheckEndDataDto.getMomIsQualified());
                                endChange.getPropertyChanges().put("MomDetectionTime", new Date());
                                AssociationInfo associationInfo = new AssociationInfo();
                                associationInfo.setValue("MomDetectionUser", userId);
                                endChange.getPropertyChanges().put("MomDetectionUser", associationInfo);
                                endChange.getPropertyChanges().put("DetectionUser", userName);
                                endChange.getPropertyChanges().put("MomComponentId", addCheckEndDataDto.getMomComponentId());
                                endChange.getPropertyChanges().put("MomMaterialQuality", addCheckEndDataDto.getMomMaterialQuality());
                                endChange.getPropertyChanges().put("MomSpecifications", addCheckEndDataDto.getMomSpecifications());
                                endChange.getPropertyChanges().put("MomIsEnd", addCheckEndDataDto.getMomIsEnd());
                                mainChange.addChildChangeSet("DGMOMGLSYMBHJCBJGB", endChange);
                            } else {
                                ModifyChangeDetail endChange = new ModifyChangeDetail(addCheckEndDataDto.getId());
                                endChange.getPropertyChanges().put("MomBHJCMXId", addCheckChildDataDto.getId());
                                endChange.getPropertyChanges().put("MomYQId", addCheckEndDataDto.getMomYQId());
                                endChange.getPropertyChanges().put("MomDataState", addCheckEndDataDto.getMomDataState());
                                endChange.getPropertyChanges().put("MomData1", addCheckEndDataDto.getMomData1());
                                endChange.getPropertyChanges().put("MomData2", addCheckEndDataDto.getMomData2());
                                endChange.getPropertyChanges().put("MomData3", addCheckEndDataDto.getMomData3());
                                endChange.getPropertyChanges().put("MomData4", addCheckEndDataDto.getMomData4());
                                endChange.getPropertyChanges().put("MomEndCap", addCheckEndDataDto.getMomEndCap());
                                endChange.getPropertyChanges().put("MomIsQualified", addCheckEndDataDto.getMomIsQualified());
                                endChange.getPropertyChanges().put("MomDetectionTime", new Date());
                                AssociationInfo associationInfo = new AssociationInfo();
                                associationInfo.setValue("MomDetectionUser", userId);
                                endChange.getPropertyChanges().put("MomDetectionUser", associationInfo);
                                endChange.getPropertyChanges().put("DetectionUser", userName);
                                endChange.getPropertyChanges().put("MomComponentId", addCheckEndDataDto.getMomComponentId());
                                endChange.getPropertyChanges().put("MomMaterialQuality", addCheckEndDataDto.getMomMaterialQuality());
                                endChange.getPropertyChanges().put("MomSpecifications", addCheckEndDataDto.getMomSpecifications());
                                endChange.getPropertyChanges().put("MomIsEnd", addCheckEndDataDto.getMomIsEnd());
                                mainChange.addChildChangeSet("DGMOMGLSYMBHJCBJGB", endChange);
                            }
                        }
                    }
                }
                bhjcLcp.modify(mainChange);
            }
            bhjcLcp.save();
            tran.commit();
            return Result.OK("保存成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("保存失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    @Override
    public Result<?> queryComp201(String partNumber) {
        if (StringConvertUtil.isEmpty(partNumber)) {
            return Result.error("部件图号不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            String sql = queryComp201Sql(partNumber);
            List<GetDataBydetectionSiteVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GetDataBydetectionSiteVo>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }

    private String queryComp201Sql(String partNumber) {
        return " WITH BASE_DATA AS (SELECT t.ID,\n" +
                "                          t.SEQNO,\n" +
                "                          t.COMPCODE,\n" +
                "                          t.COMPNAME,\n" +
                "                          t.LEN,\n" +
                "                          t.MRL,\n" +
                "                          t.PLMNAME,\n" +
                "                          t.PLMGUIGE,\n" +
                "                          t.DIAMETER,\n" +
                "                          t.THICK,\n" +
                "                          t.WALLTHICK,\n" +
                "                          t.LJLB,\n" +
                "                          t.SSBJBB,\n" +
                "                          t.ZJLXH,\n" +
                "                          t.DRAWING,\n" +
                "                          t.SSBJGUID\n" +
                "                   FROM DGMOMPTDGFGMCOMPONENT t\n" +
                "                   WHERE t.SSBJGUID IN (SELECT SSBJGUID\n" +
                "                                        FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                        WHERE DRAWING = '" + partNumber + "'\n" +
                "                                          AND SSBJBB = (SELECT MAX(SSBJBB)\n" +
                "                                                        FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                                        WHERE DRAWING = '" + partNumber + "'))),\n" +
                "     FIRST_LEVEL AS (SELECT DISTINCT SEQNO AS LEVEL1_SEQ\n" +
                "                     FROM BASE_DATA\n" +
                "                     WHERE SEQNO NOT LIKE '%/%'\n" +
                "                       AND SEQNO NOT LIKE '%-%'),\n" +
                "     CLEAN_DATA AS (SELECT ID,\n" +
                "                           SEQNO,\n" +
                "                           COMPCODE,\n" +
                "                           COMPNAME,\n" +
                "                           LEN,\n" +
                "                           MRL,\n" +
                "                           PLMNAME,\n" +
                "                           PLMGUIGE,\n" +
                "                           DIAMETER AS RAW_DIAMETER,\n" +
                "                           THICK    AS RAW_THICK,\n" +
                "                           WALLTHICK,\n" +
                "                           LJLB,\n" +
                "                           SSBJBB   AS MOMVERSION,\n" +
                "                           ZJLXH,\n" +
                "                           DRAWING,\n" +
                "                           CASE\n" +
                "                               WHEN PLMGUIGE IS NOT NULL THEN\n" +
                "                                   REGEXP_SUBSTR(REPLACE(REPLACE(PLMGUIGE, 'Φ', 'φ'), '×', 'x'), '[^;]+', 1, 1)\n" +
                "                               END  AS CLEAN_GUIGE\n" +
                "                    FROM BASE_DATA),\n" +
                "     PARSE_DATA AS (SELECT ID,\n" +
                "                           SEQNO,\n" +
                "                           COMPCODE,\n" +
                "                           COMPNAME,\n" +
                "                           LEN,\n" +
                "                           MRL,\n" +
                "                           PLMGUIGE,\n" +
                "                           RAW_DIAMETER,\n" +
                "                           RAW_THICK,\n" +
                "                           WALLTHICK,\n" +
                "                           LJLB,\n" +
                "                           MOMVERSION,\n" +
                "                           ZJLXH,\n" +
                "                           DRAWING,\n" +
                "                           CLEAN_GUIGE,\n" +
                "                           REGEXP_SUBSTR(CLEAN_GUIGE, '[0-9]+(\\.[0-9]+)?', 1, 1)             AS PARSE_DIAMETER,\n" +
                "                           REGEXP_SUBSTR(CLEAN_GUIGE, 'x([0-9]+(\\.[0-9]+)?)', 1, 1, NULL, 1) AS PARSE_WALLTHICK\n" +
                "                    FROM CLEAN_DATA)\n" +
                "SELECT ID,\n" +
                "       SEQNO,\n" +
                "       DRAWING,\n" +
                "       COMPCODE,\n" +
                "       COMPNAME,\n" +
                "       LEN,\n" +
                "       MRL,\n" +
                "       CASE WHEN PLMGUIGE LIKE 'δ%' THEN PARSE_WALLTHICK ELSE PARSE_DIAMETER END AS DIAMETER,\n" +
                "       CASE WHEN PLMGUIGE LIKE 'δ%' THEN PARSE_DIAMETER ELSE PARSE_WALLTHICK END AS WALLTHICK,\n" +
                "       LJLB,\n" +
                "       MOMVERSION\n" +
                "FROM PARSE_DATA\n" +
                "WHERE\n" +
                "    EXISTS (SELECT 1\n" +
                "            FROM FIRST_LEVEL\n" +
                "            WHERE SEQNO = LEVEL1_SEQ\n" +
                "               OR SEQNO LIKE LEVEL1_SEQ || '/%'\n" +
                "               OR SEQNO LIKE LEVEL1_SEQ || '-%')\n" +
                "    AND REGEXP_LIKE(COMPNAME, '管接头|管子|管座|短管|封头|筒身|套管')\n" +
                "ORDER BY ZJLXH ";
    }

    private String getYDTSCountSql(String batchId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select COUNT(1) COUNT \n" +
                "from DGMOMPTDGMOMGLLXWLGLLJPFBMX m\n" +
                "         left join DGMOMPTDGMOMGLLXWLGLLJPFB p on m.PARENTID = p.ID\n" +
                "         left join DGMOMPTDGMOMGLHQYSCZXBHBZMX b on b.ID = p.MOMBHBZMXID\n" +
                "where m.MOMDATASTATE = 0\n" +
                "  and p.MOMDATASTATE = 0\n" +
                "  and b.MOMDATASTATE = 0\n" +
                "  and b.MOMCOMPONENTBATCHID = '" + batchId + "'");
        return sb.toString();
    }

    private String getYDSelectListSql(WallThicknessMainQuery query) {
        StringBuilder sb = new StringBuilder();
        sb.append("  select a.ID,\n" +
                "       a.XBKID,\n" +
                "       a.MOMJOBNUMBER,\n" +
                "       a.MOMCOMPONENTDRAWINGNO,\n" +
                "       a.MOMPARTDRAWINGNUMBER,\n" +
                "       a.MOMBATCHNO,\n" +
                "       a.MOMBATCHPRODUCTIONORDERID,\n" +
                "       a.mrl,\n" +
                "       row_number() over (partition by a.MOMJOBNUMBER,a.MOMCOMPONENTDRAWINGNO order by TO_NUMBER(REGEXP_SUBSTR(a.MOMBATCHNO, '^\\d+')) ASC) rn\n" +
                "from (\n" +
                "         select b.ID,\n" +
                "                x.ID               XBKID,\n" +
                "                x.MOMJOBNUMBER,\n" +
                "                x.MOMCOMPONENTDRAWINGNO,\n" +
                "                x.MOMPARTDRAWINGNUMBER,\n" +
                "                x.MOMBATCHNO,\n" +
                "                x.MOMBATCHPRODUCTIONORDERID,\n" +
                "                (select res.mrl\n" +
                "                 from (\n" +
                "                          SELECT (MRL || ' φ' || DIAMETER || '×' || WALLTHICK) mrl,\n" +
                "                                 row_number() over (partition by DRAWING order by LEN desc ) rn\n" +
                "                          FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                          WHERE SSBJGUID IN (\n" +
                "                              SELECT SSBJGUID\n" +
                "                              FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                              WHERE DRAWING = '" + query.getPartsDrawingNumber() + "'\n" +
                "                                AND SSBJBB = (SELECT max(SSBJBB)\n" +
                "                                              FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                              WHERE DRAWING = '" + query.getPartsDrawingNumber() + "')\n" +
                "                          )\n" +
                "                            and (COMPNAME like '%筒身%'  or ljlb ='筒身' or ljlb ='管子' or ljlb ='减温器筒身')\n" +
                "                            and DRAWING like '%-0%'\n" +
                "                            and DRAWING = x.MOMPARTDRAWINGNUMBER\n" +
                "                          order by LEN desc\n" +
                "                      ) res\n" +
                "                   where 1 = 1\n" +
                "                   and res.rn = 1) mrl\n" +
                "         from DGMOMPTDGMOMGLLJEJKGLXBK x\n" +
                "                  left join DGMOMPTDGMOMGLSYMBHJCB b on b.MomXBKId = x.ID  and NVL(b.MOMTYPE,'1') = '1' \n" +
                "         where x.MOMDATASTATE = '0'\n" +
                "           and x.MOMMATERIALFORM = '2'\n" +
                "           AND NVL(x.MOMYDISTERMINATION, '0') != '1'\n" +
                "           and NVL(b.MOMDATASTATE,0) = 0\n" +
                "           and x.WORKSHOPLD = '" + (StringConvertUtil.isEmpty(query.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : query.getMomWorkShopId()) + "'\n" +
                "           and NVL(b.MOMEXECUTIONSTATUS,'0') = '" + query.getMomExecutionStatus() + "'\n");
        if (query.getJobNumber() != null && !"".equals(query.getJobNumber())) {
            sb.append(" and x.MOMJOBNUMBER LIKE '%" + query.getJobNumber() + "%' ");
        }
        if (query.getPartsDrawingNumber() != null && !"".equals(query.getPartsDrawingNumber())) {
            sb.append(" and x.MOMCOMPONENTDRAWINGNO LIKE '%" + query.getPartsDrawingNumber() + "%' ");
        }
        if (query.getProcessNumber() != null && !"".equals(query.getProcessNumber())) {
            sb.append(" and x.MOMBATCHNO LIKE '%" + query.getProcessNumber() + "%' ");
        }
        sb.append("      ) a\n" +
                " where 1 = 1 and a.mrl not like  '%装配件%'\n");
        if (query.getMrl() != null && !"".equals(query.getMrl())) {
            sb.append(" and a.mrl like '%" + query.getMrl() + "%' ");
        }
        return sb.toString();
    }

    private String getYDHomeListSql(WallThicknessMainQuery query) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select res.MOMJOBNUMBER,\n" +
                "       res.MOMCOMPONENTDRAWINGNO\n" +
                "from (\n" +
                "         select x.MOMJOBNUMBER,\n" +
                "                x.MOMCOMPONENTDRAWINGNO,\n" +
                "                x.MOMPARTDRAWINGNUMBER,\n" +
                "                x.MOMBATCHNO,\n" +
                "                row_number() over (partition by x.MOMJOBNUMBER,x.MOMCOMPONENTDRAWINGNO order by x.MOMBATCHNO) rn\n" +
                "         from DGMOMPTDGMOMGLLJEJKGLXBK x\n" +
                "                  left join DGMOMPTDGMOMGLSYMBHJCB b on b.MomXBKId = x.ID and NVL(b.MOMTYPE,'1') = '1' \n" +
                "         where x.MOMDATASTATE = '0'\n" +
                "           and x.MOMMATERIALFORM = '2'\n" +
                "           AND NVL(x.MOMYDISTERMINATION, '0') != '1'\n" +
                "           and x.WORKSHOPLD = '" + (StringConvertUtil.isEmpty(query.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : query.getMomWorkShopId()) + "'\n" +
                "     ) res\n" +
                "where res.rn = 1 ");
        if (query.getJobNumber() != null && !"".equals(query.getJobNumber())) {
            sb.append("  and res.MOMJOBNUMBER like '%" + query.getJobNumber() + "%' ");
        }
        if (query.getPartsDrawingNumber() != null && !"".equals(query.getPartsDrawingNumber())) {
            sb.append("  and res.MOMCOMPONENTDRAWINGNO like '%" + query.getPartsDrawingNumber() + "%' ");
        }
        return sb.toString();
    }

    private String getQueryScopeSql(GetDataBydetectionSiteVo data, String flag) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select f.MRBL,\n" +
                "       m.JCSX,\n" +
                "       m.JCXX,\n" +
                "       cz.MOMMATERIALQUALITY,\n" +
                "       cz.MOMYTHMATERIAL,\n" +
                "       m.MOMJOBNUMBER,\n" +
                "       m.MOMPARTSDRAWINGNUMBER,\n" +
                "       m.BCZ\n" +
                " from DGMOMPTDGMOMGLFGMWALLTHICKNESS f\n" +
                "         left join DGMOMPTDGMOMGLFGMWALLTHICKNEMX m on m.PARENTID = f.ID\n" +
                "         left join DGMOMPTDGMOMGLHQYCZGL cz on m.MOMMOMMATERIAL = cz.MOMMATERIALQUALITY\n" +
                " where f.MOMDATASTATE = 0\n" +
                "  and m.MOMDATASTATE = 0\n" +
                "  and f.MOMCJID = '" + data.getMomWorkShopId() + "'\n" +
                "  and f.MOMJCLE = '" + flag + "'\n" +
                "  and cz.MOMDATASTATE = 0\n" +
                "  and (cz.MOMMATERIALQUALITY = '" + data.getMRL() + "' or cz.MOMYTHMATERIAL = '" + data.getMRL() + "')");
        return sb.toString();
    }

    private String getDataBydetectionSiteSql(GetDataBydetectionSiteQuery query) {
        StringBuilder sb = new StringBuilder();
        sb.append(" WITH BASE_DATA AS (SELECT t.ID,\n" +
                "                          t.SEQNO,\n" +
                "                          t.COMPCODE,\n" +
                "                          t.COMPNAME,\n" +
                "                          t.LEN,\n" +
                "                          t.MRL,\n" +
                "                          t.PLMNAME,\n" +
                "                          t.PLMGUIGE,\n" +
                "                          t.DIAMETER,\n" +
                "                          t.THICK,\n" +
                "                          t.WALLTHICK,\n" +
                "                          t.LJLB,\n" +
                "                          t.SSBJBB,\n" +
                "                          t.ZJLXH,\n" +
                "                          t.DRAWING,\n" +
                "                          t.SSBJGUID\n" +
                "                   FROM DGMOMPTDGFGMCOMPONENT t\n" +
                "                   WHERE t.SSBJGUID IN (SELECT SSBJGUID\n" +
                "                                        FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                        WHERE DRAWING = '" + query.getMomPartNumber() + "'\n" +
                "                                          AND SSBJBB = (SELECT MAX(SSBJBB)\n" +
                "                                                        FROM DGMOMPTDGFGMCOMPONENT\n" +
                "                                                        WHERE DRAWING = '" + query.getMomPartNumber() + "'))),\n" +
                "     CLEAN_DATA AS (SELECT ID,\n" +
                "                           SEQNO,\n" +
                "                           COMPCODE,\n" +
                "                           COMPNAME,\n" +
                "                           LEN,\n" +
                "                           MRL,\n" +
                "                           PLMNAME,\n" +
                "                           PLMGUIGE,\n" +
                "                           DIAMETER AS RAW_DIAMETER,\n" +
                "                           THICK    AS RAW_THICK,\n" +
                "                           WALLTHICK,\n" +
                "                           LJLB,\n" +
                "                           SSBJBB   AS MOMVERSION,\n" +
                "                           ZJLXH,\n" +
                "                           DRAWING,\n" +
                "                           CASE\n" +
                "                               WHEN PLMGUIGE IS NOT NULL THEN\n" +
                "                                   CASE\n" +
                "                                       WHEN INSTR(REPLACE(REPLACE(PLMGUIGE, 'Φ', 'φ'), '×', 'x'), ';') > 0 THEN\n" +
                "                                           SUBSTR(\n" +
                "                                                   REPLACE(REPLACE(PLMGUIGE, 'Φ', 'φ'), '×', 'x'),\n" +
                "                                                   1,\n" +
                "                                                   INSTR(REPLACE(REPLACE(PLMGUIGE, 'Φ', 'φ'), '×', 'x'), ';') - 1\n" +
                "                                           )\n" +
                "                                       ELSE REPLACE(REPLACE(PLMGUIGE, 'Φ', 'φ'), '×', 'x')\n" +
                "                                       END\n" +
                "                               END  AS CLEAN_GUIGE\n" +
                "                    FROM BASE_DATA),\n" +
                "     PARSE_DATA AS (SELECT ID,\n" +
                "                           SEQNO,\n" +
                "                           COMPCODE,\n" +
                "                           COMPNAME,\n" +
                "                           LEN,\n" +
                "                           MRL,\n" +
                "                           PLMNAME,\n" +
                "                           PLMGUIGE,\n" +
                "                           RAW_DIAMETER,\n" +
                "                           RAW_THICK,\n" +
                "                           WALLTHICK,\n" +
                "                           LJLB,\n" +
                "                           MOMVERSION,\n" +
                "                           ZJLXH,\n" +
                "                           DRAWING,\n" +
                "                           CLEAN_GUIGE,\n" +
                "                           REGEXP_SUBSTR(CLEAN_GUIGE, '[0-9]+(\\.[0-9]+)?', 1, 1)             AS PARSE_DIAMETER,\n" +
                "                           REGEXP_SUBSTR(CLEAN_GUIGE, 'x([0-9]+(\\.[0-9]+)?)', 1, 1, NULL, 1) AS PARSE_WALLTHICK\n" +
                "                    FROM CLEAN_DATA)\n" +
                "SELECT ID,\n" +
                "       SEQNO,\n" +
                "       DRAWING,\n" +
                "       COMPCODE,\n" +
                "       COMPNAME,\n" +
                "       LEN,\n" +
                "       MRL,\n" +
                "       CASE\n" +
                "           WHEN PLMGUIGE LIKE 'δ%' THEN\n" +
                "               PARSE_WALLTHICK\n" +
                "           ELSE PARSE_DIAMETER\n" +
                "           END AS DIAMETER,\n" +
                "       CASE\n" +
                "           WHEN PLMGUIGE LIKE 'δ%' THEN\n" +
                "               PARSE_DIAMETER\n" +
                "           ELSE PARSE_WALLTHICK\n" +
                "           END AS WALLTHICK,\n" +
                "       LJLB,\n" +
                "       MOMVERSION\n" +
                "FROM PARSE_DATA\n" +
                "WHERE SUBSTR(SEQNO, 1, INSTR(SEQNO, '/') - 1) IN (SELECT SUBSTR(SEQNO, 1, INSTR(SEQNO, '/') - 1)\n" +
                "                                                  FROM BASE_DATA\n" +
                "                                                  WHERE (SEQNO LIKE '%/%' OR SEQNO LIKE '%-%')\n" +
                "                                                    AND DRAWING = '" + query.getMomComponentNumber() + "') ");

        if (query.getDetectionSite() != null && !"".equals(query.getDetectionSite()) && query.getDetectionSite().equals("筒身")) {
            sb.append("  and (COMPNAME like '%筒身%' or ljlb in ('筒身','减温器筒身','筒节')) \n" +
                    "    and COMPNAME not like '%筒身主体%' \n");
        }
        if (query.getDetectionSite() != null && !"".equals(query.getDetectionSite()) && query.getDetectionSite().equals("管子")) {
            sb.append("  and (COMPNAME like '%管接头%' OR COMPNAME like '%管子%' OR COMPNAME like '%管座%' OR COMPNAME like '%短管%' ) \n");
        }
        if (query.getDetectionSite() != null && !"".equals(query.getDetectionSite()) && query.getDetectionSite().equals("端盖")) {
            sb.append("  and COMPNAME like '%端盖%'\n");
        }
        if (query.getDetectionSite() != null && !"".equals(query.getDetectionSite()) && query.getDetectionSite().equals("异径管")) {
            sb.append("  and (COMPNAME like '%过渡管%' OR LJLB LIKE '%过渡管%' )\n");
        }
        if (query.getDetectionSite() != null && !"".equals(query.getDetectionSite()) && query.getDetectionSite().equals("三通")) {
            sb.append("  and COMPNAME like '%三通%'\n");
        }
        if (query.getDetectionSite() != null && !"".equals(query.getDetectionSite()) && query.getDetectionSite().equals("弯管")) {
            sb.append("  and (COMPNAME like '%弯头%' or LJLB like '%弯头%')\n");
        }
        sb.append("ORDER BY ZJLXH ");
        return sb.toString();
    }

    private String getQCStandardNameSql(String batchId) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT MOMLLEVELCODE\n" +
                "FROM DGMOMPTDGMOMGLYJYZZJY\n" +
                "WHERE MOMLEVELTYPE = '7'");
       /* sb.append(" select \n" +
                "       q.QCSTANDARDNAME\n" +
                "from DGMOMPTDISPATCHORDER o\n" +
                "         left join DGMOMPTWELDQCTASK q on o.ID = q.DISPATCHORDERID\n" +
                "where o.HASDELETED = 0\n" +
                "  and o.BATCHCOMPONENTORDERID = '" + batchId + "'\n" +
                "  and o.PROCESSNO IN (\n" +
                "    select b.MOMPROCESSCODE\n" +
                "    from DGMOMPTDGMOMGLFGMWALLTHICKNESS t\n" +
                "             left join DGMOMPTDGYJYSTANDARDPROCESS b on b.ID = t.MOMGXXXID\n" +
                "             left join DGMOMPTGCJMSYMGCGL g on t.MOMCJID = g.ID\n" +
                "    where t.MOMDATASTATE = 0 and t.MOMJCLE = '0' \n" +
                "      and g.MOMFACTORYNAME_CHS like '%101%'\n" +
                ") ");*/
        return sb.toString();
    }

    private String getMainListSql(WallThicknessMainQuery wallThicknessMainQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select a.ID,\n" +
                "       a.XBKID,\n" +
                "       a.MOMJOBNUMBER,\n" +
                "       a.MOMCOMPONENTDRAWINGNO,\n" +
                "       a.MOMPARTDRAWINGNUMBER,\n" +
                "       a.MOMBATCHNO,\n" +
                "       a.MOMBATCHPRODUCTIONORDERID\n" +
                "from (\n" +
                "select b.ID," +
                "       x.ID XBKID,\n" +
                "       x.MOMJOBNUMBER,\n" +
                "       x.MOMCOMPONENTDRAWINGNO,\n" +
                "       x.MOMPARTDRAWINGNUMBER,\n" +
                "       x.MOMBATCHNO,\n" +
                "       x.MOMBATCHPRODUCTIONORDERID,\n" +
                "        ROWNUM rn\n" +
                " from DGMOMPTDGMOMGLLJEJKGLXBK x\n" +
                " left join  DGMOMPTDGMOMGLSYMBHJCB b on b.MomXBKId = x.ID  and NVL(b.MOMTYPE,'0') = '0' \n" +
                " where x.MOMDATASTATE = '0'\n" +
                " and x.MOMMATERIALFORM = '2'\n" +
                " and NVL(x.MOMISTERMINATION,'0') != '1'\n" +
                " and nvl(b.MOMDATASTATE,0) = 0\n" +
                " and NVL(b.MOMEXECUTIONSTATUS,'0') = '" + wallThicknessMainQuery.getMomExecutionStatus() + "'\n" +
                " and x.WORKSHOPLD = '" + (StringConvertUtil.isEmpty(wallThicknessMainQuery.getMomWorkShopId()) ? EntityIdEnum.WORK_SHOP_ID_101.getMetaId() : wallThicknessMainQuery.getMomWorkShopId()) + "'\n" +
                "");
        if (wallThicknessMainQuery.getJobNumber() != null && !"".equals(wallThicknessMainQuery.getJobNumber())) {
            sb.append(" and x.MOMJOBNUMBER LIKE '%" + wallThicknessMainQuery.getJobNumber() + "%' ");
        }
        if (wallThicknessMainQuery.getPartsDrawingNumber() != null && !"".equals(wallThicknessMainQuery.getPartsDrawingNumber())) {
            sb.append(" and x.MOMCOMPONENTDRAWINGNO LIKE '%" + wallThicknessMainQuery.getPartsDrawingNumber() + "%' ");
        }
        if (wallThicknessMainQuery.getProcessNumber() != null && !"".equals(wallThicknessMainQuery.getProcessNumber())) {
            sb.append(" and x.MOMBATCHNO LIKE '%" + wallThicknessMainQuery.getProcessNumber() + "%' ");
        }
        sb.append(" AND ROWNUM <= (" + wallThicknessMainQuery.getCurrentPage() + " * " + wallThicknessMainQuery.getPageSize() + ") " +
                "      ) a\n" +
                " WHERE a.rn > ((" + wallThicknessMainQuery.getCurrentPage() + " - 1) * " + wallThicknessMainQuery.getPageSize() + ")");
        return sb.toString();
    }
}
