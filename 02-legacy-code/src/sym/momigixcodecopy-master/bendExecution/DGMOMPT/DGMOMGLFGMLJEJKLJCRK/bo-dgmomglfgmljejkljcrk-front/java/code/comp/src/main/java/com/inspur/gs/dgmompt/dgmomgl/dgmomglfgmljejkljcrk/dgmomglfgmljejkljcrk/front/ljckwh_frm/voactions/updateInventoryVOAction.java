package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljckwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import javax.swing.text.html.parser.Entity;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * 出库后更新报表库存
 */
public class updateInventoryVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] ids;
    private String mainId;

    public updateInventoryVOAction(String[] ids, String mainId) {
        this.ids = ids;
        this.mainId = mainId;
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
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报表的beId
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        //拼出来的子表id,零件报表id
        List<String> idList = Arrays.asList(ids);
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
        for (String id : idList) {
            String[] split = id.split(",");
            //子表id
            String childId = split[0];
            //报表id
            String bbId = split[1];
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.Equal, childId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
            IEntityData ckData = getLcp().query("DGMOMLJCRKMXSYM", entityFilter).get(0);
            //零件清单实体
            String momPartList = "";
            if (((AssociationInfo) ckData.getValue("MomPartList")).getValue("MomPartList") != null) {
                momPartList = ((AssociationInfo) ckData.getValue("MomPartList")).getValue("MomPartList").toString();
            }
            String sql = " SELECT MOMCOMPONENTID " +
                    " FROM DGMOMPTDGFGMBOM " +
                    " WHERE MOMDATASTATE = 0 " +
                    "  AND MOMCOMPONENTGID = '" + momPartList + "' ";
            Object momMaterialId = getBqlExecuter().executeScalar(sql);
            ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
            childChange.getPropertyChanges().put("MomMaterialId", momMaterialId == null ? "" : momMaterialId.toString());
            mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
            this.getLcp().modify(mainChange);
            //出库数量
            BigDecimal ckNumber = new BigDecimal(ckData.getValue("MomNumber").toString());
            //报表数据
            IEntityData bbData = BBLcp.retrieve(bbId).getData();
            //报表当前库存
            BigDecimal bbCurrentInventory = new BigDecimal(bbData.getValue("CurrentInventory").toString());
            //报表变更集
            ModifyChangeDetail bbChange = new ModifyChangeDetail(bbId);
            bbChange.getPropertyChanges().put("CurrentInventory", bbCurrentInventory.subtract(ckNumber));
            BBLcp.modify(bbChange);
        }
        BBLcp.save();
        this.getLcp().save();
    }
}
