package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: FpisProcess
 * @projectName code
 * @Description TODO
 * @date 2023年10月18日 18:29
 */
@Data
public class FpisProcessVo {
    /**
     * 标准工序模板绑定的工序ID
     */
    private String processId;
    /**
     * 编码
     */
    private String processCode;
    /**
     * 名称
     */
    private String processName;
    /**
     * 质检点类型 0:H/1:W processId_MomControlPoint
     */
    private String qcPointType;

    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 检验标准名称
     */
    private String qcStandardName;
    /**
     * 制造标准-工序-检验标准ID
     */
    private String fpisId;
    /**
     * 标准工序模板ID
     */
    private String processTemplateId;
    /**
     * 序号
     */
    private String serialNumber;
    /**
     * 模版-工序变化(1:新增,2:删除,3:正常(前端不显示新增、删除状态))
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private Integer dataStatus = 3;
}
