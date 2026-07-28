package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.blankingGraded;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ZdhBlanking
 * @projectName code
 * @Description TODO
 * @date 2024年03月19日 14:56
 */
@Data
public class ZdhBlankingDetail {
    /**
     * 自动焊落料单ID
     */
    private String id;
    /**
     * 拼屏组
     */
    private String MomSplicingScreenGroup;
    private String upgradeVersion;
    /**
     * 拼屏形式
     */
    private String MomSplicingScreenForm;
    /**
     * 小屏形式
     */
    private String MomSmallScreenForm;
    /**
     * 根数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer MomRequiredNumber;
    /**
     * 屏数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer MomScreenNumber;
    /**
     * 顺序号
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer MomSplicingScreenOrder;
    /**
     * 长度
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer MomRequiredLength;
    /**
     * 剩余根数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer MomReorderNumber;
    /**
     * 转序
     */
    private String MomReorder;
    /**
     * 新拼屏形式
     */
    @TypeConversion(ignore = true)
    @LcpIgnore
    private String newSplicingScreenForm;

}
