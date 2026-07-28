package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.dgmomglhqyckyjpzcard_frm.voactions;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybb.dgmomglhqybb.front.dgmomglhqyckyjpzcard_frm.EntityIdEnum;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;

/**
 * 仓库与物料做绑定
 */
public class SaveDataVOAction extends AbstractFSAction<VoidActionResult> {

    private String ckId;

    public SaveDataVOAction(String ckId) {

        this.ckId = ckId;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (this.bqlExecuter == null)
            this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        return this.bqlExecuter;
    }

    @Override
    public void execute() {
        List<String> refIds = Arrays.asList(EntityIdEnum.KCYJPZMETAID.getMetaId(), EntityIdEnum.CKXXMETAID.getMetaId(), EntityIdEnum.WLXXMETAID.getMetaId());
        if (ckId != null && !"".equals(ckId)) {
            String sql = getSql(ckId);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(sql, refIds);
            if (!CollectionUtils.isEmpty(dynamicResultRows) && dynamicResultRows.size() > 0){
                for (DynamicResultRow dynamicResultRow : dynamicResultRows){
                    String wlId = dynamicResultRow.get(0).toString();
                    IEntityData data = getLcp().retrieveDefault();
                    ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                    AssociationInfo ckAssociationInfo = new AssociationInfo();
                    ckAssociationInfo.setValue("MomWareHouseId",ckId);
                    detail.getPropertyChanges().put("MomWareHouseId", ckAssociationInfo);
                    AssociationInfo wlAssociationInfo = new AssociationInfo();
                    wlAssociationInfo.setValue("MomMaterialId",wlId);
                    detail.getPropertyChanges().put("MomMaterialId", wlAssociationInfo);
                    getLcp().modify(detail);
                }
                getLcp().save();
            }
        }
    }

    private String getSql(String ckId) {
        StringBuffer sb = new StringBuffer();
        sb.append(" SELECT " +
                " w.ID  " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJCKGLJCSJWH w  " +
                "WHERE " +
                " w.MOMDATASTATE = 0  " +
                " AND w.ID NOT IN (  " +
                " SELECT MOMMATERIALID FROM DGMOMPTDGMOMGLHQYKCYJPZ WHERE MOMDATASTATE = 0 AND MOMWAREHOUSEID = '" + ckId + "' " +
                " ) ");
        return sb.toString();
    }

}
