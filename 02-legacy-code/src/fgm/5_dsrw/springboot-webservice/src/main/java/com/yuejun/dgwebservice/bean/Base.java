package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * CAPP 接口表公有字段
 */
@Data
public class Base implements Serializable {

    @TableId("GID")
    private String GID;

    @TableField("BJGUID")
    private String BJGUID;

    @TableField("FILEGUID")
    private String FILEGUID;

    @TableField("FILEID")
    private String FILEID;

    @TableField("CODE")
    private String CODE;

    @TableField("CAPPREVISION")
    private String CAPPREVISION;

    @TableField("SSLJGUID")
    private String SSLJGUID;

    @TableField("SSLJDH")
    private String SSLJDH;

    @TableField("SSLJBB")
    private String SSLJBB;

    @TableField("SSBJGUID")
    private String SSBJGUID;

    @TableField("SSBJDH")
    private String SSBJDH;

    @TableField("SSBJBB")
    private String SSBJBB;

    @TableField("CREATE_ID")
    private String CREATE_ID;

    @TableField("CREATE_DATE")
    private Date CREATE_DATE;

    @TableField("MODIFY_ID")
    private String MODIFY_ID;

    @TableField("MODIFY_DATE")
    private Date MODIFY_DATE;
}
