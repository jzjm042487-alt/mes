package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.layout;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ZdhData
 * @projectName code
 * @Description 弯管
 * @date 2023年09月05日 14:10
 */
@Data
public class WgData extends LayOutData {
    /**
     * 孔组件编号
     */
    private String holeAssemblyNo;
    /**
     * 弯管图号
     */
    private String bendDrawingNo;
    /**
     * 管屏图号（零件图号 -0）
     */
    private String tubePanelDrawingNo;
    /**
     * 弯管生产类型(0:孔组件,1:挖孔)
     */
    private String wgType;
    /**
     * 左侧直殷长度
     */
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String leftStraightLength;
    /**
     * 右侧直殷长度
     */
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String rightStraightLength;
    /**
     * 弯管半径
     */
    private String bendingRadius;
    /**
     * 弯头数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer elbowHeadNumber;
}
