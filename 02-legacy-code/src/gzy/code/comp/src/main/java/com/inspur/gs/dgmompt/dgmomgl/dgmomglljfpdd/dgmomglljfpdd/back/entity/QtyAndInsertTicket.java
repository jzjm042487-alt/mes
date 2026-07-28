package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: QtyAndInsertTicket
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 23:51
 */
@Data
public class QtyAndInsertTicket {
    private Integer qty;

    private Integer dispatchDetailRemainNum;
    private String lineId;
    private Boolean insertTicket;

    public QtyAndInsertTicket(String lineId, Integer qty, Boolean insertTicket) {
        this.qty = qty;
        this.lineId = lineId;
        this.insertTicket = insertTicket;
    }
}
