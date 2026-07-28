package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.Data;

/**
 * 项次默认值Vo
 *
 * @author guozy
 * @title: QcItemGroup
 * @projectName code  '' qdtDefaultId,'' defaultValue,''  upperLimits,'' lowerLimits,
 * @date 2023年10月04日 11:29
 */
@Data
public class DescPair {
    private String desc;
    private String typeName;

    public DescPair(String desc, String typeName) {
        this.desc = desc;
        this.typeName = typeName;
    }

    public DescPair() {
    }
}
