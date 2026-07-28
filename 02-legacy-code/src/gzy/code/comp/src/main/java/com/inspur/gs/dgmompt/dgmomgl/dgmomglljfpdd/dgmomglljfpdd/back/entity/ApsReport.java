package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: ManualReport
 * @projectName code
 * @Description TODO
 * @date 2023年09月30日 17:32
 */
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class ApsReport {
    /**
     * ":"长管1线ID",
     */
    private String line_id;
    @JSONField(serialize = false)
    private String gcdm;

    /**
     * ":"白班",
     */
    private String classes_id = "白班";

    /**
     * ":"2023-01-12",
     */
    private Date date;

    /**
     * ":1000,
     */
    private BigDecimal plan = BigDecimal.ZERO;

    /**
     * ":800
     */
    private BigDecimal real = BigDecimal.ZERO;


}
