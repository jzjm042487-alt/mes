package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/6/25$
 * @see
 */
@Data
public class DischargeImportPF {
    /**
     * null
     */
    private String ID;

    /**
     * null
     */
    private String MOMDIRECTIONAL;

    /**
     * 材质
     */
    private String MOMMATERIAL;

    /**
     * 拼法
     */
    private String MOMPF;

    /**
     * 规格
     */
    private String MOMSPECIFICATIONS;

    /**
     * 管屏图号
     */
    private String MOMTUBEDRAWNO;

    /**
     * 用料长度
     */
    private BigDecimal MOMUSELENGTH;

    /**
     * 用料数量
     */
    private BigDecimal MOMUSENUMBER;

    /**
     * null
     */
    private String PARENTID;
    private String MOMJOBNUMBER;
    private String MOMPARTSDRAWINGNUMBER;
    private BigDecimal check;
}
