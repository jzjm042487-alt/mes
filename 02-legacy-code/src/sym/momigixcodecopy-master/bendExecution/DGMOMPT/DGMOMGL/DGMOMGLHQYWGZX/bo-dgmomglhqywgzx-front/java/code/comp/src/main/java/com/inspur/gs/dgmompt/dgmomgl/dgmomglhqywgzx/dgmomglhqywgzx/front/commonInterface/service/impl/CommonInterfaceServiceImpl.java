package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.service.impl;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto.FileInfoDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto.ZLWTQDFKDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto.ZLXCLDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.query.CommonInterfaceQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.query.TeamUserQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.service.ICommonInterfaceService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.vo.QueryCollaboratorVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LcpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.util.StringUtils;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.sysmanager.api.data.user.User;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @Author sym
 * @name CommonInterfaceServiceImpl
 * @title nuIl.java
 * @Date 2024:12:25 11:31:16
 **/
@Service
public class CommonInterfaceServiceImpl extends BaseService implements ICommonInterfaceService {
    @Override
    public IBqlExecuter getBqlExecuter() {
        super.getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        return super.getBqlExecuter();
    }

    private static final ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
    public static final String WTQDMX_CODES_STR = "PictureBefore";
    public static final String ZLXCLMX_CODES_STR = "DGMOMGLSYMZLJYBXCLMX";
    public static final String WTQDMX_SQL = "insert into DGMOMPTPICTUREBEFORE (ID, FILEINFO, PARENTID)\n" +
            "values (DBMS_RANDOM.STRING, '%s', '%s')";
    public static final String TEAM_SQL = " select ID,\n" +
            "       MOMTEAMNAME\n" +
            "from DGMOMPTDGMOMGLHQYBZGL\n" +
            "where MOMDATASTATE = 0\n" +
            "  AND ID IN (SELECT PARENTID\n" +
            "             from DGMOMPTABOUTUSERS\n" +
            "             WHERE MOMDATASTATE = 0\n" +
            "               and MOMEMPLOYEEID = '%s')";
    public static final List<String> WTQDMX_CODES;
    public static final List<String> ZLXCLMX_CODES;

    static {
        List<String> nodeCodes = new ArrayList<>();
        nodeCodes.add(WTQDMX_CODES_STR);
        WTQDMX_CODES = Collections.unmodifiableList(nodeCodes);

        List<String> zlxclCodes = new ArrayList<>();
        zlxclCodes.add(ZLXCLMX_CODES_STR);
        ZLXCLMX_CODES = Collections.unmodifiableList(zlxclCodes);
    }

    /**
     * 查询协作人员
     *
     * @param query
     * @return
     */
    @Override
    public Result<?> queryCollaborator(CommonInterfaceQuery query) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = " select MOMCOLLABORATORID,\n" +
                    "       MOMCOLLABORATOR,\n" +
                    "       MOMTEAMGROUPNAMES,\n" +
                    "       MOMTEAMGROUPIDS\n" +
                    "from DGMOMPTDGMOMGLSYMXZRY\n" +
                    "where MOMDATASTATE = 0\n" +
                    "  and MOMLOGINPERSONID = '" + query.getMomLoginPersonId() + "'";
            List<QueryCollaboratorVo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryCollaboratorVo>() {
            });
            return Result.OK(result, "查询成功", result.size());
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 更新协作人员
     *
     * @param query
     * @return
     */
    @Override
    public Result<?> updateCollaborator(CommonInterfaceQuery query) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp xzryLCLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.XZRYMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String sql = " select ID\n" +
                    "from DGMOMPTDGMOMGLSYMXZRY\n" +
                    "where MOMDATASTATE = 0\n" +
                    "  and MOMLOGINPERSONID = '" + query.getMomLoginPersonId() + "' ";
            Object o = getBqlExecuter().executeScalar(sql);
            //新增
            if (o == null) {
                IEntityData data = xzryLCLcp.retrieveDefault();
                ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                detail.getPropertyChanges().put("MomCollaboratorId", query.getMomCollaboratorId());
                detail.getPropertyChanges().put("MomCollaborator", query.getMomCollaborator());
                detail.getPropertyChanges().put("MomLoginPersonId", query.getMomLoginPersonId());
                detail.getPropertyChanges().put("MomLoginPerson", query.getMomLoginPerson());
                detail.getPropertyChanges().put("MomTeamGroupIds", query.getMomTeamGroupIds());
                detail.getPropertyChanges().put("MomTeamGroupNames", query.getMomTeamGroupNames());
                xzryLCLcp.modify(detail);
            } else {
                ModifyChangeDetail detail = new ModifyChangeDetail(o.toString());
                detail.getPropertyChanges().put("MomCollaboratorId", query.getMomCollaboratorId());
                detail.getPropertyChanges().put("MomCollaborator", query.getMomCollaborator());
                detail.getPropertyChanges().put("MomTeamGroupIds", query.getMomTeamGroupIds());
                detail.getPropertyChanges().put("MomTeamGroupNames", query.getMomTeamGroupNames());
                xzryLCLcp.modify(detail);
            }
            xzryLCLcp.save();
            tran.commit();
            return Result.OK("更新成功");
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }


    @Override
    public Result<?> saveZLWTQDFK(ZLWTQDFKDto zlwtqdfkDto) {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp wtLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WTQDFKMETAID.getMetaId());
//            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            IEntityData mainData = wtLcp.retrieveDefault();
            ModifyChangeDetail detail = new ModifyChangeDetail(mainData.getID());
            AssociationInfo info = new AssociationInfo();
            info.setValue("MomWorkshopId", zlwtqdfkDto.getMomWorkshopId());
            detail.getPropertyChanges().put("MomWorkshopId", info);
            detail.getPropertyChanges().put("MomJobNumber", zlwtqdfkDto.getMomJobNumber());
            detail.getPropertyChanges().put("MomPartNumber", zlwtqdfkDto.getMomPartNumber());
            detail.getPropertyChanges().put("InspectionProcess", zlwtqdfkDto.getInspectionProcess());
            detail.getPropertyChanges().put("ProblemDescription", zlwtqdfkDto.getProblemDescription());
            detail.getPropertyChanges().put("MomChecker", zlwtqdfkDto.getMomChecker());
            detail.getPropertyChanges().put("MomCheckTime", new Date());
            detail.getPropertyChanges().put("HandlingSituation", zlwtqdfkDto.getHandlingSituation());
            detail.getPropertyChanges().put("CJShortName", zlwtqdfkDto.getCJShortName());
            detail.getPropertyChanges().put("RectificationMeasures", zlwtqdfkDto.getRectificationMeasures());
            List<FileInfoDto> childList = zlwtqdfkDto.getChildList();
            if (!CollectionUtils.isEmpty(childList)) {
                childList.forEach(child -> {
//                    getBqlExecuter().executeBqlStatement(String.format(WTQDMX_SQL, child, mainData.getID()));
                    IEntityData childData = wtLcp.retrieveDefaultChild(WTQDMX_CODES, Collections.singletonList(mainData.getID()));
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    ValueObjModifyChangeDetail FilesInfoChange = new ValueObjModifyChangeDetail();
                    FilesInfoChange.getPropertyChanges().put("AttachmentId", child.getAttachmentId());
                    FilesInfoChange.getPropertyChanges().put("FileName", child.getFileName());
                    FilesInfoChange.getPropertyChanges().put("FileSize", child.getFileSize());
                    FilesInfoChange.getPropertyChanges().put("FileCreateTime", new Date());
                    childChange.getPropertyChanges().put("FileInfo", FilesInfoChange);
                    detail.addChildChangeSet(WTQDMX_CODES_STR, childChange);
                });
            }
            wtLcp.modify(detail);
            wtLcp.save();
            return Result.OK("保存成功");
        });
    }

    @Override
    public Result<?> updateWTQDCode(String mainId) {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp wtLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.WTQDFKMETAID.getMetaId());
            IEntityData data = wtLcp.retrieve(mainId).getData();
            String cjShortName = (String) data.getValue("CJShortName");
            String codeNumber = (String) data.getValue("MomCodeNumber");
            String[] parts = cjShortName.split("--");
            String newStr = parts[0] + "-" + codeNumber + "-" + parts[1];
            ModifyChangeDetail changeDetail = new ModifyChangeDetail(mainId);
            changeDetail.getPropertyChanges().put("MomCodeNumber", newStr);
            wtLcp.modify(changeDetail);
            wtLcp.save();
            return Result.OK("更新编号成功");
        });
    }

    @Override
    public Result<?> getTeamByUserId(TeamInfoVo teamInfoVo) {
        if (StringUtils.isEmpty(teamInfoVo.getID())) {
            return Result.error("人员id不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            List<TeamInfoVo> result = getBqlExecuter().executeSelectStatement(String.format(TEAM_SQL, teamInfoVo.getID()), new BaseConvertToList<TeamInfoVo>() {
            });
            return Result.OK(result, "查询成功！");
        });
    }

    @Override
    public Result<?> getTeamUserId(TeamUserQuery teamUserQuery) {

        return SessionUtils.executeMethod(() -> {
            String factoryId = new CommonMethods().getDefaultFactoryId();
            String sql = "select\n" +
                    "    distinct u.ID,\n" +
                    "    u.NAME_CHS name,\n" +
                    "    b.ID sysOrgId,\n" +
                    "    b.MOMTEAMNAME sysOrgName\n" +
                    "from DGMOMPTABOUTUSERS a\n" +
                    "         left join GSPUSER u on a.MOMEMPLOYEEID = u.ID\n" +
                    "         left join DGMOMPTDGMOMGLHQYBZGL b on a.PARENTID = b.ID\n" +
                    "where a.MOMDATASTATE = 0 and MOMASSOCIATEDFACTORY IN (" + factoryId + ") \n";
            if (!StringUtils.isEmpty(teamUserQuery.getUserName())) {
                sql += " and u.NAME_CHS like '%" + teamUserQuery.getUserName() + "%' ";
            }
            List<User> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<User>() {
            });
            return Result.OK(result, "查询成功！");
        });
    }

    @Override
    public Result<?> saveZLXCL(List<ZLXCLDto> list) {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp xclLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.ZLXCLMETAID.getMetaId());
            for (ZLXCLDto dto : list) {
                String mainId = dto.getId();
                if (StringConvertUtil.isEmpty(dto.getId())) {
                    mainId = xclLcp.retrieveDefault().getID();
                }
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                HashMap<String, Object> map = mainChange.getPropertyChanges();
                map.put("MomTitle", dto.getMomTitle());
                map.put("MomModelSort", dto.getMomModelSort());
                map.put("MomDataState", dto.getMomDataState());
                if (!CollectionUtils.isEmpty(dto.getList())) {
                    String finalMainId = mainId;
                    dto.getList().forEach(child -> {
                        String childId = child.getId();
                        if (StringConvertUtil.isEmpty(childId)) {
                            IEntityData childData = xclLcp.retrieveDefaultChild(ZLXCLMX_CODES, Collections.singletonList(finalMainId));
                            childId = childData.getID();
                        }
                        ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
                        childChange.getPropertyChanges().put("MomChildTitle", child.getMomChildTitle());
                        childChange.getPropertyChanges().put("MomDataState", child.getMomDataState());
                        childChange.getPropertyChanges().put("MomLinkInformation", child.getMomLinkInformation());
                        ValueObjModifyChangeDetail FilesInfoChange = new ValueObjModifyChangeDetail();
                        FilesInfoChange.getPropertyChanges().put("AttachmentId", child.getMomPictureId().getAttachmentId());
                        FilesInfoChange.getPropertyChanges().put("FileName", child.getMomPictureId().getFileName());
                        FilesInfoChange.getPropertyChanges().put("FileSize", child.getMomPictureId().getFileSize());
                        FilesInfoChange.getPropertyChanges().put("FileCreateTime", new Date());
                        childChange.getPropertyChanges().put("MomPictureId", FilesInfoChange);
                        mainChange.addChildChangeSet(ZLXCLMX_CODES_STR, childChange);
                    });
                }
                xclLcp.modify(mainChange);
            }
            xclLcp.save();
            return Result.OK("保存成功");
        });
    }
}
