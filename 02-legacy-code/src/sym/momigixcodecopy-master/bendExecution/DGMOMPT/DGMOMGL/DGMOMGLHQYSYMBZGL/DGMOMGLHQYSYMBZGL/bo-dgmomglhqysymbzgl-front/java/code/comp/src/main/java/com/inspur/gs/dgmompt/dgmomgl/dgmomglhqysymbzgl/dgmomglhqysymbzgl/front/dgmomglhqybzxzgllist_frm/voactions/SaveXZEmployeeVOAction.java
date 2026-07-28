package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.front.dgmomglhqybzxzgllist_frm.voactions;

import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.commonmodel.engine.api.data.AssociationInfo;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import io.iec.edp.caf.sysmanager.api.data.position.Position;
import io.iec.edp.caf.sysmanager.api.manager.user.UserPositionManager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 保存班组小组人员
 */
public class SaveXZEmployeeVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;
    private String[] employeeIds;

    public SaveXZEmployeeVOAction(String mainId, String[] employeeIds) {

        this.mainId = mainId;
        this.employeeIds = employeeIds;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        ArrayList<String> codes = new ArrayList<String>();
        UserPositionManager positionManager = SpringBeanUtils.getBean(UserPositionManager.class);
        codes.add("DGMOMGLHQYXZBZGLRY");
        ArrayList<String> parentIds = new ArrayList<>();
        parentIds.add(mainId);
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
        List<String> list = Arrays.asList(employeeIds);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List refEntityIDs = new ArrayList<>();
        refEntityIDs.add("0d510cb5-9418-4e81-affc-3724d576e7f5");
        int count = 0;
        for (String employeeId : list) {
            String sql = " SELECT  " +
                    "  count( 1 ) count   " +
                    "FROM  " +
                    "  DGMOMPTDGMOMGLHQYXZBZGLRY   " +
                    "WHERE  " +
                    "  MOMDATASTATE = 0   " +
                    "  AND PARENTID = '" + mainId + "'" +
                    "  AND MOMEMPLOYEEID = '" + employeeId + "'";
            Object obj = getBqlExecuter().executeScalar(sql, refEntityIDs);
            if (obj != null) {
                count = Integer.parseInt(String.valueOf(obj));
            }
            if (count > 0 ){
                continue;
            }
            IEntityData data = this.getLcp().retrieveDefaultChild(codes, parentIds);
            ModifyChangeDetail childChange = new ModifyChangeDetail(data.getID());
            AssociationInfo associationInfo = new AssociationInfo();
            associationInfo.setValue("MomEmployeeId", employeeId);
            childChange.getPropertyChanges().put("MomEmployeeId", associationInfo);
            List<Position> positions = positionManager.getPositionsByUserId(employeeId);
            String positionStr = "";
            if (positions.size() > 0) {
                positionStr = positions.stream().map(Position::getName).collect(Collectors.joining(","));
            }
            childChange.getPropertyChanges().put("MomPosition", positionStr.length() < 1 ? "" : positionStr.substring(0, positionStr.length() - 1));
            mainChange.addChildChangeSet("DGMOMGLHQYXZBZGLRY", childChange);
            this.getLcp().modify(mainChange);
        }
        this.getLcp().save();
    }
}
