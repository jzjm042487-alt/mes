package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "DGMOMPTEJKGLLJHCJCSJWH")
public class DgMombtEjkglLjhcjcsjwh {
    private static final long serialVersionUID = 1L;

    /**
     * 物品号
     */
    private String MOMLTEMNUMBER;

    /**
     * 安全库存数量
     */
    private String MOMSAFETYSTOCKQUANTITY;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 是否弃用
     */
    private String MOMLSABANDON;

    /**
     * 备用字段9
     */
    private String MOMBY9;

    /**
     * ID
     */
    @TableId(value = "ID",type = IdType.AUTO)
    private String ID;

    /**
     * 焊材牌号
     */
    private String MOMWELDMARK;

    /**
     * 焊材规格
     */
    private String MOMWELDSPECIFICATIONS;

    /**
     *  备用字段1
     */
    private String MOMBY1;

    /**
     *  备用字段8
     */
    private String MOMBY8;

    /**
     * 是否核电
     */
    private String MOMISNUCLEARPOWER;

    /**
     *  备用字段3
     */
    private String MOMBY3;

    /**
     *  备用字段4
     */
    private String MOMBY4;

    /**
     * 备注
     */
    private String MOMNOTES;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 数据新增和更新的人和时间
     */
    private String MOMCREATEEDIT;

    /**
     * 焊材类型
     */
    private String MOMWELDNAME;

    /**
     *  备用字段5
     */
    private String MOMBY5;

    /**
     * 数据状态
     */
    private String MOMDATASTATE;

    /**
     *  备用字段7
     */
    private String MOMBY7;

    /**
     *  备用字段10
     */
    private String MOMBY10;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 核电最大烘焙次数
     */
    private String MOMNUCLEARPOWERMAXBAKINGTIMES;

    /**
     *  备用字段6
     */
    private String MOMBY6;

    /**
     * 常规最大烘焙次数
     */
    private String MOMCOMMONMAXBAKINGTIMES;

    /**
     * 焊材id
     */
    private String MOMWELDID;
}
