package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.layout;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ZdhData
 * @projectName code
 * @Description 自动焊
 * @date 2023年09月05日 14:10
 */
@Data
public class ZdhData extends LayOutData {
    /**
     * 小屏形式
     */
    private String smallScreenForm;
    /**
     * 次大屏(拼屏)形式
     */
    private String splicingScreenForm;
    /**
     * 简图编号
     */
    private String sketchNo;
    /**
     * 扁钢长度
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer flatSteelLength;
}
