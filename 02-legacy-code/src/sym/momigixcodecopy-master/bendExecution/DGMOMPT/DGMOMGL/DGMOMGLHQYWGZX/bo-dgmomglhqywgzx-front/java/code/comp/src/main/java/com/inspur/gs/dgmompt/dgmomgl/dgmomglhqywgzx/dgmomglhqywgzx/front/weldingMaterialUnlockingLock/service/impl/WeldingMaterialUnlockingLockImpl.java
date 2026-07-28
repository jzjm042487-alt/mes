package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.service.impl;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LcpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.SqlPageHelper;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.dto.LockForDedicatedDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.query.MainListQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.service.IWeldingMaterialUnlockingLockSetvice;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.vo.ChildListVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.vo.MainListVo;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author sym
 * @name WeldingMaterialUnlockingLockImpl
 * @title null.java
 * @Date 2025:06:05 14:40:44
 **/
@Service
public class WeldingMaterialUnlockingLockImpl extends BaseService implements IWeldingMaterialUnlockingLockSetvice {
    @Override
    public IBqlExecuter getBqlExecuter() {
        IBqlExecuter bqlExecuter = super.getBqlExecuter();
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    @Override
    public Result<?> queryMainList(MainListQuery mainListQuery) {
        return SessionUtils.executeMethod(() -> {
            String sql = queryMainListSql(mainListQuery);
            String countSql = queryMainListCountSql(mainListQuery);
            LogUtil.error(String.format("焊材解锁锁定主列表查询sql{}", sql));
            List<MainListVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<MainListVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            LogUtil.error("焊材解锁锁定主列表查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    @Override
    public Result<?> queryChildList(String wlId) {
        if (StringUtils.isEmpty(wlId)) {
            return Result.error("物料id不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            String sql = queryChildListSql(wlId);
            LogUtil.error(String.format("焊材解锁锁定主列表查询sql{}", sql));
            List<ChildListVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ChildListVo>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }

    @Override
    public Result<?> lockForDedicated(LockForDedicatedDto lockForDedicatedDto) {
        if (lockForDedicatedDto == null) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp kcmxLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.KCMXMETAID.getMetaId());
            String sql = pdIsHaveKCSql(lockForDedicatedDto);
            Object o = getBqlExecuter().executeScalar(sql);
            //判断如果明细全部为通料需新增一条通用了信息
            if (o == null) {
                IEntityData kcmxNewData = kcmxLcp.retrieveDefault();
                // 新建库存明细
                IEntityData kcMxOldData = kcmxLcp.retrieve(lockForDedicatedDto.getKcMxId()).getData();
                kcmxNewData = kcmxLcp.clone(kcMxOldData.getID(), kcmxNewData.getID(), null);
                ModifyChangeDetail kcmxNewChange = new ModifyChangeDetail(kcmxNewData.getID());
                kcmxNewChange.getPropertyChanges().put("MomPhysicallnventory", lockForDedicatedDto.getNumber());
                AssociationInfo ckAss1 = new AssociationInfo();
                ckAss1.setValue("MomWarehouseId", lockForDedicatedDto.getCkId());
                kcmxNewChange.getPropertyChanges().put("MomWarehouseId", ckAss1);
                AssociationInfo goodsAllocationAssociationInfo = new AssociationInfo();
                goodsAllocationAssociationInfo.setValue("MomGoodsAllocationId", lockForDedicatedDto.getHwId());
                kcmxNewChange.getPropertyChanges().put("MomGoodsAllocationId", goodsAllocationAssociationInfo);
                AssociationInfo reservoirAreaAssociationInfo = new AssociationInfo();
                reservoirAreaAssociationInfo.setValue("MomReservoirAreaId", lockForDedicatedDto.getKqId());
                kcmxNewChange.getPropertyChanges().put("MomReservoirAreaId", reservoirAreaAssociationInfo);
                AssociationInfo wlAss1 = new AssociationInfo();
                wlAss1.setValue("MomMaterialId", lockForDedicatedDto.getWlId());
                kcmxNewChange.getPropertyChanges().put("MomMaterialId", wlAss1);
                kcmxNewChange.getPropertyChanges().put("MomIsSpecialUse", "1");
                kcmxNewChange.getPropertyChanges().put("MomJobNumber", lockForDedicatedDto.getMomJobNumber());
                kcmxNewChange.getPropertyChanges().put("MomPartNo", lockForDedicatedDto.getMomPartNo());
                kcmxLcp.modify(kcmxNewChange);
                BigDecimal oldQty = parseBigDecimal(kcMxOldData.getValue("MomPhysicallnventory"));
                BigDecimal lockQty = lockForDedicatedDto.getNumber();
                if (oldQty.compareTo(lockQty) < 0) {
                    throw new Exception("锁定数量不足！");
                }
                ModifyChangeDetail oldChange = new ModifyChangeDetail(kcMxOldData.getID());
                oldChange.getPropertyChanges().put("MomPhysicallnventory", oldQty.subtract(lockForDedicatedDto.getNumber()));
                kcmxLcp.modify(oldChange);
            } else {
                String kcmxId = o.toString();
                IEntityData data = kcmxLcp.retrieve(kcmxId).getData();
                BigDecimal oldQty = parseBigDecimal(data.getValue("MomPhysicallnventory"));
                ModifyChangeDetail changeDetail = new ModifyChangeDetail(kcmxId);
                changeDetail.getPropertyChanges().put("MomPhysicallnventory", oldQty.add(lockForDedicatedDto.getNumber()));
                kcmxLcp.modify(changeDetail);
                IEntityData data1 = kcmxLcp.retrieve(lockForDedicatedDto.getKcMxId()).getData();
                BigDecimal number = parseBigDecimal(data1.getValue("MomPhysicallnventory"));
                ModifyChangeDetail detail = new ModifyChangeDetail(lockForDedicatedDto.getKcMxId());
                detail.getPropertyChanges().put("MomPhysicallnventory", number.subtract(lockForDedicatedDto.getNumber()));
                kcmxLcp.modify(detail);
            }
            kcmxLcp.save();
            return Result.OK("锁定成功！");
        });
    }

    private BigDecimal parseBigDecimal(Object value) {
        if (value == null || "".equals(value)) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(value.toString());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("库存数量格式错误：" + value);
        }
    }

    @Override
    public Result<?> unlockForUniversal(LockForDedicatedDto lockForDedicatedDto) {
        if (lockForDedicatedDto == null) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp kcmxLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.KCMXMETAID.getMetaId());
            String sql = pdIsHaveKCSql(lockForDedicatedDto);
            Object o = getBqlExecuter().executeScalar(sql);
            //判断如果明细全部为专用料需新增一条通用了信息
            if (o == null) {
                IEntityData kcmxNewData = kcmxLcp.retrieveDefault();
                // 新建库存明细
                IEntityData kcMxOldData = kcmxLcp.retrieve(lockForDedicatedDto.getKcMxId()).getData();
                kcmxNewData = kcmxLcp.clone(kcMxOldData.getID(), kcmxNewData.getID(), null);
                ModifyChangeDetail kcmxNewChange = new ModifyChangeDetail(kcmxNewData.getID());
                kcmxNewChange.getPropertyChanges().put("MomPhysicallnventory", lockForDedicatedDto.getNumber());
                AssociationInfo ckAss1 = new AssociationInfo();
                ckAss1.setValue("MomWarehouseId", lockForDedicatedDto.getCkId());
                kcmxNewChange.getPropertyChanges().put("MomWarehouseId", ckAss1);
                AssociationInfo goodsAllocationAssociationInfo = new AssociationInfo();
                goodsAllocationAssociationInfo.setValue("MomGoodsAllocationId", lockForDedicatedDto.getHwId());
                kcmxNewChange.getPropertyChanges().put("MomGoodsAllocationId", goodsAllocationAssociationInfo);
                AssociationInfo reservoirAreaAssociationInfo = new AssociationInfo();
                reservoirAreaAssociationInfo.setValue("MomReservoirAreaId", lockForDedicatedDto.getKqId());
                kcmxNewChange.getPropertyChanges().put("MomReservoirAreaId", reservoirAreaAssociationInfo);
                AssociationInfo wlAss1 = new AssociationInfo();
                wlAss1.setValue("MomMaterialId", lockForDedicatedDto.getWlId());
                kcmxNewChange.getPropertyChanges().put("MomMaterialId", wlAss1);
                kcmxNewChange.getPropertyChanges().put("MomIsSpecialUse", "0");
                kcmxLcp.modify(kcmxNewChange);
                BigDecimal decimal = new BigDecimal(kcMxOldData.getValue("MomPhysicallnventory") == null ? "0" : kcMxOldData.getValue("MomPhysicallnventory").toString());
                ModifyChangeDetail oldDetail = new ModifyChangeDetail(kcMxOldData.getID());
                oldDetail.getPropertyChanges().put("MomPhysicallnventory", decimal.subtract(lockForDedicatedDto.getNumber()));
                kcmxLcp.modify(oldDetail);
            } else {
                String kcmxId = o.toString();
                IEntityData data = kcmxLcp.retrieve(kcmxId).getData();
                BigDecimal oldQty = parseBigDecimal(data.getValue("MomPhysicallnventory"));
                ModifyChangeDetail changeDetail = new ModifyChangeDetail(kcmxId);
                changeDetail.getPropertyChanges().put("MomPhysicallnventory", oldQty.add(lockForDedicatedDto.getNumber()));
                kcmxLcp.modify(changeDetail);
                IEntityData data1 = kcmxLcp.retrieve(lockForDedicatedDto.getKcMxId()).getData();
                BigDecimal number = parseBigDecimal(data1.getValue("MomPhysicallnventory"));
                ModifyChangeDetail detail = new ModifyChangeDetail(lockForDedicatedDto.getKcMxId());
                detail.getPropertyChanges().put("MomPhysicallnventory", number.subtract(lockForDedicatedDto.getNumber()));
                kcmxLcp.modify(detail);
            }
            kcmxLcp.save();
            return Result.OK("解锁成功！");
        });
    }

    private String pdIsHaveKCSql(LockForDedicatedDto lockForDedicatedDto) {
        String s = new CommonMethods().getDefaultCJInfo();
        return " select ID\n" +
                "from DGMOMPTDGMOMGLLJJCKGLKCMX\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMPHYSICALLNVENTORY > 0\n" +
                "  and MOMISSPECIALUSE = '"+(lockForDedicatedDto.getMomIsSpecialUse() != null && "1".equals(lockForDedicatedDto.getMomIsSpecialUse()) ? "0" : "1")+"' \n" +
                "  and MOMISGRANT = '" + lockForDedicatedDto.getMomIsGrant() + "' \n" +
                "  and MOMRESERVOIRAREAID = '" + lockForDedicatedDto.getKqId() + "' \n " +
                "  and MOMGOODSALLOCATIONID = '" + lockForDedicatedDto.getHwId() + "' \n " +
                "  and MOMINSPECTIONCODE = '" + lockForDedicatedDto.getMomInspectionCode() + "'\n" +
                "  and TO_CHAR(MOMPERIODVALIDITY, 'YYYY-MM-DD')  = '" + lockForDedicatedDto.getMomPeriodValidity() + "' \n " +
                "  and MOMBAKINGCOUNT = " + lockForDedicatedDto.getMomBakingCount() + " \n " +
                "  and MOMWAREHOUSEID in (" + s + ")\n" +
                "  and MOMJOBNUMBER LIKE '%" + lockForDedicatedDto.getMomJobNumber() + "%'\n" +
                "  and MOMMATERIALID = '" + lockForDedicatedDto.getWlId() + "' ";
    }

    private String queryChildListSql(String wlId) {
        String s = new CommonMethods().getDefaultCJInfo();
        String selectColumns = "    a.ID,a.MOMMATERIALID wlId,\n" +
                "    e.MOMMATERIALCODE,\n" +
                "    e.MOMMARK,\n" +
                "    e.MOMSPECIFICATIONS,\n" +
                "    a.MOMINSPECTIONCODE,\n" +
                "    e.MOMMATERIALNAME,\n" +
                "    TO_CHAR(a.MOMPERIODVALIDITY, 'yyyy-mm-dd') MOMPERIODVALIDITY,\n" +
                "    a.MOMBAKINGCOUNT,\n" +
                "    a.MOMPHYSICALLNVENTORY,\n" +
                "    a.MOMJOBNUMBER,\n" +
                "    a.MOMPARTNO,\n" +
                "    a.MOMISSPECIALUSE,\n" +
                "    a.MOMISGRANT,\n" +
                "    b.ID CKID,\n" +
                "    b.MOMWAREHOUSENAME,\n" +
                "    c.ID KQID,\n" +
                "    c.MOMRESERVOIRAREANAME,\n" +
                "    c.MOMRESERVOIRAREATYPE,\n" +
                "    d.ID HWID,\n" +
                "    d.MOMGOODSALLOCATION\n";
        String fromWhere = " FROM DGMOMPTDGMOMGLLJJCKGLKCMX a\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX b ON b.id = a.MOMWAREHOUSEID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX c ON c.id = a.MOMRESERVOIRAREAID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX d ON d.id = a.MOMGOODSALLOCATIONID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH e ON e.id = a.MOMMATERIALID  \n" +
                "         WHERE b.ID in (" + s + ") \n" +
                "         AND a.MOMDATASTATE = '0'\n" +
                "         AND a.MOMPHYSICALLNVENTORY > 0\n" +
                "         AND a.MOMMATERIALID = '" + wlId + "' ";
        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql;
    }

    private String queryMainListCountSql(MainListQuery mainListQuery) throws Exception {
        String s = buildWhereCondition(mainListQuery);
        String selectColumns = "   COUNT(1) COUNT \n";
        String fromWhere = " FROM DGMOMPTDGMOMGLLJJCKGLKCMX a\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX b ON b.id = a.MOMWAREHOUSEID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX c ON c.id = a.MOMRESERVOIRAREAID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX d ON d.id = a.MOMGOODSALLOCATIONID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH e ON e.id = a.MOMMATERIALID " + s;
        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql.toString();
    }

    private String queryMainListSql(MainListQuery mainListQuery) throws Exception {
        String s = buildWhereCondition(mainListQuery);
        String selectColumns = " e.ID WLID,\n" +
                "       e.MOMMATERIALNAME,\n" +
                "       e.MOMMATERIALCODE,\n" +
                "       e.MOMMARK,\n" +
                "       e.MOMSPECIFICATIONS,\n" +
                "       SUM(a.MOMPHYSICALLNVENTORY)                                                   MOMPHYSICALLNVENTORY,\n" +
                "       SUM(CASE WHEN a.MOMISSPECIALUSE = '1' THEN a.MOMPHYSICALLNVENTORY ELSE 0 END) zylNumber ";
        String fromWhere = " FROM DGMOMPTDGMOMGLLJJCKGLKCMX a\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX b ON b.id = a.MOMWAREHOUSEID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH e ON e.id = a.MOMMATERIALID " + s +
                " GROUP BY e.ID,\n" +
                "         e.MOMMATERIALCODE,\n" +
                "         e.MOMMARK,\n" +
                "         e.MOMSPECIFICATIONS,\n" +
                "         e.MOMMATERIALNAME";
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", mainListQuery.getPageNum(), mainListQuery.getPageSize());
        return sql.toString();
    }

    /**
     * 构造动态 WHERE 条件部分
     */
    private String buildWhereCondition(MainListQuery query) throws Exception {
        String defaultCJInfo = new CommonMethods().getDefaultCJInfo();
        if ("".equals(defaultCJInfo)) {
            throw new Exception("请在人员辅助信息中维护仓库权限！");
        }
        StringBuilder where = new StringBuilder();
        where.append(" WHERE   a.MOMDATASTATE = 0 AND a.MOMPHYSICALLNVENTORY > 0 and b.ID IN (" + defaultCJInfo + ") ");
        if (query.getMaterialName() != null && !query.getMaterialName().isEmpty()) {
            where.append(" AND e.MOMMATERIALNAME LIKE '%").append(query.getMaterialName()).append("%' ");
        }
        if (query.getMaterialCode() != null && !query.getMaterialCode().isEmpty()) {
            where.append(" AND e.MOMMATERIALCODE LIKE '%").append(query.getMaterialCode()).append("%' ");
        }
        if (query.getSpecifications() != null && !query.getSpecifications().isEmpty()) {
            where.append(" AND e.MOMSPECIFICATIONS LIKE '%").append(query.getSpecifications()).append("%' ");
        }
        if (query.getMomMark() != null && !query.getMomMark().isEmpty()) {
            where.append(" AND e.MOMMARK LIKE '%").append(query.getMomMark()).append("%' ");
        }
        return where.toString();
    }
}
