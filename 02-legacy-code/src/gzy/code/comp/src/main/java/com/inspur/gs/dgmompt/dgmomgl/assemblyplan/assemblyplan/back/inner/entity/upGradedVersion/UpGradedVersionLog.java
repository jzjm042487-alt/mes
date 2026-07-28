package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion;

import lombok.Data;

/**
 * @author guozy
 * @title: UpGradedVersionLog
 * @projectName code
 * @Description TODO
 * @date 2025年04月03日 10:28
 */
@Data
public class UpGradedVersionLog {

    private String id;
    private String partsOrderId;
    private String upGradedVersion;
    private String sourceVersion;
}
