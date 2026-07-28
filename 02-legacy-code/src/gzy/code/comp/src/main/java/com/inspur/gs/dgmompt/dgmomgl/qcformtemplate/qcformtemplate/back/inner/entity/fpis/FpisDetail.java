package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: Fpis
 * @projectName code
 * @Description TODO
 * @date 2023年10月18日 18:22
 */
@Data
public class FpisDetail {
    /**
     * 标准工序模板ID
     */
    private String processTemplateId;
    /**
     * 标准工序模板名称
     */
    private String processTemplateName;
    /**
     * 模版-工序变化(1:新增,2:删除,3:正常(前端不显示新增、删除状态))
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private Integer dataStatus = 3;
    /**
     * 标准工序模板下的工序列表
     */
    @TypeConversion(ignore = true)
    private List<FpisProcess> fpisProcessList;

}
