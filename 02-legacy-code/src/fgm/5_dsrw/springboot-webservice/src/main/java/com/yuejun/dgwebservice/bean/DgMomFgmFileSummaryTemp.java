package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;


/**
 * @author fgm
 * @create 2023-06-09 16:24
 * 工艺文件汇总临时表
 */
@Data
@TableName(value = "DGMOMPTDGFGMFILESUMMARYTEMP")
public class DgMomFgmFileSummaryTemp {

    private static final long serialVersionUID = 1L;



    @TableField("FILEREVISE")
    private String FILEREVISE;



    @TableField("VERSION")
    private Date VERSION;



    @TableField("UDA7")
    private String UDA7;



    @TableField("REVISENUMBER")
    private String REVISENUMBER;



    @TableField("PIECENUMBER")
    private String PIECENUMBER;



    @TableField("UDA9")
    private String UDA9;



    @TableField("MOMVERSION")
    private String MOMVERSION;



    @TableField("UDA3C")
    private String UDA3C;



    @TableField("UDA5C")
    private String UDA5C;



    @TableField("UDA2C")
    private String UDA2C;



    @TableField("CAPPREVISION")
    private String CAPPREVISION;



    @TableField("SSLJBB")
    private String SSLJBB;



    @TableField("SPAREDRAWINGNUMBER")
    private String SPAREDRAWINGNUMBER;



    @TableField("UDA4C")
    private String UDA4C;



    @TableField("BJGUID")
    private String BJGUID;



    @TableField("UDA5")
    private String UDA5;



    @TableField("SSBJDH")
    private String SSBJDH;



    @TableField("UDA3")
    private String UDA3;



    @TableField("MODIFYDATE")
    private Date MODIFYDATE;



    @TableField("SSBJGUID")
    private String SSBJGUID;



    @TableField("UDA4N")
    private String UDA4N;



    @TableField("UDA2")
    private String UDA2;



    @TableField("UDA1C")
    private String UDA1C;



    @TableField("SSLJGUID")
    private String SSLJGUID;



    @TableField("CREATEDATE")
    private Date CREATEDATE;



    @TableField("UDA1")
    private String UDA1;



    @TableField("SUMMARYFILENAME")
    private String SUMMARYFILENAME;



    @TableField("UDA4")
    private String UDA4;



    @TableField("FILEVERSIONNUMBER")
    private String FILEVERSIONNUMBER;



    @TableField("CREATEID")
    private String CREATEID;



    @TableField("SERIALNUMBER")
    private String SERIALNUMBER;



    @TableField("FILETYPE")
    private String FILETYPE;



    @TableField("SSBJBB")
    private String SSBJBB;



    @TableField("FARM")
    private String FARM;



    @TableField("SSLJDH")
    private String SSLJDH;



    @TableField("FILENAME")
    private String FILENAME;



    @TableField("CODE")
    private String CODE;



    @TableField("UDA8")
    private String UDA8;



    @TableId
    @TableField("ID")

    private String ID;



    @TableField("FILEGUID")
    private String FILEGUID;



    @TableField("UDA6")
    private String UDA6;



    @TableField("FILEID")
    private String FILEID;



    @TableField("UDA5N")
    private String UDA5N;



    @TableField("PAGENUMBER")
    private String PAGENUMBER;



    @TableField("UDA10")
    private String UDA10;



    @TableField("PARTDRAWINGNUMBER")
    private String PARTDRAWINGNUMBER;



    @TableField("UDA1N")
    private String UDA1N;



    @TableField("UDA2N")
    private String UDA2N;



    @TableField("MODIFYID")
    private String MODIFYID;



    @TableField("UDA3N")
    private String UDA3N;

    @TableField("ISACTIVE")
    private String ISACTIVE;

    @TableField("ISDELETE")
    private String ISDELETE;


    @TableField("ISZL")
    private Integer ISZL;



}
