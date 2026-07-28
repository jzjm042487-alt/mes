package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class PartsDrawingNumberWeldVo {
    /**
     * 分批订单ID  todo:处理分批id一样的情况
     */
    private String batchComponentOrderId;
    private String componentOrderId;
    private String materialCode;
    private String finishDetection;
    /**
     * 文件号
     */
    private String craftFileNumbers;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件编码
     */
    private String componentDrawingCode;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 零件物料ID
     */
    private String materialId;

    @TypeConversion(query = @Query(target = Integer.class, source = BigDecimal.class))
    private Integer zjlxh;
    /**
     * 文件号
     */
    private List<CraftFileNumbersWeldVo> children;
    /**
     * 显示
     */
    private String label;

    public String getLabel() {
        return this.componentDrawingNumber + (StringUtils.isNotBlank(this.materialCode) ? "-"+this.materialCode : "") +  "【" + this.componentDrawingName + "】";
    }

    public List<CraftFileNumbersWeldVo> getChildren() {
        List<CraftFileNumbersWeldVo> xx = new ArrayList<>();
        if (StringUtils.isNotBlank(this.craftFileNumbers)) {
            String[] craftFileNumbersArr = this.craftFileNumbers.split(",");
            for (String s : craftFileNumbersArr) {
                CraftFileNumbersWeldVo craftFileNumbersWeldVo = new CraftFileNumbersWeldVo();
                craftFileNumbersWeldVo.setCraftFileNumbers(s);
                xx.add(craftFileNumbersWeldVo);
            }
        }
        return xx;
    }
}
