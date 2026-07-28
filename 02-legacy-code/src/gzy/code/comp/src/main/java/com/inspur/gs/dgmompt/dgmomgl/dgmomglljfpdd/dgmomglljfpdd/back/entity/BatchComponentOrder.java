package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: BatchComponentOrder
 * @projectName code
 * @Description TODO
 * @date 2023年07月28日 1:24
 */
@Data
public class BatchComponentOrder {
    private String bcoId;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty = 0;
    private Integer dispatchDetailRemainNum = 0;
}
