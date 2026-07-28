package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * @author LJ
 * @date 2024/2/19$
 * @see
 */
@Data
public class Nesting {
    private String id;
    private String line_id;
    private String yearmonth;
    private BigDecimal pipeLDischarge;
    private BigDecimal pipeSDischarge;
    private String momjobnumber;
    private String mompartsdrawingnumber;
    private Timestamp starttime;
    private String rate;
}
