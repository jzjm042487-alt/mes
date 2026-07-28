package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: 弯管计划树
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class ElbowComponentStock {
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 需求数量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty;
    /**
     * 库存数量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer stockNum;
}
