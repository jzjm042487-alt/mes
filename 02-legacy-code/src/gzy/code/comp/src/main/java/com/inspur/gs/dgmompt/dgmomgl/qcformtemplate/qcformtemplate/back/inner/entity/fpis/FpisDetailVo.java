package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: FpisDetailVo
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 11:36
 */
@Data
public class FpisDetailVo {
    /**
     * 标准工序模板ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String processTemplateId;
    /**
     * 标准工序模板名称
     */
    @TypeConversion(dataPropertyName = "MomProcessTemplateName")
    private String processTemplateName;
    /**
     * 标准工序模板下的工序列表
     */
    @TypeConversion(ignore = true)
    private List<FpisProcessVo> fpisProcessList;
}
