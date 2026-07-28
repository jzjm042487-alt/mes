package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.qcPointTemplate;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: QcPointTemplate
 * @projectName code
 * @Description TODO
 * @date 2023年10月17日 18:25
 */
@Data
public class QcPointTemplate {
    private String id;
    private String name;
    private String processTemplateId;
    private String processTemplateName;
    private String remark;
    private String hasDisable = "0";
    private String defaultTemplate = "0";
    @TypeConversion(ignore = true)
    @LcpIgnore
    private List<QcPointTemplateDetail> qcPointTemplateDetail;
}
