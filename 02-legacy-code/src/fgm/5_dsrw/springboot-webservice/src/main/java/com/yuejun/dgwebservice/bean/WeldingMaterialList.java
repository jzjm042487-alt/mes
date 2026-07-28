package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * 焊材汇总
 */
@Data
@TableName(value = "MOM_WELDING_MATERIAL")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "ROW")
public class WeldingMaterialList extends BaseP {

    /**
     * 文件名称
     */
    @XmlElement(name = "WJMC")
    private String WJMC;

    /**
     * 零件清单图号
     */
    @XmlElement(name = "LJQDTH")
    private String LJQDTH;
    /**
     * 版本
     */
    @XmlElement(name = "BB")
    private String BB;

    /**
     * 修订号
     */
    @XmlElement(name = "XDH")
    private String XDH;
    /**
     * 序号
     */
    @XmlElement(name = "XH")
    private String XH;
    /**
     * 车间
     */
    @XmlElement(name = "CJ")
    private String CJ;

    /**
     *
     */
    @XmlElement(name="LJQDMC")
    private String LJQDMC;
    /**
     *
     */
    @XmlElement(name="BH")
    private String BH;
    /**
     *
     */
    @XmlElement(name="HFBM")
    private String HFBM;

    /**
      *零件图号1[seq_no]
     */
    @XmlElement(name="LJTH1")
    private String LJTH1;

    /**
     * 零件图号2[seq_no]
     */
    @XmlElement(name="LJTH2")
    private String LJTH2;

    /**
     * 焊接方法
     */
    @XmlElement(name="HJFF")
    private String HJFF;

    /**
     * 焊缝类型
     */
    @XmlElement(name="HFLX")
    private String HFLX;

    /**
     * 焊材名称
     */
    @XmlElement(name="HCMC")
    private String HCMC;

    /**
     * 焊材牌号
     */
    @XmlElement(name="HCPH")
    private String HCPH;

    /**
     * 焊材规格
     */
    @XmlElement(name="HCGG")
    private String HCGG;

    /**
     * 焊材定额
     */
    @XmlElement(name="HCDE")
    private String HCDE;

}
