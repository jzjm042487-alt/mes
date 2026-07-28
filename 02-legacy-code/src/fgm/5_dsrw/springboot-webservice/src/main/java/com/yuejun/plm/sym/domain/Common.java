package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

/**
 * @Author sym
 * @name Common
 * @title null.java
 * @Date 2024:08:19 11:01:20
 **/
@Data
public class Common {

    private String ID;
    //所属部件guid
    @NotEmpty
    private String ssbjguid;
    //所属部件版本
    @NotEmpty
    private String ssbjbb;
    //部件图号
    @NotEmpty
    private String bjth;
    //更新时间
    private Date MOMCREATEEDIT_LASTCHANGEDON = new Date();
    //创建时间
    private Date MOMCREATEEDIT_CREATEDON = new Date();
    //版本
    @TableField(value = "MomVersion")
    private String version;
    @TableField(value = "Version")
    private Date MomVersion = new Date();
    private int momDataState = 0;
    //是否同步
    private String MomSync = "0";
}
