package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * igix平台
 * 零件清单临时表
 */
@Data
@TableName(value = "DGMOMPTDGFGMCOMPONENTTEMP")
public class DgMomFgmComponentTemp {

    private static final long serialVersionUID = 1L;

    @TableField("DESIGNPRESSURE")
    private String DESIGNPRESSURE;

    @TableField("WORKPRESSURE")
    private String WORKPRESSURE;

    @TableField("WATERPRESSURE")
    private String WATERPRESSURE;

    private String UDA5N;


    private String COMPNAME;


    private String LEN;


    private String BLANKSIZE;


    private String UDA10;


    private String MODIFYID;


    private String MRL;


    private String UDA9;


    private String UDA8;


    private String COMPCODE;


    private String ISACTIVE;


    private String SSBJGUID;


    private String CREATEID;


    private String SUMWEIGHT;


    private String HEIGHT;


    private String ISDELETE;


    private Date CREATEDATE;


    private String UDA2N;


    private String FILEGUID;


    private String BJGUID;


    private String DE;


    private String MOMVERSION;


    private String SSBJBB;


    private String JLXH;


    private String SSBJDH;


    private String WALLTHICK;


    private String GYSL;


    private String CODE;


    private String REVISENO;


    private String DRAWING;


    private String SJBZ;


    private String UDA2;


    private String PLMGUIGE;


    private String ROUTELINE;


    private String UDA3C;


    private String THICK;


    private String WIDTH;


    private String LJLB;


    private String UDA5C;


    private String GYBZ;


    private String QTY;


    private String WL;

    private String WLID;


    private String SEQNO;


    private String DATAROLE;


    private String UDA5;


    private String UDA3N;


    private String CLBZ;


    private String DIAMETER;


    private String PID;


    private String SSLIGUID;


    private String UDA4N;


    private String DATAROLE2;


    private String UDA6;


    private String WLLBGID;

    private String UDA1C;


    private String FILEID;


    private Date VERSION;


    private Date MODIFYDATE;


    private String UDA7;


    private String T5LJDH;


    private String SSLJBB;


    private String FARM;


    private String UDA2C;



    @TableId
    private String ID;


    private String UDA3;


    private String SINGLEWEIGHT;


    private String SSLJDH;


    private String FILENO;


    private String UDA4;


    private String UDA1N;

    private String PLMNAME;


    private String UDA4C;


    private String UDA1;


    private String DATAROLE1;


    private String MOMCOUNT;


    private String ISZL;


    @TableField(exist = false)
    private int tempjhxh;

    @TableField(exist = false)
    private Double jlxhtemp;


}
