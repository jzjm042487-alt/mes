package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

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
