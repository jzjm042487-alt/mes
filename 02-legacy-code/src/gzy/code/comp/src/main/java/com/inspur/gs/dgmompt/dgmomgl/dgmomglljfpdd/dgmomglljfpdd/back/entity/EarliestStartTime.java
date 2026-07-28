package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: Materials
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:01
 */
@Data
public class EarliestStartTime {
    /**
     * 	产线ID	Varchar(10)
     */
    private String lineId;

    /**
     * 	时间	datetime
     */
    private Date time;

}
