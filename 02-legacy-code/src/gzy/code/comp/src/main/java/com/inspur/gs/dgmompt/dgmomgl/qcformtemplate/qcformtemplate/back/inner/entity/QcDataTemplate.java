package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import lombok.Data;

import java.util.List;

/**
 * 质检数据模板
 * @author guozy
 * @title: QcFormTemplate
 * @date 2023年10月04日 13:59
 */
@Data
public class QcDataTemplate {
    /**
     * id
     */
    private String id;
    /**
     * 模板名称
     */
    private String name;
    /**
     * 备注
     */
    private String remark;
    /**
     * 表单模板-检验标准主表ID
     */
    @Association
    private String qcTemplateQcStandardId;
    /**
     * 默认值
     */
    @LcpIgnore
    private List<QdtDefault> qdtDefaults;
}
