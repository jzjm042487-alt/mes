package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * 工艺文件汇总
 */
@Data
@TableName(value = "CAPP_TNY_REQUIRE_IF")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "ROW")
public class CraftDocumentList extends Base {
    /**
     * 汇总文件名称
     */
    @XmlElement(name = "HZWJMC")
    @TableField("SUMMARY_FILE_NAME")
    private String HZWJMC;
    /**
     * 部件图号
     */
    @XmlElement(name = "BJTH")
    @TableField("PART_DRAWING_NUMBER")
    private String BJTH;
    /**
     * 版本
     */
    @XmlElement(name = "BB")
    @TableField("VERSION")
    private String BB;
    /**
     * 修订号
     */
    @XmlElement(name = "XDH")
    @TableField("REVISE_NUMBER")
    private String XDH;
    /**
     * 序号
     */
    @XmlElement(name = "XH")
    @TableField("SERIAL_NUMBER")
    private String XH;
    /**
     * 车间
     */
    @XmlElement(name = "CJ")
    @TableField("FARM")
    private String CJ;
    /**
     * 文件名称
     */
    @XmlElement(name = "WJMC")
    @TableField("FILE_NAME")
    private String WJMC;
    /**
     * 文件类型
     */
    @XmlElement(name = "WJLX")
    @TableField("FILE_TYPE")
    private String WJLX;
    /**
     * 页数
     */
    @XmlElement(name = "YS")
    @TableField("PAGE_NUMBER")
    private String YS;
    /**
     * 零件图号
     */
    @XmlElement(name = "LJTH")
    @TableField("SPARE_DRAWING_NUMBER")
    private String LJTH;
    /**
     * 件号
     */
    @XmlElement(name = "JH")
    @TableField("PIECE_NUMBER")
    private String JH;
    /**
     * 文件版本号
     */
    @XmlElement(name = "WJBBH")
    @TableField("FILE_VERSION_NUMBER")
    private String WJBBH;
    /**
     * 文件修订号
     */
    @XmlElement(name = "WJXDH")
    @TableField("FILE_REVISE")
    private String WJXDH;
}
