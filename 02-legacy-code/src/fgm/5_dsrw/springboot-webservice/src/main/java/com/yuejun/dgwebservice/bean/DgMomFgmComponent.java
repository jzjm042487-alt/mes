package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author fgm
 * @create 2023-06-10 17:29
 */
@Data
@TableName(value = "DGMOMPTDGFGMCOMPONENT")
public class DgMomFgmComponent {

    @TableField("DESIGNPRESSURE")
    private String DESIGNPRESSURE;

    @TableField("WORKPRESSURE")
    private String WORKPRESSURE;

    @TableField("WATERPRESSURE")
    private String WATERPRESSURE;

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private String CODE;

    /**
     *
     */
    private String UDA2;

    /**
     *
     */
    private String FILELD;

    /**
     *
     */
    private String PLMNAME;

    /**
     *
     */
    private String COMPCODE;

    /**
     *
     */
    private String SEQNO;

    /**
     *
     */
    private String UDA2N;

    /**
     *
     */
    private String UDA2C;

    /**
     *
     */
    private String UDA4C;

    /**
     *
     */
    private Date CREATEDATE;

    /**
     *
     */
    private String SSLIGUID;

    /**
     *
     */
    private String DRAWING;

    /**
     *
     */
    private String UDA5;

    /**
     *
     */
    private String THICK;

    /**
     *
     */
    private String SSLJDH;

    /**
     *
     */
    private String UDA10;

    /**
     *
     */
    private String SUMWEIGHT;

    /**
     *
     */
    private String ID;

    /**
     *
     */
    private String LEN;

    /**
     *
     */
    private String UDA3;

    /**
     *
     */
    private String WALLTHICK;

    /**
     *
     */
    private String SJBZ;

    /**
     *
     */
    private String MOMCOUNT;

    /**
     *
     */
    private String SINGLEWEIGHT;

    /**
     *
     */
    private String BJGUID;

    /**
     *
     */
    private String HEIGHT;

    /**
     *
     */
    private String ISACTIVE;

    /**
     *
     */
    private String SSBJBB;

    /**
     *
     */
    private String GYSL;

    /**
     *
     */
    private String JLXH;

    /**
     *
     */
    private String UDA7;

    /**
     *
     */
    private String MODIFYID;

    /**
     *
     */
    private String DATAROLE1;

    /**
     *
     */
    private String ROUTELINE;

    /**
     *
     */
    private String GYBZ;

    /**
     *
     */
    private String UDA9;

    /**
     *
     */
    private String UDA5N;

    /**
     *
     */
    private String PLMGUIGE;

    /**
     *
     */
    private String UDA6;

    /**
     *
     */
    private String CREATEID;

    /**
     *
     */
    private String UDA1;

    /**
     *
     */
    private String T5LJDH;

    /**
     *
     */
    private String SSBJDH;

    /**
     *
     */
    private String MOMVERSION;

    /**
     *
     */
    private String UDA4;

    /**
     *
     */
    private String REVISENO;

    /**
     *
     */
    private String ISDELETE;

    /**
     *
     */
    private String SSBJGUID;

    /**
     *
     */
    private String PID;

    /**
     *
     */
    private String FARM;

    /**
     *
     */
    private String FILENO;

    /**
     *
     */
    private String UDA4N;

    /**
     *
     */
    private String DIAMETER;

    /**
     *
     */
    private String DATAROLE2;

    /**
     *
     */
    private String WL;

    /**
     *
     */
    private String WLID;

    /**
     *
     */
    private String LJLB;

    /**
     *
     */
    private String UDA5C;

    /**
     *
     */
    private Date VERSION;

    /**
     *
     */
    private String FILEGUID;

    /**
     *
     */
    private String UDA3N;

    /**
     *
     */
    private String BLANKSIZE;

    /**
     *
     */
    private Date MODIFYDATE;

    /**
     *
     */
    private String UDA1C;

    /**
     *
     */
    private String UDA1N;

    /**
     *
     */
    private String DE;

    /**
     *
     */
    private String UDA8;

    /**
     *
     */
    private String QTY;

    /**
     *
     */
    private String DATAROLE;

    /**
     *
     */
    private String UDA3C;

    /**
     *
     */
    private String WLLBGID;

    /**
     *
     */
    private String WIDTH;

    /**
     *
     */
    private String SSLJBB;

    /**
     *
     */
    private String COMPNAME;

    /**
     *
     */
    private String MRL;

    /**
     *
     */
    private String CLBZ;

    /** 弯管区域/弯曲信息（JSON，来自解析接口 Bending_information） */
    @TableField("BENDREGION")
    private String BENDREGION;


    @TableField(exist = false)
    private String FILENAME;


    @TableField(exist = false)
    private String FFARM;
    private Integer ZJLXH;

    @TableField(exist = false)
    private String FZZD;

    @TableField(exist = false)
    private String ROUTEID;

    @TableField(exist = false)
    private String MOMFILENUMBERS;


    @TableField(exist = false)
    private int tempjhxh;

    @TableField(exist = false)
    private Double jlxhtemp;
}
