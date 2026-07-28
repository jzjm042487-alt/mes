package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
import lombok.Data;

/**
 * @author guozy
 * @title: QcTypeInResult
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 14:46
 */
@Data
public class QcTypeInResult {
    /**
     * 数据ID 不传
     */
    private String id;
    /**
     * 普通质检ID,探伤片位ID  不传
     */
    private String qcRelationId;
    /**
     * 项次分组名称
     */
    private String qcGroupName;
    /**
     * 项次名称
     */
    private String qcItemName;
    /**
     * 技术要求
     */
    private String technicalFile;
    private String conformResult;
    private String remark;
    /**
     * 结果值
     */
    private String qcResult;
    /**
     * 数据默认值ID
     */
    @Association
    private String qdtDefaultId;
}
