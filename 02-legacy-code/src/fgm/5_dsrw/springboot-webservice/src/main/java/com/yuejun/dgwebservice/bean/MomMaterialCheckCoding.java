package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * 检验编号物料凭证
 */
@Data
@TableName(value = "MOM_MATERIAL_CHECK_CODING")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "LSOUT")
public class MomMaterialCheckCoding extends YBase{

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String ID;

    /**
     * 物料凭证编号
     */
    private String MBLNR;

    /**
     * 物料凭证中的项目
     */
    private String ZEILE;

    /**
     * 凭证行的唯一标识
     */
    private String LINE_ID;

    /**
     * 	移动类型（库存管理）
     */
    private String BWART;

    /**
     * 物料号
     */
    private String MATNR;

    /**
     * 库存地点
     */
    private String LGORT;

    /**
     * 批号
     */
    private String CHARG;

    /**
     * 供应商帐户号
     */
    private String LIFNR;

    /**
     * 借方/贷方标识
     */
    private String SHKZG;

    /**
     * 数量
     */
    private String MENGE;

    /**
     * 移动标识
     */
    private String KZBEW;

    /**
     * 物料凭证中的原始行
     */
    private String URZEI;

    /**
     * 交易/事件类型
     */
    private String VGART_MKPF;

    /**
     * 凭证中的过帐日期
     */
    private String BUDAT_MKPF;

    /**
     * 输入时间
     */
    private String CPUTM_MKPF;

    /**
     * 用户名 
     */
    private String USNAM_MKPF;

    /**
     * 参考凭证编号 
     */
    private String XBLNR_MKPF;

    /**
     * 交货
     */
    private String VBELN_IM;

    /**
     * 交货项目
     */
    private String VBELP_IM;

    /**
     * 凭证中的凭证日期
     */
    private String BLDAT;

    /**
     * 订单号
     */
    private String AUFNR;

    /**
     * 预留/相关需求的编号
     */
    private String RSNUM;

    /**
     * 预留/相关需求的项目编号
     */
    private String RSPOS;

    /**
     * 采购订单编号
     */
    private String EBELN;

    /**
     * 采购凭证的项目编号 
     */
    private String EBELP;

    /**
     * 检验编号
     */
    private String ATWRT;

    /**
     * 货架寿命到期日 
     */
    private String VFDAT;

    /**
     * 卸货点
     */
    private String ABLAD;

    /**
     * 部件ID
     */
    private String PARTPLANID;

    /**
     * 项目ID
     */
    private String PROPLANID;

    /**
     * 部件图号
     */
    private String PARTDRAWNUM;

    /**
     * 工号
     */
    private String PROPLANNUM;

    /**
     * 材质
     */
    private String MRL;

    /**
     * 规格
     */
    private String GUIGE;

    /**
     * 零件名称
     */
    private String COMP_NAME;

    /**
     *  
     */
    private String PARENT_ID;

    /**
     *  
     */
    private String LINE_DEPTH;

    /**
     *  
     */
    private String WERKS;

    /**
     *  
     */
    private String INSMK;

    /**
     *  
     */
    private String ZUSCH;

    /**
     *  
     */
    private String ZUSTD;

    /**
     *  
     */
    private String SOBKZ;

    /**
     *  
     */
    private String KUNNR;

    /**
     *  
     */
    private String KDAUF;

    /**
     *  
     */
    private String KDPOS;

    /**
     *  
     */
    private String KDEIN;

    /**
     *  
     */
    private String PLPLA;

    /**
     *
     */
    @XmlElement(name = "__BEV2__ED_AEDAT")
    private String BEV2_ED_AEDAT;


    /**
     *  
     */
    private String MAKTX;
    
    
}
