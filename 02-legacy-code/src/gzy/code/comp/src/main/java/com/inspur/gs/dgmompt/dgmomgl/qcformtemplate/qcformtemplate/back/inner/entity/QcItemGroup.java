package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * 项次分组
 * @author guozy
 * @title: QcItemGroup
 * @projectName code
 * @date 2023年10月04日 11:29
 */
@Data
public class QcItemGroup {
    /**
     * id
     */
    private String id;
    /**
     * 分组名称
     */
    private String momItemGrouping;
    /**
     * 分组类型(执行类型(1:检查,2:探伤,3:生产,4:缺陷,5:评片))
     */
    private String momGroupingType;
    /**
     * 分组下的项次
     */
    private List<QcItem> qcItems;
}
