package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: ProjectModeling
 * @projectName code
 * @Description 部件质检建模关联(主)
 * @date 2023年10月19日 16:41
 */
@Data
public class QcProjectModel {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 制造标准ID
     */
    private String facStandardId;
    /**
     * 生产订单ID
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private String partOrderId;
    /**
     * 制造标准名称
     */
    private String facStandardName;
    /**
     * 质检点模板名称(多个逗号隔开)  不传
     */
    private String qcTemplateNames;
    /**
     * 工序模板-质检点模板(子)
     */
    @TypeConversion(ignore = true)
    @LcpIgnore
    private List<QpmQptQt> qpmQptQts;
    /**
     * 部件质检建模关联-派工单-质检模板(子)
     */
    @TypeConversion(ignore = true)
    @LcpIgnore
    private List<ComponentGroup> componentGroups;
}
