package com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.front.dgmomglykrwcard_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * 自动生成的移库任务编辑后更新烘焙计划状态
 */
public class UpdateHBJHStateVOAction extends AbstractFSAction<VoidActionResult> {

    private Object[] datas;
    private String mainId;

    public UpdateHBJHStateVOAction(Object[] datas, String mainId) {
        this.datas = datas;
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
        List<String> refIds = Arrays.asList("676f8edb-79d4-4d36-add8-b86fc9efa454");
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp hbjhLcp = iLcpFactory.createLcpByBEId("676f8edb-79d4-4d36-add8-b86fc9efa454");
        if (datas.length > 0) {
            List<Object> list = Arrays.asList(datas);
            for (Object data : list) {
                String id = ((LinkedHashMap) data).get("hbmxid").toString();
                String childId = ((LinkedHashMap) data).get("childid").toString();
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                String sql = " SELECT PARENTID FROM DGMOMPTDGMOMGLHQYHBJHMX WHERE ID = '" + id + "' ";
                Object o = getBqlExecuter().executeScalar(sql, refIds);
                if (o != null) {
                    String parentId = o.toString();
                    ModifyChangeDetail detail = new ModifyChangeDetail(parentId);
                    detail.getPropertyChanges().put("MomBakingStatus", "1");
                    hbjhLcp.modify(detail);
                }
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                ModifyChangeDetail detailChange = new ModifyChangeDetail(childId);
                detailChange.getPropertyChanges().put("MomEditState", "1");
                mainChange.addChildChangeSet("DGMOMGLYKRWMX", detailChange);
                this.getLcp().modify(mainChange);
            }
            hbjhLcp.save();
            this.getLcp().save();
        }
    }
}
