package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: ComponentGroup
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 19:11
 */
@Data
public class Weld104DispatchQcVo {

    private String beforeHtDesc;
    private String afterHt1Desc;
    private String afterHt2Desc;
    private String afterHt3Desc;
    private String afterHt4Desc;
    private String afterHt5Desc;
    private String afterWpDesc;
    /**
     * 流转卡号
     */
    private String momFileNumbers;
    /**
     * 工艺详情ID
     */
    private String routingDetailId;
    /**
     * 工序序号
     */
    private String processSerialnumber;
    /**
     * 派工单id
     */
    private String dispatchOrderId;
    /**
     *焊缝编码
     */
    private String weldNo;
    /**
     *零件图号
     */
    private String componentDrawingNumber;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partDrawingNumber;
    /**
     *零件名称
     */
    private String componentDrawingName;
    /**
     *工序名称
     */
    private String processName;
    /**
     *工序号
     */
    private String processNo;
    /**
     *部件id
     */
    private String partOrderPlanId;
    /**
     *104焊缝配置比例id
     */
    private String weldModelConfigId;
    /**
     * 提报状态(0:未提报,1:已提报)
     */
    private String planStatus;
    /**
     * 探伤节点、方式列表
     */
    @TypeConversion(ignore = true)
    private List<Weld104DispatchQcDetailVo> weldNodeTypes;
}
