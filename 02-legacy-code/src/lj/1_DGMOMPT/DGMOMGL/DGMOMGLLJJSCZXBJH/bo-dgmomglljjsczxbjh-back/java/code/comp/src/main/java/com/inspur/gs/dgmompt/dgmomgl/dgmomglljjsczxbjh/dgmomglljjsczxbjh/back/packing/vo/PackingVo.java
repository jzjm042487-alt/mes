package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.vo;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.entity.Packing;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2024/6/5$
 * @see
 */
@Data
public class PackingVo {
    /**
     * id
     */
    private String id;
    /**
     * 包号
     */
    private String momPackageNo;
    /**
     * 包装实体
     */
    private List<Packing> packings;
    /**
     * 报工人
     */
    private String momPackers;
    /**
     * 包装类型
     */
    private String momType;
    /**
     * 是否免水压
     */
    private String momIsHydraulic;

    /**
     * 工厂短名
     */
    private String momFactoryShortName;
}
