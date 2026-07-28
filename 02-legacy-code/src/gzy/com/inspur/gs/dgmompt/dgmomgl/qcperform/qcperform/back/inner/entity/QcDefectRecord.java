package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: QcTypeInResult
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 14:46
 */
@Data
public class QcDefectRecord {
    /**
     *
     */
    private String id;
    private String defectDesc;
    private String remark;
    private String weldQcTaskId;
    private String imageName;

}
