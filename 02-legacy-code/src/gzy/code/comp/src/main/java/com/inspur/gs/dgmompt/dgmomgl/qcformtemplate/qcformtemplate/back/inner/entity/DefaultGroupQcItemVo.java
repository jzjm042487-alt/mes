package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * 项次默认值Vo
 * @author guozy
 * @title: QcItemGroup
 * @projectName code  '' qdtDefaultId,'' defaultValue,''  upperLimits,'' lowerLimits,
 * @date 2023年10月04日 11:29
 */
@Data
public class DefaultGroupQcItemVo {
    /**
     * 项次分组名称
     */
    private String groupName;
    /**
     * 项次分组ID
     */
    private String groupId;
    /**
     * 默认值列表
     */
    private List<DefaultQcItemVo> qcItems;
}
