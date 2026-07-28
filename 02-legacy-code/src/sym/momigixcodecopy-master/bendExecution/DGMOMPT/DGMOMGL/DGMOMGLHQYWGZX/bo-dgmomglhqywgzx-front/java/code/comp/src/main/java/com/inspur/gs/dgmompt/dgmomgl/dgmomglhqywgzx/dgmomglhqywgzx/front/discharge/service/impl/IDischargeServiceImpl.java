package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.service.impl;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.query.DischargeQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.service.IDischargeService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.NumberToLetterConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.PipeCutter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.vo.ConfirmDischargeVo;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @name IDischargeServiceImpl
 * @title IDischargeServiceImpl.java
 * @Date 2024:11:25 18:42:40
 **/
@Service
public class IDischargeServiceImpl extends BaseService implements IDischargeService {
    @Override
    public IBqlExecuter getBqlExecuter() {
        super.getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        return super.getBqlExecuter();
    }

    private Logger log = LoggerFactory.getLogger(IDischargeServiceImpl.class);
    private static final ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
    private static final String WORK_SHOP_ID_104 = "a25ba54e-3a09-479b-aaff-d6b4181bce86";

    /**
     * 查询排料记录主列表数据
     *
     * @param dischargeQuery
     * @return
     */
    @Override
    public Result<?> getPLJLMainList(DischargeQuery dischargeQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        if (dischargeQuery == null || StringConvertUtil.isEmpty(dischargeQuery.getCjId())) {
            return Result.error("参数对象或者车间ID不能为空！");
        }
        try {
            String sql = getPLJLMainListSql(dischargeQuery);
            String countSql = getPLJLMainListCountSql(dischargeQuery);
            log.error("查询排料记录主列表数据sql: \n" + sql);
            List<PLJLMainVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<PLJLMainVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            return Result.OK(mainDataList, "查询成功", o == null ? 0 : Integer.valueOf(o.toString()));
        } catch (Throwable e) {
            e.printStackTrace();
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 查询排料记录子列表数据
     *
     * @param mainId
     * @return
     */
    @Override
    public Result<?> getPLJLMXList(String mainId) {
        if (mainId == null || "".equals(mainId)) {
            return Result.error("主表ID不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getPLJLMXListSql(mainId);
            log.info("查询排料记录子列表数据sql: \n" + sql);
            List<PLJLMXVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<PLJLMXVo>() {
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
     * 上传排料图
     *
     * @param savePLTDto
     * @return
     */
    @Override
    public Result<?> uploadPlt(SavePLTDto savePLTDto) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp plLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.PLJLMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ModifyChangeDetail detail = new ModifyChangeDetail(savePLTDto.getMainId());
            detail.getPropertyChanges().put("MomPltUrlId", savePLTDto.getUrlId());
            detail.getPropertyChanges().put("MomPlhtUrlId", savePLTDto.getUrlHtId());
            plLcp.modify(detail);
            plLcp.save();
            tran.commit();
            return Result.OK("保存成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("保存失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getPLJLMXListSql(String mainId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select m.ID,\n" +
                "       pf.MOMJOBNUMBER,\n" +
                "       pf.MOMPARTDRAWINGNO,\n" +
                "       pf.MOMCOMPONENTDRAWINGNO,\n" +
                "       pf.MOMMATERIAL,\n" +
                "       pf.MOMSPECIFICATION,\n" +
                "       pf.MOMCOMPONENTBATCHID,\n" +
                "       m.MOMTUBESECTIONNUMBER,\n" +
                "       m.ZFNUMBER,\n" +
                "       m.MOMWIDTH,\n" +
                "       m.MOMLENGTH,\n" +
                "       q.ID LJID,\n" +
                "       q.DRAWING,\n" +
                "       q.COMPNAME,\n" +
                "       q.MRL,\n" +
                "       q.WALLTHICK,\n" +
                "       q.DIAMETER,\n" +
                "       q.SINGLEWEIGHT,\n" +
                "       m.MOMRIGHTTUBELEN,\n" +
                "       m.MOMCONEJOINTWIDTH,\n" +
                "       q.LJLB\n" +
                "from DGMOMPTDGMOMGLLXWLGLLJPFBMX m\n" +
                "         left join DGMOMPTDGMOMGLLXWLGLLJPFB pf on m.PARENTID = pf.ID\n" +
                "         left join DGMOMPTDGFGMCOMPONENT q on q.ID = pf.MOMCOMPONENTID\n" +
                "where pf.MOMDATASTATE = 0\n" +
                "  and m.MOMDATASTATE = 0\n" +
                "  and pf.MOMPLJLBID = '" + mainId + "'  ");
        return sb.toString();
    }

    private String getPLJLMainListCountSql(DischargeQuery dischargeQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select COUNT(1) COUNT " +
                " from DGMOMPTMOMGLLJWLGLPLJLB \n" +
                " where MOMDATASTATE = '0' " +
                " and WORKSHOPLD = '" + dischargeQuery.getCjId() + "' ");
        if (dischargeQuery.getJobNumber() != null && !"".equals(dischargeQuery.getJobNumber())) {
            sb.append("   and MOMJOBNUMBER LIKE '%" + dischargeQuery.getJobNumber() + "%' ");
        }
        if (dischargeQuery.getPartsDrawingNumber() != null && !"".equals(dischargeQuery.getPartsDrawingNumber())) {
            sb.append("   and MOMCOMPONENTDRAWINGNO LIKE '%" + dischargeQuery.getPartsDrawingNumber() + "%' ");
        }
        return sb.toString();
    }

    /**
     * 部件选择
     *
     * @param dischargeQuery
     * @return
     */
    @Override
    public Result<?> getGHAndBjh(DischargeQuery dischargeQuery) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();

        if (StringConvertUtil.isEmpty(dischargeQuery.getCjId())){
            return Result.error("车间ID不能为空！");
        }
        try {
            String sql = getGHAndBjhSql(dischargeQuery);
            log.error("查询排料工号部件号sql: \n" + sql);
            List<GHAndBjhVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GHAndBjhVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 零件选择
     *
     * @param partIds
     * @return
     */
    @Override
    public Result<?> getCompSelection(List<String> partIds) {
        if (partIds == null || partIds.isEmpty()) {
            return Result.error("请选择部件信息！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String str = partIds.stream().map(e -> "'" + e + "'").collect(Collectors.joining(","));
            String sql = getCompSelectionSql(str);
            log.info("查询零件选择数据sql: \n" + sql);
            List<CompSelectionVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<CompSelectionVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }


    /**
     * 确认筒身信息 ----生成排料记录主表，拼法主表，拼法明细表数据
     *
     * @param confirmProcessMainDto
     * @return
     */
    @Override
    public Result<?> confirmTSInfo(ConfirmProcessMainDto confirmProcessMainDto) {
        if (confirmProcessMainDto == null || confirmProcessMainDto.getChildData() == null) {
            return Result.error("参数对象不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp plLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.PLJLMETAID.getMetaId());
        IStandardLcp pfLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LJPFMETAID.getMetaId());
        IStandardLcp batchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //根据生产订单查询是否已经存在104的排料主表数据
            List<IsExistPlDataVo> list = isExistPlData(confirmProcessMainDto);
            //新增排料记录表数据
            String plId = "";
            if (list == null || list.size() == 0) {
                IEntityData plData = plLcp.retrieveDefault();
                plId = plData.getID();
                ModifyChangeDetail plChange = new ModifyChangeDetail(plData.getID());
                plChange.getPropertyChanges().put("MomJobNumber", confirmProcessMainDto.getJobNumber());
                plChange.getPropertyChanges().put("MomComponentDrawingNo", confirmProcessMainDto.getPartsDrawingNumber());
                plChange.getPropertyChanges().put("WorkshopLd", confirmProcessMainDto.getWorkshopId());
                plChange.getPropertyChanges().put("MomProductionOrderId", confirmProcessMainDto.getScglId());
                plChange.getPropertyChanges().put("MomDischargerId", userId);
                plChange.getPropertyChanges().put("MomDischarger", userName);
                //未排料，最后走保存才会更改排料状态为已排料
                plChange.getPropertyChanges().put("MomIsDischarge", "1");
                plChange.getPropertyChanges().put("MomDataState", "0");
                plLcp.modify(plChange);
            } else {
                IsExistPlDataVo plData = list.get(0);
                plId = plData.getID();
            }
            ConfirmProcessChildDto childData = confirmProcessMainDto.getChildData();
            String sql = " select ID\n" +
                    "from DGMOMPTDGMOMGLLXWLGLLJPFB\n" +
                    "where MOMDATASTATE = 0\n" +
                    "  and MOMPARTORDERPLANID = '" + confirmProcessMainDto.getScglId() + "' and MOMCOMPONENTBATCHID = '" + childData.getBatchId() + "' ";
            List<IsExistPlDataVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<IsExistPlDataVo>() {
            });
            String pfId = "";
            //此零件下还没有保存筒节数据
            if (mainDataList == null || mainDataList.isEmpty()) {
                //生成拼法主表数据
                IEntityData pfData = pfLcp.retrieveDefault();
                pfId = pfData.getID();
            } else {
                IsExistPlDataVo dataVo = mainDataList.get(0);
                pfId = dataVo.getID();
            }
            ModifyChangeDetail pfChange = new ModifyChangeDetail(pfId);
            pfChange.getPropertyChanges().put("MomJobNumber", confirmProcessMainDto.getJobNumber());
            pfChange.getPropertyChanges().put("MomPartDrawingNo", confirmProcessMainDto.getPartsDrawingNumber());
            pfChange.getPropertyChanges().put("MomPartOrderPlanId", confirmProcessMainDto.getScglId());
            pfChange.getPropertyChanges().put("MomComponentDrawingNo", confirmProcessMainDto.getChildData().getDrawing());
            pfChange.getPropertyChanges().put("MomMaterial", confirmProcessMainDto.getChildData().getMrl());
            pfChange.getPropertyChanges().put("MomSpecification", childData.getSpecifications());
            pfChange.getPropertyChanges().put("WorkshopId", confirmProcessMainDto.getWorkshopId());
            pfChange.getPropertyChanges().put("MomPLJLBId", plId);
            pfChange.getPropertyChanges().put("MomComponentId", childData.getCompId());
            pfChange.getPropertyChanges().put("MomComponentBatchId", childData.getBatchId());
            pfChange.getPropertyChanges().put("MomIsGenerateDispatchOrder", "0");
            pfChange.getPropertyChanges().put("MomIsGenerateOrderBatch", "0");
            pfChange.getPropertyChanges().put("MomIsGenerateOrder", "0");
            ArrayList<String> childCode = new ArrayList<>();
            childCode.add("DGMOMGLLXWLGLLJPFBMX");
            ArrayList<String> mainId = new ArrayList<>();
            mainId.add(pfId);
            List<TubeDto> tjDatas = childData.getTjData();
            for (TubeDto tjData : tjDatas) {
                ModifyChangeDetail pfMxChange;
                String pfmxId = "";
                //已经保存过筒节数据，做修改
                if (tjData.getPfMxId() != null && !"".equals(tjData.getPfMxId())) {
                    pfmxId = tjData.getPfMxId();
                    pfMxChange = new ModifyChangeDetail(tjData.getPfMxId());
                } else {
                    IEntityData pfMxData = pfLcp.retrieveDefaultChild(childCode, mainId);
                    pfmxId = pfMxData.getID();
                    pfMxChange = new ModifyChangeDetail(pfMxData.getID());
                    pfMxChange.getPropertyChanges().put("momDataState", tjData.getMomDataState());
                }
                pfMxChange.getPropertyChanges().put("MomTubeSectionNumber", tjData.getMomTubeSectionNumber());
                pfMxChange.getPropertyChanges().put("MomWidth", tjData.getMomWidth());
                pfMxChange.getPropertyChanges().put("MomLength", tjData.getMomLength());
                pfMxChange.getPropertyChanges().put("ZFNumber", tjData.getZFNumber());
                pfMxChange.getPropertyChanges().put("MomConeJointWidth", tjData.getMomConeJointWidth());
                pfMxChange.getPropertyChanges().put("MomRightTubeLen", tjData.getMomRightTubeLen());
                pfMxChange.getPropertyChanges().put("WorkshopId", confirmProcessMainDto.getWorkshopId());
                pfChange.addChildChangeSet("DGMOMGLLXWLGLLJPFBMX", pfMxChange);
                pfLcp.modify(pfChange);
            }
            plLcp.save();
            pfLcp.save();
            batchOrderLcp.save();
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
     * 保存排料
     *
     * @param saveDischargeDto
     * @return
     */
    @Override
    public Result<?> saveDischarge(SaveDischargeDto saveDischargeDto) {
        if (saveDischargeDto == null ) {
            return Result.error("参数对象不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp compOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        IStandardLcp compBatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp plLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.PLJLMETAID.getMetaId());
        IStandardLcp hfbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HFBMETAID.getMetaId());
        IStandardLcp hfscjlbLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.HFSCJLBMETAID.getMetaId());
//        String userId = CAFContext.current.getCurrentSession().getUserId();
//        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String sql = getPLJLSql(saveDischargeDto.getScglId());
            Object o = getBqlExecuter().executeScalar(sql);
            if (o == null || "".equals(o)) {
                throw new Exception("根据生产订单ID未查询到排料记录数据！" + saveDischargeDto.getJobNumber() + "---------生产订单ID为：" + saveDischargeDto.getScglId());
            }
            ModifyChangeDetail plChange = new ModifyChangeDetail(o.toString());
            plChange.getPropertyChanges().put("MomIsDischarge", "0");
            plLcp.modify(plChange);
            plLcp.save();
            String dischargeSql = getConfirmDischargeSql(o.toString());
            List<ConfirmDischargeVo> mainDataList = getBqlExecuter().executeSelectStatement(dischargeSql, new BaseConvertToList<ConfirmDischargeVo>() {
            });
            if (mainDataList == null || mainDataList.isEmpty()) {
                throw new Exception("根据排料记录ID未查询到拼法数据，排料ID为：" + o);
            }
            Map<String, List<ConfirmDischargeVo>> collect = mainDataList.stream().collect(Collectors.groupingBy(ConfirmDischargeVo::getMOMCOMPONENTBATCHID));
            Set<String> keys = collect.keySet();
            for (String key : keys) {
                //零件围度
                List<ConfirmDischargeVo> confirmDischargeVos = collect.get(key);
                //根据分批ID查询分批订单绑定的工序为环缝接长的前置所有工序
                String getDispatcherOrderByBatchIdSql = getDispatcherOrderByBatchIdSql(key);
                List<ConfirmDischargeVo> disList = getBqlExecuter().executeSelectStatement(getDispatcherOrderByBatchIdSql, new BaseConvertToList<ConfirmDischargeVo>() {
                });
                if (CollectionUtils.isEmpty(disList)) {
                    throw new Exception("未查询到环缝接长的前置工序，分批id为：" + key);
                }
                ConfirmDischargeVo dischargeVo = confirmDischargeVos.get(0);
                //生成零件订单数据
                IEntityData compOrderData = compOrderLcp.retrieveDefault();
                compOrderData = compOrderLcp.clone(dischargeVo.getCOMPONENTORDERID(), compOrderData.getID(), null);
                ModifyChangeDetail compOrderChange = new ModifyChangeDetail(compOrderData.getID());
                compOrderChange.getPropertyChanges().put("componentDrawingCode", dischargeVo.getCODE());
                compOrderChange.getPropertyChanges().put("componentDrawingName", dischargeVo.getCOMPNAME());
                compOrderChange.getPropertyChanges().put("componentDrawingNumber", dischargeVo.getMOMCOMPONENTDRAWINGNO());
                compOrderChange.getPropertyChanges().put("componentGid", null);
                compOrderChange.getPropertyChanges().put("jobNumber", dischargeVo.getMOMJOBNUMBER());
                compOrderChange.getPropertyChanges().put("MomWorkshopld", dischargeVo.getWORKSHOPID());
                compOrderChange.getPropertyChanges().put("partOrderPlanId", dischargeVo.getMOMPRODUCTIONORDERID());
                compOrderChange.getPropertyChanges().put("partsDrawingName", dischargeVo.getMOMPARTSDRAWINGNAME());
                compOrderChange.getPropertyChanges().put("partsDrawingNumber", dischargeVo.getMOMPARTDRAWINGNO());
                compOrderChange.getPropertyChanges().put("pfId", dischargeVo.getPFID());
                compOrderChange.getPropertyChanges().put("hasDeleted", false);
                compOrderLcp.modify(compOrderChange);
                compOrderLcp.save();
                //生成零件分批订单数据
                IEntityData comBatchOrderData = compBatchOrderLcp.retrieveDefault();
                ModifyChangeDetail oldBatchChange = new ModifyChangeDetail(dischargeVo.getMOMCOMPONENTBATCHID());
                oldBatchChange.getPropertyChanges().put("layoutStatus", "1");
                compBatchOrderLcp.modify(oldBatchChange);
                comBatchOrderData = compBatchOrderLcp.clone(dischargeVo.getMOMCOMPONENTBATCHID(), comBatchOrderData.getID(), null);
                ModifyChangeDetail compBatchOrderChange = new ModifyChangeDetail(comBatchOrderData.getID());
                AssociationInfo gidAss = new AssociationInfo();
                gidAss.setValue("componentGid", "");
                compBatchOrderChange.getPropertyChanges().put("componentGid", gidAss);
                AssociationInfo ass = new AssociationInfo();
                ass.setValue("componentOrderId", compOrderData.getID());
                compBatchOrderChange.getPropertyChanges().put("componentOrderId", ass);
                compBatchOrderChange.getPropertyChanges().put("MomWorkshopld", dischargeVo.getCODE());
                compBatchOrderChange.getPropertyChanges().put("partOrderPlanId", dischargeVo.getMOMPRODUCTIONORDERID());
                compBatchOrderChange.getPropertyChanges().put("qty", 1);
                compBatchOrderChange.getPropertyChanges().put("layoutStatus", "0");
                compBatchOrderChange.getPropertyChanges().put("MomDischargeId", dischargeVo.getMOMPLJLBID());
                compBatchOrderChange.getPropertyChanges().put("material", dischargeVo.getMOMMATERIAL());
                compBatchOrderChange.getPropertyChanges().put("specification", dischargeVo.getMOMSPECIFICATION());
                compBatchOrderChange.getPropertyChanges().put("hasDeleted", false);
                compBatchOrderLcp.modify(compBatchOrderChange);
                compBatchOrderLcp.save();
                //生成派工单数据
                //零件的筒节数
                int tjNumber = confirmDischargeVos.size();
                int index = 0;
                for (ConfirmDischargeVo disData : disList) {
                    //总工时
                    BigDecimal[] baseHours = PipeCutter.dividePipe(disData.getBASETOTALMANHOUR(), tjNumber);
                    //单件工时
                    BigDecimal[] singleHours = PipeCutter.dividePipe(disData.getSINGLEMANHOUR(), tjNumber);
                    //准结工时
                    BigDecimal[] quaHours = PipeCutter.dividePipe(disData.getQUASIMANHOUR(), tjNumber);
                    index++;
                    for (int i = 0; i < tjNumber; i++) {
                        IEntityData data = dispatcherOrderLcp.retrieveDefault();
                        data = dispatcherOrderLcp.clone(disData.getID(), data.getID(), null);
                        ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                        detail.getPropertyChanges().put("baseTotalManHour", baseHours[i]);
                        detail.getPropertyChanges().put("singleManHour", singleHours[i]);
                        detail.getPropertyChanges().put("quasiManHour", quaHours[i]);
                        detail.getPropertyChanges().put("componentDrawingNumber", disData.getMOMCOMPONENTDRAWINGNO() + "-" + confirmDischargeVos.get(i).getMOMTUBESECTIONNUMBER());
                        dispatcherOrderLcp.modify(detail);
                    }
                }
                confirmDischargeVos = confirmDischargeVos.stream()
                        .filter(vo -> vo.getMOMTUBESECTIONNUMBER() != null && !vo.getMOMTUBESECTIONNUMBER().isEmpty())
                        .sorted(Comparator.comparing(ConfirmDischargeVo::getMOMTUBESECTIONNUMBER))
                        .collect(Collectors.toList());
                List<WeldSeamDto> list = new ArrayList<>();
                //处理需要生成环缝逻辑 数据条数 = 筒节数-1
                for (int i = 0; i < confirmDischargeVos.size() - 1; i++) {
                    WeldSeamDto dto = new WeldSeamDto();
                    dto.setMcId(confirmDischargeVos.get(i).getLJID());
                    dto.setMcLJLB(confirmDischargeVos.get(i).getLJLB());
                    dto.setMcMRL(confirmDischargeVos.get(i).getMRL());
                    dto.setMcSPEC(confirmDischargeVos.get(i).getPLMGUIGE());
                    dto.setZcId(confirmDischargeVos.get(i + 1).getLJID());
                    dto.setZcLJLB(confirmDischargeVos.get(i + 1).getLJLB());
                    dto.setZcMRL(confirmDischargeVos.get(i + 1).getMRL());
                    dto.setZcSPEC(confirmDischargeVos.get(i + 1).getPLMGUIGE());
                    dto.setHfCode("B" + (i + 1));
                    list.add(dto);
                }
                Map<String, List<WeldSeamDto>> grouped = list.stream()
                        .collect(Collectors.groupingBy(weldSeamDto -> weldSeamDto.getMcLJLB() + weldSeamDto.getMcMRL() + weldSeamDto.getMcSPEC() +
                                weldSeamDto.getZcLJLB() + weldSeamDto.getZcMRL() + weldSeamDto.getZcSPEC()));
                Set<String> strings = grouped.keySet();
                for (String hfKey : strings) {
                    WeldSeamDto weldSeamDto = grouped.get(hfKey).get(0);
                    IEntityData hfData = hfbLcp.retrieveDefault();
                    ModifyChangeDetail hfChange = new ModifyChangeDetail(hfData.getID());
                    hfChange.getPropertyChanges().put("MomPartOrderPlanId", saveDischargeDto.getScglId());
                    hfChange.getPropertyChanges().put("MomBatchComponentOrderId", key);
                    hfChange.getPropertyChanges().put("MomPLJLBId", o);
                    hfChange.getPropertyChanges().put("MomWeldTypeId", "4c9aacb1-ba54-47e3-8a63-d043318db14e");
                    hfChange.getPropertyChanges().put("MomWeldingNumber", grouped.get(hfKey).size());
                    hfChange.getPropertyChanges().put("MomParentComponentId", weldSeamDto.getMcId());
                    hfChange.getPropertyChanges().put("MomSubComponentId", weldSeamDto.getZcId());
                    hfChange.getPropertyChanges().put("WorkShopId", dischargeVo.getWORKSHOPID());
                    hfChange.getPropertyChanges().put("MomWeldCodingRange", "B1~B" + grouped.get(hfKey).size());
                    //母材材质
                    hfChange.getPropertyChanges().put("MomParentMaterial", weldSeamDto.getMcMRL());
                    //母材外径
                    hfChange.getPropertyChanges().put("MomParentOutsideDiameter", weldSeamDto.getMcSPEC().substring(weldSeamDto.getMcSPEC().indexOf("φ") + 1, weldSeamDto.getMcSPEC().indexOf("×")));
                    //母材壁厚
                    hfChange.getPropertyChanges().put("MomParentWallThickness", weldSeamDto.getMcSPEC().substring(weldSeamDto.getMcSPEC().indexOf("×")) + 1);
                    //子材材质
                    hfChange.getPropertyChanges().put("MomSubMaterial", weldSeamDto.getZcMRL());
                    //子材外径
                    hfChange.getPropertyChanges().put("MomSubOutsideDiameter", weldSeamDto.getZcSPEC().substring(weldSeamDto.getZcSPEC().indexOf("φ") + 1, weldSeamDto.getZcSPEC().indexOf("×")));
                    //子材壁厚
                    hfChange.getPropertyChanges().put("MomSubWallThickness", weldSeamDto.getZcSPEC().substring(weldSeamDto.getZcSPEC().indexOf("×")) + 1);
                    List<WeldSeamDto> weldSeamDtos = grouped.get(hfKey);
                    ArrayList<String> childCode = new ArrayList<>();
                    childCode.add("DGMOMGLLXHFMXB");
                    ArrayList<String> mainId = new ArrayList<>();
                    mainId.add(hfData.getID());
                    for (WeldSeamDto mxData : weldSeamDtos) {
                        IEntityData reportWorkMXData = hfbLcp.retrieveDefaultChild(childCode, mainId);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                        childChange.getPropertyChanges().put("MomWeldCode", mxData.getHfCode());
                        childChange.getPropertyChanges().put("WorkShopId", dischargeVo.getWORKSHOPID());
                        hfChange.addChildChangeSet("DGMOMGLLXHFMXB", childChange);
                        hfbLcp.modify(hfChange);
                    }
                    IEntityData hfjlData = hfscjlbLcp.retrieveDefault();
                    ModifyChangeDetail detail = new ModifyChangeDetail(hfjlData.getID());
                    detail.getPropertyChanges().put("MomWeldingId", hfData.getID());
                    detail.getPropertyChanges().put("MomPLJLBId", o);
                    detail.getPropertyChanges().put("MomWeldingNumber", 1);
                    detail.getPropertyChanges().put("WorkshopId", dischargeVo.getWORKSHOPID());
                    detail.getPropertyChanges().put("MomPartOrderPlanId", saveDischargeDto.getScglId());
                    hfscjlbLcp.modify(detail);
                }
                //生成纵缝逻辑 数据条数 = 筒节数
                List<WeldSeamDto> zflist = new ArrayList<>();
                //处理需要生成环缝逻辑 数据条数 = 筒节数
                for (int i = 0; i < confirmDischargeVos.size(); i++) {
                    ConfirmDischargeVo confirmDischargeVo = confirmDischargeVos.get(i);
                    int zf = confirmDischargeVo.getZFNUMBER().intValue();
                    for (int n = 1; n <= zf; n++) {
                        WeldSeamDto dto = new WeldSeamDto();
                        dto.setMcId(confirmDischargeVo.getLJID());
                        dto.setMcLJLB(confirmDischargeVo.getLJLB());
                        dto.setMcMRL(confirmDischargeVo.getMRL());
                        dto.setMcSPEC(confirmDischargeVo.getPLMGUIGE());
                        dto.setZcId(confirmDischargeVo.getLJID());
                        dto.setZcLJLB(confirmDischargeVo.getLJLB());
                        dto.setZcMRL(confirmDischargeVo.getMRL());
                        dto.setZcSPEC(confirmDischargeVo.getPLMGUIGE());
                        dto.setHfCode(NumberToLetterConverter.numberToLetter(i + 1) + n);
                        zflist.add(dto);
                    }
                }
                Map<String, List<WeldSeamDto>> zfCollect = zflist.stream()
                        .collect(Collectors.groupingBy(weldSeamDto -> weldSeamDto.getMcLJLB() + weldSeamDto.getMcMRL() + weldSeamDto.getMcSPEC() +
                                weldSeamDto.getZcLJLB() + weldSeamDto.getZcMRL() + weldSeamDto.getZcSPEC()));
                Set<String> keySet = zfCollect.keySet();
                for (String zfKey : keySet) {
                    WeldSeamDto weldSeamDto = zfCollect.get(zfKey).get(0);
                    IEntityData hfData = hfbLcp.retrieveDefault();
                    ModifyChangeDetail zfChange = new ModifyChangeDetail(hfData.getID());
                    zfChange.getPropertyChanges().put("MomPartOrderPlanId", saveDischargeDto.getScglId());
                    zfChange.getPropertyChanges().put("MomBatchComponentOrderId", key);
                    zfChange.getPropertyChanges().put("MomPLJLBId", o);
                    zfChange.getPropertyChanges().put("MomWeldTypeId", "4c9aacb1-ba54-47e3-8a63-d043318db14e");
                    zfChange.getPropertyChanges().put("MomWeldingNumber", zfCollect.get(zfKey).size());
                    zfChange.getPropertyChanges().put("MomParentComponentId", weldSeamDto.getMcId());
                    zfChange.getPropertyChanges().put("WorkShopId", dischargeVo.getWORKSHOPID());
                    zfChange.getPropertyChanges().put("MomSubComponentId", weldSeamDto.getZcId());
                    zfChange.getPropertyChanges().put("MomWeldCodingRange", "B1~B" + zfCollect.get(zfKey).size());
                    //母材材质
                    zfChange.getPropertyChanges().put("MomParentMaterial", weldSeamDto.getMcMRL());
                    //母材外径
                    zfChange.getPropertyChanges().put("MomParentOutsideDiameter", weldSeamDto.getMcSPEC().substring(weldSeamDto.getMcSPEC().indexOf("φ") + 1, weldSeamDto.getMcSPEC().indexOf("×")));
                    //母材壁厚
                    zfChange.getPropertyChanges().put("MomParentWallThickness", weldSeamDto.getMcSPEC().substring(weldSeamDto.getMcSPEC().indexOf("×")) + 1);
                    //子材材质
                    zfChange.getPropertyChanges().put("MomSubMaterial", weldSeamDto.getZcMRL());
                    //子材外径
                    zfChange.getPropertyChanges().put("MomSubOutsideDiameter", weldSeamDto.getZcSPEC().substring(weldSeamDto.getZcSPEC().indexOf("φ") + 1, weldSeamDto.getZcSPEC().indexOf("×")));
                    //子材壁厚
                    zfChange.getPropertyChanges().put("MomSubWallThickness", weldSeamDto.getZcSPEC().substring(weldSeamDto.getZcSPEC().indexOf("×")) + 1);
                    List<WeldSeamDto> weldSeamDtos = zfCollect.get(zfKey);
                    ArrayList<String> childCode = new ArrayList<>();
                    childCode.add("DGMOMGLLXHFMXB");
                    ArrayList<String> mainId = new ArrayList<>();
                    mainId.add(hfData.getID());
                    for (WeldSeamDto mxData : weldSeamDtos) {
                        IEntityData reportWorkMXData = hfbLcp.retrieveDefaultChild(childCode, mainId);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                        childChange.getPropertyChanges().put("MomWeldCode", mxData.getHfCode());
                        childChange.getPropertyChanges().put("WorkShopId", dischargeVo.getWORKSHOPID());
                        zfChange.addChildChangeSet("DGMOMGLLXHFMXB", childChange);
                        hfbLcp.modify(zfChange);
                    }
                    IEntityData zfjlData = hfscjlbLcp.retrieveDefault();
                    ModifyChangeDetail detail = new ModifyChangeDetail(zfjlData.getID());
                    detail.getPropertyChanges().put("MomWeldingId", hfData.getID());
                    detail.getPropertyChanges().put("MomPLJLBId", o);
                    detail.getPropertyChanges().put("MomWeldingNumber", 1);
                    detail.getPropertyChanges().put("WorkshopId", dischargeVo.getWORKSHOPID());
                    detail.getPropertyChanges().put("MomPartOrderPlanId", saveDischargeDto.getScglId());
                    hfscjlbLcp.modify(detail);
                }
            }
            dispatcherOrderLcp.save();
            hfbLcp.save();
            hfscjlbLcp.save();
            tran.commit();
            return Result.OK("保存成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("保存失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getPLJLSql(String scglId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select ID\n" +
                "from DGMOMPTMOMGLLJWLGLPLJLB\n" +
                "where MOMDATASTATE = 0\n" +
                "  and WORKSHOPLD = '" + WORK_SHOP_ID_104 + "'\n" +
                "  and MOMISDISCHARGE != '0'\n" +
                "  and MOMPRODUCTIONORDERID =  '" + scglId + "' ");
        return sb.toString();
    }

    private String getDispatcherOrderByBatchIdSql(String batchId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID,PROCESSSERIALNUMBER,PROCESSNAME,PROCESSNO,PROCESSCONTENT,QUASIMANHOUR,SINGLEMANHOUR,BASETOTALMANHOUR,COMPONENTDRAWINGNUMBER  MOMCOMPONENTDRAWINGNO\n" +
                "FROM DGMOMPTDISPATCHORDER\n" +
                "WHERE PROCESSSERIALNUMBER < (\n" +
                "    SELECT d.PROCESSSERIALNUMBER\n" +
                "    FROM DGMOMPTDISPATCHORDER d\n" +
                "             left join DGMOMPTCOMPONENTBATCHORDER b on d.BATCHCOMPONENTORDERID = b.ID\n" +
                "             left join DGMOMPTDGFGMCOMPONENT q on q.ID = b.COMPONENTGID\n" +
                "    WHERE d.HASDELETED = 0\n" +
                "      AND d.PROCESSNAME = '环缝接长'\n" +
                "      AND q.LJLB IN ('筒身', '筒节')\n" +
                "      AND d.BATCHCOMPONENTORDERID = '" + batchId + "'\n" +
                "        FETCH FIRST 1 ROWS ONLY\n" +
                ")\n" +
                "  AND BATCHCOMPONENTORDERID = '" + batchId + "' " +
                "  order by PROCESSSERIALNUMBER ASC");
        return sb.toString();
    }


    /**
     * 根据生产管理ID，分批ID查询排料信息记录
     *
     * @param scglId
     * @param batchId
     * @return
     */
    @Override
    public Result<?> getPlInfo(String scglId, String batchId) {
        if (scglId == null || "".equals(scglId)) {
            return Result.error("生产订单ID不能为空！");
        }
        if (batchId == null || "".equals(batchId)) {
            return Result.error("分批订单ID不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = " select p.ID PFID,\n" +
                    "       m.ID PFMXID,\n" +
                    "       m.MOMWIDTH,\n" +
                    "       m.MOMLENGTH MOMLENGT,\n" +
                    "       m.ZFNUMBER,\n" +
                    "       m.MOMRIGHTTUBELEN,\n" +
                    "       m.MOMCONEJOINTWIDTH,\n" +
                    "       m.MOMTUBESECTIONNUMBER\n" +
                    "from DGMOMPTDGMOMGLLXWLGLLJPFB p\n" +
                    "         left join DGMOMPTDGMOMGLLXWLGLLJPFBMX m on m.PARENTID = p.ID\n" +
                    "where p.MOMDATASTATE = 0 AND m.MOMDATASTATE = 0 \n" +
                    "  and p.MOMPARTORDERPLANID = '" + scglId + "'\n" +
                    "  and p.MOMCOMPONENTBATCHID = '" + batchId + "' ";
            log.error("根据生产管理ID，分批ID查询排料信息记录sql: \n" + sql);
            List<GetPlInfoVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GetPlInfoVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 根据拼法明细ID查询模板和模板明细数据
     *
     * @param pfMxId
     * @return
     */
    @Override
    public Result<?> selectProcessInfoByPfMxId(String pfMxId) {
        if (pfMxId == null || "".equals(pfMxId)) {
            return Result.error("拼法明细ID为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = selectProcessInfoByPfMxIdSql(pfMxId);
            log.error("根据拼法明细ID查询模板和模板明细数据sql: \n" + sql);
            List<SelectProcessInfoByPfMxIdVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<SelectProcessInfoByPfMxIdVo>() {
            });
            return Result.OK(mainDataList, "查询成功");
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 排料撤回  ---批量撤回
     *
     * @param mainIds
     * @return
     */
    @Override
    public Result<?> dischargeWithdrawal(List<String> mainIds) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        if (CollectionUtils.isEmpty(mainIds)) {
            return Result.error("参数不能为空！");
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (String mainId : mainIds) {
                //根据排料记录主表ID查询本次排料记录的排料零件订单分批ID，将原零件订单分批ID状态更新为未排料
                String updateLjBatchSql = " update DGMOMPTCOMPONENTBATCHORDER \n" +
                        "set LAYOUTSTATUS = '0' \n" +
                        "where id in (select MOMCOMPONENTBATCHID\n" +
                        "    from DGMOMPTDGMOMGLLXWLGLLJPFB\n" +
                        "    where MOMDATASTATE = 0\n" +
                        "      and MOMCOMPONENTBATCHID is not null\n" +
                        "      and MOMPLJLBID = '" + mainId + "') ";
                getBqlExecuter().executeBqlStatement(updateLjBatchSql);
                String deleteHfMxSql = " delete\n" +
                        "from DGMOMPTDGMOMGLLXHFMXB\n" +
                        "where ID in (select m.ID\n" +
                        "             FROM DGMOMPTDGMOMGLLXHFMXB m\n" +
                        "                      left join DGMOMPTDGMOMGLLXHFB h on h.ID = m.PARENTID\n" +
                        "             where m.MOMDATASTATE = 0\n" +
                        "               and h.MOMDATASTATE = 0\n" +
                        "               and h.MOMPLJLBID = '" + mainId + "') ";
                getBqlExecuter().executeBqlStatement(deleteHfMxSql);
                String deleteHfSql = " delete from DGMOMPTDGMOMGLLXHFB where MOMPLJLBID = '" + mainId + "' ";
                getBqlExecuter().executeBqlStatement(deleteHfSql);
                String deleteHfScSql = " delete from DGMOMPTDGMOMGLLXHFSCJLB where MOMPLJLBID = '" + mainId + "' ";
                getBqlExecuter().executeBqlStatement(deleteHfScSql);
                String deleteDisOrderSql = " delete\n" +
                        "from DGMOMPTDISPATCHORDER\n" +
                        "where BATCHCOMPONENTORDERID IN (\n" +
                        "    select ID\n" +
                        "    from DGMOMPTCOMPONENTBATCHORDER\n" +
                        "    where COMPONENTORDERID in (\n" +
                        "        select ID\n" +
                        "        from DGMOMPTCOMPONENTORDER\n" +
                        "        where PFID in (select distinct p.ID\n" +
                        "                       from DGMOMPTDGMOMGLLXWLGLLJPFB p\n" +
                        "                       where p.MOMPLJLBID = '" + mainId + "')\n" +
                        "    )) ";
                getBqlExecuter().executeBqlStatement(deleteDisOrderSql);
                String deleteBatchOrderSql = " delete\n" +
                        "from DGMOMPTCOMPONENTBATCHORDER\n" +
                        "where COMPONENTORDERID in (\n" +
                        "    select ID\n" +
                        "    from DGMOMPTCOMPONENTORDER\n" +
                        "    where PFID in (select distinct p.ID\n" +
                        "                   from DGMOMPTDGMOMGLLXWLGLLJPFB p\n" +
                        "                   where p.MOMPLJLBID = '" + mainId + "')\n" +
                        ") ";
                getBqlExecuter().executeBqlStatement(deleteBatchOrderSql);
                String deleteCompOrderSql = " delete from DGMOMPTCOMPONENTORDER\n" +
                        "where PFID in (select distinct p.ID\n" +
                        "               from DGMOMPTDGMOMGLLXWLGLLJPFB p\n" +
                        "               where p.MOMPLJLBID = '" + mainId + "') ";
                getBqlExecuter().executeBqlStatement(deleteCompOrderSql);
                //删除拼法明细记录
                String deletePfMcSql = " delete from DGMOMPTDGMOMGLLXWLGLLJPFBMX\n" +
                        "where PARENTID IN (select distinct p.ID\n" +
                        "                   from DGMOMPTDGMOMGLLXWLGLLJPFB p\n" +
                        "                   where p.MOMPLJLBID = '" + mainId + "') ";
                getBqlExecuter().executeBqlStatement(deletePfMcSql);
                String deletePFSql = " delete from DGMOMPTDGMOMGLLXWLGLLJPFB\n" +
                        "where MOMPLJLBID = '" + mainId + "' ";
                getBqlExecuter().executeBqlStatement(deletePFSql);
                String deletePlJlSql = " delete from DGMOMPTMOMGLLJWLGLPLJLB where ID = '" + mainId + "' ";
                getBqlExecuter().executeBqlStatement(deletePlJlSql);
                //删除探伤任务表 @TODO
            }
            tran.commit();
            return Result.OK("撤回成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("撤回失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }

    }

    private String selectProcessInfoByPfMxIdSql(String pfMxId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select g.ID MBMXID,\n" +
                "       m.ID MBID,\n" +
                "       m.MOMPROCESSTEMPLATENAME,\n" +
                "       g.MOMPROCESSCODE,\n" +
                "       g.MOMPROCESSNAME,\n" +
                "       g.MOMQUALITYPOINT,\n" +
                "       b.MOMPROCESSCONTENT,\n" +
                "       y.MOMTYPEWORKNAME,\n" +
                "       pl.ID PLXXID,\n" +
                "       pl.MOMWORKINGHOURS\n" +
                "from DGMOMPTDGMOMGLLJBZGXMXB g\n" +
                "    left join DGMOMPTDGMOMGLLJBZGXMB m on g.PARENTID = m.ID\n" +
                "         left join DGMOMPTDGYJYSTANDARDPROCESS b on g.MOMPROCESSID = b.ID\n" +
                "         left join DGMOMPTDGMOMGLYJYGZWH y on y.ID = b.MOMTYPEOFWORK\n" +
                "         left join DGMOMPTDGMOMGLSYMPLGXXXJLB pl on g.ID = pl.MOMPROCESSTEMPLATEMXID\n" +
                "where g.MOMDATASTATE = 0\n" +
                "  and NVL(pl.MOMDATASTATE, 0) = 0\n" +
                "  and pl.MOMPFMXID = '" + pfMxId + "' ");
        return sb.toString();
    }


    /**
     * 查询工序模板
     *
     * @param ljlb
     * @return
     */
    @Override
    public Result<?> getProcessTemplate(String ljlb) {
        if (ljlb == null || "".equals(ljlb)) {
            return Result.error("零件类别不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getProcessTemplateSql(ljlb);
            log.info("查询工序模板数据sql: \n" + sql);
            List<ProcessTemplateVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ProcessTemplateVo>() {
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
     * 查询工序模板明细
     *
     * @param gxId
     * @return
     */
    @Override
    public Result<?> getProcessTemplateMx(String gxId) {
        if (gxId == null || "".equals(gxId)) {
            return Result.error("工序ID不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String sql = getProcessTemplateMxSql(gxId);
            log.info("查询工序模板明细数据sql: \n" + sql);
            List<ProcessTemplateMxVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ProcessTemplateMxVo>() {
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
     * 确认工序维护   弃用
     *
     * @param confirmProcessMainDto
     * @return
     */
    @Override
    public Result<?> confirmProcess(ConfirmProcessMainDto confirmProcessMainDto) {
        if (confirmProcessMainDto == null || confirmProcessMainDto.getChildData() == null) {
            return Result.error("数据不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp plgxxxLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.PLGXXXJLBMETAID.getMetaId());
        IStandardLcp plLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.PLJLMETAID.getMetaId());
        IStandardLcp pfLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LJPFMETAID.getMetaId());
        IStandardLcp batchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //根据工号查询是否已经存在相同工号的104的排料主表数据
            List<IsExistPlDataVo> list = isExistPlData(confirmProcessMainDto);
            //新增排料记录表数据
            String plId = "";
            if (list == null || list.size() == 0) {
                IEntityData plData = plLcp.retrieveDefault();
                plId = plData.getID();
                ModifyChangeDetail plChange = new ModifyChangeDetail(plData.getID());
                plChange.getPropertyChanges().put("MomJobNumber", confirmProcessMainDto.getJobNumber());
                plChange.getPropertyChanges().put("MomComponentDrawingNo", confirmProcessMainDto.getPartsDrawingNumber());
                plChange.getPropertyChanges().put("WorkshopLd", confirmProcessMainDto.getWorkshopId());
                plChange.getPropertyChanges().put("MomProductionOrderId", confirmProcessMainDto.getScglId());
//                plChange.getPropertyChanges().put("MomDischargingTime", new Date());
                plChange.getPropertyChanges().put("MomDischargerId", userId);
                plChange.getPropertyChanges().put("MomDischarger", userName);
                plChange.getPropertyChanges().put("MomIsDischarge", "1");
                plChange.getPropertyChanges().put("MomDataState", "0");
                plLcp.modify(plChange);
            } else {
                IsExistPlDataVo plData = list.get(0);
                plId = plData.getID();
                ModifyChangeDetail plChange = new ModifyChangeDetail(plData.getID());
                plChange.getPropertyChanges().put("MomComponentDrawingNo", plData.getMOMCOMPONENTDRAWINGNO().contains(confirmProcessMainDto.getPartsDrawingNumber()) ?
                        plData.getMOMCOMPONENTDRAWINGNO() : plData.getMOMCOMPONENTDRAWINGNO() + "," + confirmProcessMainDto.getPartsDrawingNumber());
                plChange.getPropertyChanges().put("MomProductionOrderId", plData.getMOMPRODUCTIONORDERID().contains(confirmProcessMainDto.getScglId()) ?
                        plData.getMOMPRODUCTIONORDERID() : plData.getMOMPRODUCTIONORDERID() + "," + confirmProcessMainDto.getScglId());
                plLcp.modify(plChange);
            }
            ConfirmProcessChildDto childData = confirmProcessMainDto.getChildData();
            String sql = " select ID\n" +
                    "from DGMOMPTDGMOMGLLXWLGLLJPFB\n" +
                    "where MOMDATASTATE = 0\n" +
                    "  and MOMPARTORDERPLANID = '" + confirmProcessMainDto.getScglId() + "' and MOMCOMPONENTBATCHID = '" + childData.getBatchId() + "' ";
            List<IsExistPlDataVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<IsExistPlDataVo>() {
            });
            String pfId = "";
            //此零件下还没有保存筒节数据
            if (mainDataList == null || mainDataList.size() == 0) {
                //生成拼法主表数据
                IEntityData pfData = pfLcp.retrieveDefault();
                pfId = pfData.getID();
            } else {
                IsExistPlDataVo dataVo = mainDataList.get(0);
                pfId = dataVo.getID();
            }
            ModifyChangeDetail pfChange = new ModifyChangeDetail(pfId);
            pfChange.getPropertyChanges().put("MomJobNumber", confirmProcessMainDto.getJobNumber());
            pfChange.getPropertyChanges().put("MomPartDrawingNo", confirmProcessMainDto.getPartsDrawingNumber());
            pfChange.getPropertyChanges().put("MomPartOrderPlanId", confirmProcessMainDto.getScglId());
            pfChange.getPropertyChanges().put("MomComponentDrawingNo", confirmProcessMainDto.getChildData().getDrawing());
            pfChange.getPropertyChanges().put("MomMaterial", confirmProcessMainDto.getChildData().getMrl());
            pfChange.getPropertyChanges().put("MomSpecification", childData.getSpecifications());
            pfChange.getPropertyChanges().put("WorkshopId", confirmProcessMainDto.getWorkshopId());
            pfChange.getPropertyChanges().put("MomPLJLBId", plId);
            pfChange.getPropertyChanges().put("MomComponentId", childData.getCompId());
            pfChange.getPropertyChanges().put("MomComponentBatchId", childData.getBatchId());
            pfChange.getPropertyChanges().put("MomIsGenerateDispatchOrder", "0");
            pfChange.getPropertyChanges().put("MomIsGenerateOrderBatch", "0");
            pfChange.getPropertyChanges().put("MomIsGenerateOrder", "0");
            ArrayList<String> childCode = new ArrayList<>();
            childCode.add("DGMOMGLLXWLGLLJPFBMX");
            ArrayList<String> mainId = new ArrayList<>();
            mainId.add(pfId);
           /* TubeDto tjData = childData.getTjData();
            ModifyChangeDetail pfMxChange;
            String pfmxId = "";
            //已经保存过筒节数据，做修改
            if (tjData.getPfMxId() != null && !"".equals(tjData.getPfMxId())) {
                pfmxId = tjData.getPfMxId();
                pfMxChange = new ModifyChangeDetail(tjData.getPfMxId());
            } else {
                IEntityData pfMxData = pfLcp.retrieveDefaultChild(childCode, mainId);
                pfmxId = pfMxData.getID();
                pfMxChange = new ModifyChangeDetail(pfMxData.getID());
                pfMxChange.getPropertyChanges().put("momDataState", tjData.getMomDataState());
            }
            pfMxChange.getPropertyChanges().put("MomTubeSectionNumber", tjData.getMomTubeSectionNumber());
            pfMxChange.getPropertyChanges().put("MomWidth", tjData.getMomWidth());
            pfMxChange.getPropertyChanges().put("MomLength", tjData.getMomLength());
            pfMxChange.getPropertyChanges().put("ZFNumber", tjData.getZFNumber());
            pfMxChange.getPropertyChanges().put("WorkshopId", confirmProcessMainDto.getWorkshopId());
            pfMxChange.getPropertyChanges().put("MomBy10", tjData.getMomProcessTemplateId());
            pfChange.addChildChangeSet("DGMOMGLLXWLGLLJPFBMX", pfMxChange);
            pfLcp.modify(pfChange);*/
            //更新选中零件的分批订单状态为已排料
/*            String batchId = childData.getBatchId();
            ModifyChangeDetail batchChange = new ModifyChangeDetail(batchId);
            batchChange.getPropertyChanges().put("layoutStatus", "1");
            batchOrderLcp.modify(batchChange);*/
            //写入排料工序信息记录表
        /*    List<ConfirmProcessDto> endDataList = confirmProcessMainDto.getChildData().getTjData().getEndData();
            for (ConfirmProcessDto mxVo : endDataList) {
                //新增
                if (mxVo.getPlxxId() == null || "".equals(mxVo.getPlxxId())) {
                    IEntityData data = plgxxxLcp.retrieveDefault();
                    ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                    detail.getPropertyChanges().put("MomProcessTemplateId", mxVo.getMomProcessTemplateId());
                    detail.getPropertyChanges().put("MomScglId", mxVo.getMomScglId());
                    detail.getPropertyChanges().put("MomCompBatchId", mxVo.getMomCompBatchId());
                    detail.getPropertyChanges().put("MomProcessTemplateMxId", mxVo.getMomProcessTemplateMxId());
                    detail.getPropertyChanges().put("MomWorkingHours", mxVo.getMomWorkingHours());
                    detail.getPropertyChanges().put("MomPfMxId", pfmxId);
                    plgxxxLcp.modify(detail);
                } else {
                    ModifyChangeDetail detail = new ModifyChangeDetail(mxVo.getPlxxId());
                    detail.getPropertyChanges().put("MomProcessTemplateId", mxVo.getMomProcessTemplateId());
                    detail.getPropertyChanges().put("MomScglId", mxVo.getMomScglId());
                    detail.getPropertyChanges().put("MomCompBatchId", mxVo.getMomCompBatchId());
                    detail.getPropertyChanges().put("MomProcessTemplateMxId", mxVo.getMomProcessTemplateMxId());
                    detail.getPropertyChanges().put("MomWorkingHours", mxVo.getMomWorkingHours());
                    detail.getPropertyChanges().put("MomDataState", mxVo.getMomDataState());
                    detail.getPropertyChanges().put("MomPfMxId", pfmxId);
                    plgxxxLcp.modify(detail);
                }
            }*/
            plLcp.save();
            plgxxxLcp.save();
            pfLcp.save();
            batchOrderLcp.save();
            tran.commit();
            return Result.OK("保存成功！");
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            return Result.error("保存失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 确认排料
     *
     * @param confirmDischargeDto
     * @return
     */
    @Override
    public Result<?> ConfirmDischarge(ConfirmDischargeDto confirmDischargeDto) {
        if (confirmDischargeDto == null || confirmDischargeDto.getProductOrderIds() == null) {
            return Result.error("参数不能为空！");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp compOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        IStandardLcp compBatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp plLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.PLJLMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<String> productOrderIds = confirmDischargeDto.getProductOrderIds();
            String s = StringConvertUtil.listConvertOrString(productOrderIds, "MOMPRODUCTIONORDERID");
            String sql = " select ID\n" +
                    "from DGMOMPTMOMGLLJWLGLPLJLB\n" +
                    "where MOMDATASTATE = 0\n" +
                    "  and WORKSHOPLD = 'a25ba54e-3a09-479b-aaff-d6b4181bce86'\n" +
                    "  and MOMISDISCHARGE != '0'\n" +
                    "  and (" + s + ") ";
            Object o = getBqlExecuter().executeScalar(sql);
            if (o == null || "".equals(o)) {
                throw new Exception("根据工号，生产订单ID未查询到排料记录数据！" + confirmDischargeDto.getJobNumber() + "---------" + StringConvertUtil.listConvertInString(productOrderIds));
            }
            ModifyChangeDetail plChange = new ModifyChangeDetail(o.toString());
            plChange.getPropertyChanges().put("MomIsDischarge", "0");
            plLcp.modify(plChange);
            plLcp.save();
            String dischargeSql = getConfirmDischargeSql(o.toString());
            List<ConfirmDischargeVo> mainDataList = getBqlExecuter().executeSelectStatement(dischargeSql, new BaseConvertToList<ConfirmDischargeVo>() {
            });
            if (mainDataList == null || mainDataList.size() == 0) {
                throw new Exception("根据排料记录ID未查询到拼法数据，排料ID为：" + o);
            }
            Map<String, List<ConfirmDischargeVo>> collect = mainDataList.stream().collect(Collectors.groupingBy(ConfirmDischargeVo::getPFID));
            Set<String> keys = collect.keySet();
            for (String key : keys) {
                //零件围度
                List<ConfirmDischargeVo> confirmDischargeVos = collect.get(key);
                Map<String, List<ConfirmDischargeVo>> pfmxs = confirmDischargeVos.stream().collect(Collectors.groupingBy(ConfirmDischargeVo::getPFMXID));
                Set<String> pfmxKeys = pfmxs.keySet();
                //筒节数
                int index = 0;
                for (String pfmxKey : pfmxKeys) {
                    List<ConfirmDischargeVo> dischargeVos = pfmxs.get(pfmxKey);
                    ConfirmDischargeVo dischargeVo = dischargeVos.get(0);
                    //生成零件订单数据
                    IEntityData compOrderData = compOrderLcp.retrieveDefault();
                    ModifyChangeDetail compOrderChange = new ModifyChangeDetail(compOrderData.getID());
                    compOrderChange.getPropertyChanges().put("componentDrawingCode", dischargeVo.getCODE());
                    compOrderChange.getPropertyChanges().put("componentDrawingName", dischargeVo.getCOMPNAME());
                    compOrderChange.getPropertyChanges().put("componentDrawingNumber", dischargeVo.getMOMCOMPONENTDRAWINGNO() + "-" + (index + 1));
                    compOrderChange.getPropertyChanges().put("componentGid", key);
                    compOrderChange.getPropertyChanges().put("jobNumber", dischargeVo.getMOMJOBNUMBER());
                    compOrderChange.getPropertyChanges().put("MomWorkshopld", WORK_SHOP_ID_104);
                    compOrderChange.getPropertyChanges().put("partOrderPlanId", dischargeVo.getMOMPRODUCTIONORDERID());
                    compOrderChange.getPropertyChanges().put("partsDrawingName", dischargeVo.getMOMPARTSDRAWINGNAME());
                    compOrderChange.getPropertyChanges().put("partsDrawingNumber", dischargeVo.getMOMPARTDRAWINGNO());
                    compOrderChange.getPropertyChanges().put("pfId", dischargeVo.getPFID());
                    compOrderChange.getPropertyChanges().put("hasDeleted", false);
                    compOrderLcp.modify(compOrderChange);
                    //生成零件分批订单数据
                    IEntityData comBatchOrderData = compBatchOrderLcp.retrieveDefault();
                    ModifyChangeDetail compBatchOrderChange = new ModifyChangeDetail(comBatchOrderData.getID());
                    AssociationInfo gidAss = new AssociationInfo();
                    gidAss.setValue("componentGid", key);
                    compBatchOrderChange.getPropertyChanges().put("componentGid", gidAss);
                    AssociationInfo ass = new AssociationInfo();
                    ass.setValue("componentOrderId", compOrderData.getID());
                    compBatchOrderChange.getPropertyChanges().put("componentOrderId", ass);
                    compBatchOrderChange.getPropertyChanges().put("MomWorkshopld", WORK_SHOP_ID_104);
                    compBatchOrderChange.getPropertyChanges().put("partOrderPlanId", dischargeVo.getMOMPRODUCTIONORDERID());
                    compBatchOrderChange.getPropertyChanges().put("Qty", 1);
                    compBatchOrderChange.getPropertyChanges().put("layoutStatus", "1");
                    compBatchOrderChange.getPropertyChanges().put("MomDischargeId", dischargeVo.getMOMPLJLBID());
                    compBatchOrderChange.getPropertyChanges().put("material", dischargeVo.getMOMMATERIAL());
                    compBatchOrderChange.getPropertyChanges().put("specification", dischargeVo.getMOMSPECIFICATION());
                    compBatchOrderChange.getPropertyChanges().put("hasDeleted", false);
                    compBatchOrderLcp.modify(compBatchOrderChange);
                    //生成派工单数据
                    List<ConfirmDischargeVo> gxList = pfmxs.get(pfmxKey);
                    for (int m = 0; m < gxList.size(); m++) {
                        ConfirmDischargeVo confirmDischargeVo = gxList.get(m);
                        IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieveDefault();
                        ModifyChangeDetail dispatcherOrderChange = new ModifyChangeDetail(dispatcherOrderData.getID());
                        dispatcherOrderChange.getPropertyChanges().put("batchComponentOrderId", comBatchOrderData.getID());
                        dispatcherOrderChange.getPropertyChanges().put("componentDrawingName", confirmDischargeVo.getCOMPNAME());
                        dispatcherOrderChange.getPropertyChanges().put("componentDrawingNumber", confirmDischargeVo.getMOMCOMPONENTDRAWINGNO() + "-" + (index + 1));
                        dispatcherOrderChange.getPropertyChanges().put("componentGid", key);
                        dispatcherOrderChange.getPropertyChanges().put("MomWorkshopld", WORK_SHOP_ID_104);
                        dispatcherOrderChange.getPropertyChanges().put("partOrderPlanId", confirmDischargeVo.getMOMPRODUCTIONORDERID());
                        dispatcherOrderChange.getPropertyChanges().put("partsDrawingName", confirmDischargeVo.getMOMPARTSDRAWINGNAME());
                        dispatcherOrderChange.getPropertyChanges().put("partsDrawingNumber", confirmDischargeVo.getMOMPARTDRAWINGNO());
                        dispatcherOrderChange.getPropertyChanges().put("processSerialNumber", String.valueOf(m));
                        dispatcherOrderChange.getPropertyChanges().put("processName", confirmDischargeVo.getPROCESSNAME());
                        dispatcherOrderChange.getPropertyChanges().put("processNo", confirmDischargeVo.getPROCESSNO());
                        dispatcherOrderChange.getPropertyChanges().put("processContent", confirmDischargeVo.getPROCESSCONTENT());
                        dispatcherOrderChange.getPropertyChanges().put("hasDeleted", false);
                        dispatcherOrderChange.getPropertyChanges().put("baseTotalManHour", new BigDecimal(confirmDischargeVo.getMOMWORKINGHOURS() == null || "".equals(confirmDischargeVo.getMOMWORKINGHOURS()) ? "0" : confirmDischargeVo.getMOMWORKINGHOURS()));
                        dispatcherOrderLcp.modify(dispatcherOrderChange);
                    }
                }
                index++;
            }
            compOrderLcp.save();
            compBatchOrderLcp.save();
            dispatcherOrderLcp.save();
            tran.commit();
            return Result.OK("排料成功！");
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            return Result.error("排料失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getConfirmDischargeSql(String plId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select pf.ID PFID,\n" +
                "       pf.MOMJOBNUMBER,\n" +
                "       pf.MOMPARTDRAWINGNO,\n" +
                "       s.MOMPARTSDRAWINGNAME,\n" +
                "       pf.MOMPRODUCTIONORDERID,\n" +
                "       pf.MOMCOMPONENTBATCHID,\n" +
                "       pf.MOMCOMPONENTDRAWINGNO,\n" +
                "       pf.WORKSHOPID,\n" +
                "       pf.MOMPLJLBID,\n" +
                "       q.ID  LJID,\n" +
                "       q.CODE,\n" +
                "       q.COMPNAME,\n" +
                "       q.LJLB,\n" +
                "       q.MRL,\n" +
                "       ('φ' || q.DIAMETER || '×' || q.WALLTHICK) PLMGUIGE,\n" +
                "       mx.ID PFMXID,\n" +
                "       mx.MOMMATERIAL,\n" +
                "       mx.MOMSPECIFICATION,\n" +
                "       b.COMPONENTORDERID,\n" +
                "       mx.MomTubeSectionNumber,\n" +
                "       mx.MomWidth,\n" +
                "       mx.MomLength,\n" +
                "       mx.ZFNumber\n" +
                "from DGMOMPTDGMOMGLLXWLGLLJPFB pf\n" +
                "         left join DGMOMPTDGMOMGLLXWLGLLJPFBMX mx on mx.PARENTID = pf.ID\n" +
                "         left join DGMOMPTDGMOMGLCLFSCGL s on s.ID = pf.MOMPRODUCTIONORDERID\n" +
                "         left join DGMOMPTDGFGMCOMPONENT q on q.ID = pf.MOMCOMPONENTID\n" +
                "         left join DGMOMPTCOMPONENTBATCHORDER b on b.ID = pf.MOMCOMPONENTBATCHID\n" +
                "where pf.MOMDATASTATE = 0\n" +
                "  and mx.MOMDATASTATE = 0\n" +
//                "  and s.MOMDATASTATE = 0\n" +
                "  and pf.MOMPLJLBID = '" + plId + "' ");
/*
        sb.append(" select pf.ID PFID,\n" +
                "       pf.MOMJOBNUMBER,\n" +
                "       pf.MOMPARTDRAWINGNO,\n" +
                "       s.MOMPARTSDRAWINGNAME,\n" +
                "       pf.MOMPRODUCTIONORDERID,\n" +
                "       pf.MOMCOMPONENTDRAWINGNO,\n" +
                "       pf.WORKSHOPID,\n" +
                "       pf.MOMPLJLBID,\n" +
                "       q.ID  LJID,\n" +
                "       q.CODE,\n" +
                "       q.COMPNAME,\n" +
                "       mx.ID PFMXID,\n" +
                "       mx.MOMMATERIAL,\n" +
                "       mx.MOMSPECIFICATION,\n" +
                "       g.ID  GXMBMXID,\n" +
                "       g.MOMPROCESSNAME,\n" +
                "       g.MOMPROCESSCODE,\n" +
                "       b.MOMPROCESSCONTENT,\n" +
                "       plgx.MOMWORKINGHOURS\n" +
                "from DGMOMPTDGMOMGLLXWLGLLJPFB pf\n" +
                "         left join DGMOMPTDGMOMGLLXWLGLLJPFBMX mx on mx.PARENTID = pf.ID\n" +
                "         left join DGMOMPTDGMOMGLCLFSCGL s on s.ID = pf.MOMPRODUCTIONORDERID\n" +
                "         left join DGMOMPTDGFGMCOMPONENT q on q.ID = pf.MOMCOMPONENTID\n" +
                "         left join DGMOMPTDGMOMGLSYMPLGXXXJLB plgx on plgx.MOMPFMXID = mx.ID and plgx.MOMDATASTATE = 0 \n" +
                "         left join DGMOMPTDGMOMGLLJBZGXMXB g on g.ID = plgx.MOMPROCESSTEMPLATEMXID and g.MOMDATASTATE = 0 \n" +
                "         left join DGMOMPTDGYJYSTANDARDPROCESS b on g.MOMPROCESSID = b.ID and b.MOMDATASTATE = 0 \n" +
                "where pf.MOMDATASTATE = 0\n" +
                "  and mx.MOMDATASTATE = 0\n" +
//                "  and s.MOMDATASTATE = 0\n" +
                "  and pf.MOMPLJLBID = '" + plId + "' ");
*/
        return sb.toString();
    }

    private List<IsExistPlDataVo> isExistPlData(ConfirmProcessMainDto confirmProcessMainDto) {
        String sql = " select p.ID,\n" +
                "       p.MOMJOBNUMBER,\n" +
                "       p.MOMCOMPONENTDRAWINGNO,\n" +
                "       p.MOMPRODUCTIONORDERID\n" +
                "from DGMOMPTMOMGLLJWLGLPLJLB p\n" +
                "left join DGMOMPTGCJMSYMGCGL g on p.WORKSHOPLD = g.ID\n" +
                "where p.MOMDATASTATE = 0\n" +
                "  and g.MOMFACTORYNAME_CHS like '%104%'\n" +
                "  and p.MOMISDISCHARGE != '0'\n" +
                "  and p.MOMPRODUCTIONORDERID = '" + confirmProcessMainDto.getScglId() + "'\n";
//                "  and p.MOMJOBNUMBER = '" + confirmProcessMainDto.getJobNumber() + "' " +
//                "  and p.MOMCOMPONENTDRAWINGNO = '" + confirmProcessMainDto.getPartsDrawingNumber() + "' ";
        List<IsExistPlDataVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<IsExistPlDataVo>() {
        });
        return mainDataList;
    }

    private String getProcessTemplateMxSql(String gxId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select g.ID,\n" +
                "       g.MOMPROCESSCODE,\n" +
                "       g.MOMPROCESSNAME,\n" +
                "       g.MOMQUALITYPOINT,\n" +
                "       b.MOMPROCESSCONTENT,\n" +
                "       y.MOMTYPEWORKNAME\n" +
//                "       pl.ID PLXXID,\n" +
//                "       pl.MOMWORKINGHOURS\n" +
                "from DGMOMPTDGMOMGLLJBZGXMXB g\n" +
                "left join DGMOMPTDGYJYSTANDARDPROCESS b on g.MOMPROCESSID = b.ID\n" +
                "left join DGMOMPTDGMOMGLYJYGZWH y on y.ID = b.MOMTYPEOFWORK\n" +
//                "left join DGMOMPTDGMOMGLSYMPLGXXXJLB pl on g.ID = pl.MOMPROCESSTEMPLATEMXID\n" +
                "where g.MOMDATASTATE = 0\n" +
//                "  and NVL(pl.MOMDATASTATE,0) = 0\n" +
                "  and g.PARENTID = '" + gxId + "' ");
        return sb.toString();
    }

    private String getProcessTemplateSql(String ljlb) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select b.ID,\n" +
                "       b.MOMPROCESSTEMPLATENAME\n" +
                "from DGMOMPTDGMOMGLLJBZGXMB b\n" +
                "         left join DGMOMPTGCJMSYMGCGL g on g.ID = b.MOMFACTORYID\n" +
                "where b.MOMDATASTATE = 0\n" +
                "  and g.MOMFACTORYNAME_CHS like '%104%'\n" +
                "  and b.MOMCOMPONENTCATEGORY = '" + ljlb + "' ");
        return sb.toString();
    }

    private String getCompSelectionSql(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select b.ID  BATCHID,\n" +
                "       s.ID SCID,\n" +
                "       s.MOMJOBNUMBER,\n" +
                "       s.MOMPARTSDRAWINGNUMBER,\n" +
                "       s.MOMPARTSDRAWINGNAME,\n" +
                "       q.ID LJID,\n" +
                "       q.DRAWING,\n" +
                "       q.COMPNAME,\n" +
                "       q.MRL,\n" +
                "       q.WALLTHICK,\n" +
                "       q.DIAMETER,\n" +
                "       q.SINGLEWEIGHT,\n" +
                "       q.LJLB\n" +
                "from DGMOMPTCOMPONENTBATCHORDER b\n" +
                "         left join DGMOMPTDGMOMGLCLFSCGL s on s.ID = b.PARTORDERPLANID\n" +
                "         left join DGMOMPTDGFGMCOMPONENT q on q.ID = b.COMPONENTGID\n" +
                "where b.HASDELETED = 0\n" +
                "  and b.LAYOUTSTATUS != '1'\n" +
//                "  and (q.LJLB = '筒身' OR q.LJLB = '封头')\n" +
                "  and q.LJLB IN ('筒身','封头','管板','锥壳','锥体')\n" +
                "  and b.PARTORDERPLANID IN (" + str + ") ");
        return sb.toString();
    }

    private String getGHAndBjhSql(DischargeQuery dischargeQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select s.ID,\n" +
                "       s.MOMJOBNUMBER,\n" +
                "       s.MOMPARTSDRAWINGNUMBER,\n" +
                "       s.MOMPARTSDRAWINGNAME,\n" +
                "       s.SSBJID\n" +
                " from DGMOMPTDGMOMGLCLFSCGL s\n" +
                " where s.HASDELETED = 0 and s.MOMORDERSTATUS = '3'\n" +
                "  and s.MOMWORKSHOPLD = '" + dischargeQuery.getCjId() + "' " +
                "");
        if (dischargeQuery.getJobNumber() != null && !"".equals(dischargeQuery.getJobNumber())) {
            sb.append(" AND s.MOMJOBNUMBER LIKE '%" + dischargeQuery.getJobNumber() + "%' ");
        }
        return sb.toString();
    }

    private String getPLJLMainListSql(DischargeQuery dischargeQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select res.ID,\n" +
                "       res.MOMJOBNUMBER,\n" +
                "       res.MOMCOMPONENTDRAWINGNO,\n" +
                "       res.MRL,\n" +
                "       res.SPECIFICATIONS,\n" +
                "       res.MOMDISCHARGER,\n" +
                "       res.MOMDISCHARGINGTIME,\n" +
                "       res.MOMISDISCHARGE,\n" +
                "       res.MomPltUrlId,\n" +
                "       res.MomPlhtUrlId,\n" +
                "       res.MOMPARTSDRAWINGNAME,\n" +
                "       res.MOMPRODUCTIONORDERID scId \n" +
                " from (select p.ID,\n" +
                "       p.MOMJOBNUMBER,\n" +
                "       p.MOMCOMPONENTDRAWINGNO,\n" +
                "       p.MOMBY1 MRL,\n" +
                "       p.MOMBY2 SPECIFICATIONS,\n" +
                "       p.MOMDISCHARGER,\n" +
                "       p.MOMPRODUCTIONORDERID,\n" +
                "       p.MOMISDISCHARGE,\n" +
                "       p.MomPltUrlId,\n" +
                "       p.MomPlhtUrlId,\n" +
                "       s.MOMPARTSDRAWINGNAME,\n" +
                "       TO_CHAR(p.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') MOMDISCHARGINGTIME,\n" +
                "       ROWNUM rn\n" +
                " from DGMOMPTMOMGLLJWLGLPLJLB p \n" +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.ID = p.MOMPRODUCTIONORDERID \n" +
                " where p.MOMDATASTATE = '0' " +
                " and p.WORKSHOPLD = '" + dischargeQuery.getCjId() + "' ");
        if (dischargeQuery.getJobNumber() != null && !"".equals(dischargeQuery.getJobNumber())) {
            sb.append("   and p.MOMJOBNUMBER LIKE '%" + dischargeQuery.getJobNumber() + "%' ");
        }
        if (dischargeQuery.getPartsDrawingNumber() != null && !"".equals(dischargeQuery.getPartsDrawingNumber())) {
            sb.append("   and p.MOMCOMPONENTDRAWINGNO LIKE '%" + dischargeQuery.getPartsDrawingNumber() + "%' ");
        }
        sb.append(" AND ROWNUM <= (" + dischargeQuery.getCurrentPage() + " * " + dischargeQuery.getPageSize() + ") " +
                " ) res " +
                " where res.rn > ((" + dischargeQuery.getCurrentPage() + " - 1) * " + dischargeQuery.getPageSize() + ") ");
        return sb.toString();
    }
}
