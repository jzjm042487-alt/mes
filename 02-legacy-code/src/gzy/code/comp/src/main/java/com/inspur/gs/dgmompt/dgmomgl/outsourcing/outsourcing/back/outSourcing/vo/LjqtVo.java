package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class LjqtVo {
    /**
     * 部件图号
     */
    private String bjth;
    /**
     * 工号
     */
    private String gh;

    /**
     * id
     */
    private String id;
    /**
     * 材质
     */
    private String cz;

    /**
     * 零件图号
     */
    private String ljth;

    /**
     * 需求数量
     */
    @TypeConversion(query = @Query(source = String.class, target = BigDecimal.class))
    private BigDecimal xqsl;

    /**
     * 规格
     */
    private String gg;

    /**
     * 序号
     */
    private String xh;

    /**
     * 零件名称
     */
    private String ljmc;

    /**
     * 库存数量
     */
    @TypeConversion(query = @Query(source = String.class, target = BigDecimal.class))
    private BigDecimal kcsl;

    /**
     * 齐套描述
     */
    private String qb;

    public String getQb() {
        return xqsl.compareTo(BigDecimal.ZERO) > 0 ? (kcsl.compareTo(xqsl) < 0 ? "未齐备" : "齐备") : "需求数为0";
    }

    public void setKcsl(BigDecimal kcsl) {
        this.kcsl = kcsl == null ? BigDecimal.ZERO : kcsl.setScale(2, RoundingMode.DOWN);
    }

    public void setXqsl(BigDecimal xqsl) {
        this.xqsl = xqsl == null ? BigDecimal.ZERO : xqsl.setScale(2, RoundingMode.DOWN);
        ;
    }
}
