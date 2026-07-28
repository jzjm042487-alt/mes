package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigDecimal;

/**
 * 零件清单
 */
@Data
@TableName(value = "CAPP_COMPONENTS_LIST_IF_TEMP")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "ROW") //文件的根元素
public class ComponentList extends Base {


    @TableField("DESIGNPRESSURE")
    private String DESIGNPRESSURE;

    @TableField("WORKPRESSURE")
    private String WORKPRESSURE;

    @TableField("WATERPRESSURE")
    private String WATERPRESSURE;



    @TableField("WLID")
    private String WLID;

    /**
     *
     */

    @TableField("UDA6")
    private String UDA6;

    /**
     *
     */

    @TableField("UDA7")
    private String UDA7;

    /**
     * 文件号
     */
    @XmlElement(name = "WJH")
    @TableField("FILE_NO")
    private String WJH;
    /**
     * 版本
     */
    @XmlElement(name = "BB")
    @TableField("VERSION")
    private String BB;
    /**
     * 出产车间
     */
    @XmlElement(name = "CCCJ")
    @TableField("FARM")
    private String CCCJ;
    /**
     * 序号
     */
    @XmlElement(name = "XH")
    @TableField("SEQ_NO")
    private String XH;
    /**
     * 图号
     */
    @XmlElement(name = "TH")
    @TableField("DRAWING")
    private String TH;
    /**
     * 零件编码
     */
    @XmlElement(name = "LJBM")
    @TableField("COMP_CODE")
    private String LJBM;
    /**
     * 零件名称
     */
    @XmlElement(name = "LJMC")
    @TableField("COMP_NAME")
    private String LJMC;
    /**
     * PLM名称
     */
    @XmlElement(name = "PLMMC")
    @TableField("PLM_NAME")
    private String PLMMC;
    /**
     * 设计数量
     */
    @XmlElement(name = "SJSL")
    @TableField("QTY")
    private String SJSL;
    /**
     * 材料
     */
    @XmlElement(name = "CL")
    @TableField("MRL")
    private String CL;
    /**
     * 单重
     */
    @XmlElement(name = "DZ")
    @TableField("SINGLE_WEIGHT")
    private String DZ;
    /**
     * 总重
     */
    @XmlElement(name = "ZZ")
    @TableField("SUM_WEIGHT")
    private String ZZ;
//    /**
//     * 物料
//     */
//    @XmlElement(name = "WL")
//    private String WL;
    /**
     * 直径
     */
    @XmlElement(name = "ZJ")
    @TableField("DIAMETER")
    private String ZJ;
    /**
     * 壁厚
     */
    @XmlElement(name = "BH")
    @TableField("WALL_THICK")
    private String BH;
    /**
     * 长度
     */
    @XmlElement(name = "CD")
    @TableField("LEN")
    private String CD;
    /**
     * 宽度
     */
    @XmlElement(name = "KD")
    @TableField("WIDTH")
    private String KD;
    /**
     * 高度
     */
    @XmlElement(name = "GD")
    @TableField("HEIGHT")
    private String GD;
    /**
     * 厚度
     */
    @XmlElement(name = "HD")
    @TableField("THICK")
    private String HD;
    /**
     * 下料尺寸
     */
    @XmlElement(name = "XLCC")
    @TableField("BLANK_SIZE")
    private String XLCC;
    /**
     * 工艺路线
     */
    @XmlElement(name = "GYLX")
    @TableField("ROUTE_LINE")
    private String GYLX;
    /**
     * 工艺备注
     */
    @XmlElement(name = "GYBZ")
    @TableField("GYBZ")
    private String GYBZ;
    /**
     * 工艺数量
     */
    @XmlElement(name = "GYSL")
    @TableField("GYSL")
    private String GYSL;
    /**
     * 材料备注
     */
    @XmlElement(name = "CLBZ")
    @TableField("CLBZ")
    private String CLBZ;
    /**
     * 设计备注
     */
    @XmlElement(name = "SJBZ")
    @TableField("SJBZ")
    private String SJBZ;

    /**
     * 定额
     */
    @XmlElement(name = "DE")
    @TableField("DE")
    private String DE;

    /**
     * T5零件代号
     */
    @XmlElement(name = "T5LJDH")
    @TableField("T5LJDH")
    private String T5LJDH;

    /**
     * 记录序号
     */
    @XmlElement(name = "JLXH")
    @TableField("JLXH")
    private String JLXH;

    /**
     * PLM零件规格
     */
    @XmlElement(name = "PLM_GUIGE")
    @TableField("PLM_GUIGE")
    private String PLM_GUIGE;

    /**
     * 零件类别
     */
    @XmlElement(name = "LJLB")
    @TableField("LJLB")
    private String LJLB;

    /**
     * 物料
     */
    @XmlElement(name = "WL")
    @TableField("WL")
    private String WL;


    @TableField(exist = false)
    private String JOBNUMBER;

    @TableField(exist = false)
    private String PARTSDRAWINGNUMBER;

    @TableField(exist = false)
    private String COMPONENTDRAWINGNUMBER;

    @TableField(exist = false)
    private String PROCESSNAME;




    @TableField(exist = false)
    private BigDecimal FINISHEDNUM;



    @TableField(exist = false)
    private String ID;



}
