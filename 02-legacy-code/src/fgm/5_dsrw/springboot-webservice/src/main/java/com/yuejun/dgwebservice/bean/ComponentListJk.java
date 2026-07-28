package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 零件清单
 */
@Data
@TableName(value = "CAPP_COMPONENTS_LIST_IF_TEMP")
public class ComponentListJk extends Base {


    /**
     * 设计压力
     */

    private String DESIGNPRESSURE;

    /**
     * 工作压力
     */

    private String WORKPRESSURE;

    /**
     * 水压压力
     */

    private String WATERPRESSURE;

    /**
     * 文件号
     */
    @TableField("FILE_NO")
    private String FILE_NO;
    /**
     * 版本
     */
    @TableField("VERSION")
    private String VERSION;


    @TableField("REVISE_NO")
    private String REVISE_NO;

    /**
     * 出产车间
     */
    @TableField("FARM")
    private String FARM;

    /**
     * 序号
     */
    @TableField("SEQ_NO")
    private String SEQ_NO;

    /**
     * 图号
     */
    @TableField("DRAWING")
    private String DRAWING;

    /**
     * 零件编码
     */
    @TableField("COMP_CODE")
    private String COMP_CODE;

    /**
     * 零件名称
     */
    @TableField("COMP_NAME")
    private String COMP_NAME;
    /**
     * PLM名称
     */
    @TableField("PLM_NAME")
    private String PLM_NAME;
    /**
     * 设计数量
     */
    @TableField("QTY")
    private String QTY;
    /**
     * 材料
     */
    @TableField("MRL")
    private String MRL;
    /**
     * 单重
     */
    @TableField("SINGLE_WEIGHT")
    private String SINGLE_WEIGHT;
    /**
     * 总重
     */
    @TableField("SUM_WEIGHT")
    private String SUM_WEIGHT;

    /**
     * 直径
     */
    @TableField("DIAMETER")
    private String DIAMETER;
    /**
     * 壁厚
     */
    @TableField("WALL_THICK")
    private String WALL_THICK;
    /**
     * 长度
     */
    @TableField("LEN")
    private String LEN;
    /**
     * 宽度
     */
    @TableField("WIDTH")
    private String WIDTH;
    /**
     * 高度
     */
    @TableField("HEIGHT")
    private String HEIGHT;
    /**
     * 厚度
     */
    @TableField("THICK")
    private String THICK;
    /**
     * 下料尺寸
     */
    @TableField("BLANK_SIZE")
    private String BLANK_SIZE;
    /**
     * 工艺路线
     */
    @TableField("ROUTE_LINE")
    private String ROUTE_LINE;

    @TableField("IS_ACTIVE")
    private Integer IS_ACTIVE;

    @TableField("IS_DELETE")
    private Integer IS_DELETE;

    @TableField("DELETED")
    private String DELETED;

    @TableField("DATA_ROLE")
    private String DATA_ROLE;

    @TableField("DATA_ROLE1")
    private String DATA_ROLE1;

    @TableField("DATA_ROLE2")
    private String DATA_ROLE2;

    @TableField("UDA1")
    private String UDA1;
    @TableField("UDA2")
    private String UDA2;
    @TableField("UDA3")
    private String UDA3;
    @TableField("UDA4")
    private String UDA4;
    @TableField("UDA5")
    private String UDA5;
    @TableField("UDA6")
    private String UDA6;
    @TableField("UDA7")
    private String UDA7;
    @TableField("UDA8")
    private String UDA8;
    @TableField("UDA9")
    private String UDA9;
    @TableField("UDA10")
    private String UDA10;

    @TableField("UDA1C")
    private String UDA1C;
    @TableField("UDA2C")
    private String UDA2C;
    @TableField("UDA3C")
    private String UDA3C;
    @TableField("UDA4C")
    private String UDA4C;
    @TableField("UDA5C")
    private String UDA5C;

    @TableField("UDA1N")
    private String UDA1N;
    @TableField("UDA2N")
    private String UDA2N;
    @TableField("UDA3N")
    private String UDA3N;
    @TableField("UDA4N")
    private String UDA4N;
    @TableField("UDA5N")
    private String UDA5N;
    /**
     * 工艺备注
     */
    @TableField("GYBZ")
    private String GYBZ;
    /**
     * 工艺数量
     */
    @TableField("GYSL")
    private String GYSL;
    /**
     * 材料备注
     */
    @TableField("CLBZ")
    private String CLBZ;
    /**
     * 设计备注
     */
    @TableField("SJBZ")
    private String SJBZ;

    /**
     * 定额
     */
    @TableField("DE")
    private String DE;
    /**
     * T5零件代号
     */
    @TableField("T5LJDH")
    private String T5LJDH;
    /**
     * 记录序号
     */
    @TableField("JLXH")
    private String JLXH;
    /**
     * PLM零件规格
     */
    @TableField("PLM_GUIGE")
    private String PLM_GUIGE;

    @TableField("WLLB_GID")
    private String WLLB_GID;
    /**
     * 零件类别(新)
     */
    @TableField("LJLB")
    private String LJLB;
    /**
     * 物料(新)
     */
    @TableField("WL")
    private String WL;

    /**
     * 一体化平台
     * 物料ID
     */
    @TableField("WLID")
    private String WLID;


}

