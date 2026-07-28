package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums;

/**
 * @author guozy
 * @title: ProductionStatus
 * @projectName code
 * @Description TODO
 * @date 2023年11月24日 12:20
 */
public enum ProductionStatus {
    WBG("0"),
    YBG("1"),
    YWG("2");
    public final String status;
    ProductionStatus(String status) {
        this.status = status;
    }
}
