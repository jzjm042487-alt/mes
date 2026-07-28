package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: Materials
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:01
 */
@Data
public class LongPipelineAllocation {
    @JSONField(serialize = false)
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer numberI;
    /**
     * 	数量	Integer(10)
     */
    private Integer number;

    /**
     * 	切法次数	Integer(10)
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer cutsNumber;

}
