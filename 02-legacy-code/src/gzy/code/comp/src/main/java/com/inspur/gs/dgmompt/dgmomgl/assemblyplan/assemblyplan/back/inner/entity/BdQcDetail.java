package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: BallBiameterQc
 * @projectName code
 * @Description TODO
 * @date 2024年12月25日 11:37
 */
@Data
public class BdQcDetail {
    private String id;
    private String xbkId;
    private String ballDiameterId;
    private String batchNo;
    private String batchOrderId;
    private String reportStatus = "0";
}
