package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.entity.IdsEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.entity.TeamAndGroupEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.service.ITeamAndGroupService;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author sym
 * @name TeamAndGroupServiceImpl
 * @title null.java
 * @Date 2024:04:24 10:42:36
 **/
@Service
public class TeamAndGroupServiceImpl extends BaseService implements ITeamAndGroupService {

    /**
     * 新增数据
     *
     * @param teamAndGroupEntity
     * @return
     */
    @Override
    public JSONObject addData(TeamAndGroupEntity teamAndGroupEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "新增数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp bzxzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BZXZGLMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            EntityFilter filter = new EntityFilter();
            FilterCondition condition1 = new FilterCondition(0, "MomGroupName", ExpressCompareType.Equal, teamAndGroupEntity.getTeamName(), 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition condition2 = new FilterCondition(0, "MomTeamGroupId", ExpressCompareType.Equal, teamAndGroupEntity.getTeamId(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(condition1);
            filter.addFilterCondition(condition2);
            List<IEntityData> dataList = bzxzLcp.query(filter);
            if (dataList.size() > 0) {
                throw new Exception("该班组下已经存在相同的小组名称，请重新输入！");
            }
            IEntityData newData = bzxzLcp.retrieveDefault();
            ModifyChangeDetail change = new ModifyChangeDetail(newData.getID());
            change.getPropertyChanges().put("MomGroupName", teamAndGroupEntity.getTeamName());
            AssociationInfo associationInfo = new AssociationInfo();
            associationInfo.setValue("MomTeamGroupId", teamAndGroupEntity.getTeamId());
            change.getPropertyChanges().put("MomTeamGroupId", associationInfo);
            bzxzLcp.modify(change);
            bzxzLcp.save();
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 删除子表用户
     *
     * @param idsEntity@return
     */
    @Override
    public JSONObject deleteUsersByMainId(IdsEntity idsEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "删除子表数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp bzxzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BZXZGLMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ModifyChangeDetail mainChange = new ModifyChangeDetail(idsEntity.getMainId());
            for (String childId : idsEntity.getChildIds()){
                ModifyChangeDetail changeDetail = new ModifyChangeDetail(childId);
                changeDetail.getPropertyChanges().put("MomDataState",true);
                mainChange.addChildChangeSet("DGMOMGLHQYXZBZGLRY", changeDetail);
                bzxzLcp.modify(mainChange);
            }
            bzxzLcp.save();
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }
}
