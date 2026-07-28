package com.yuejun.plm.sym.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.util.Date;

/**
 * @Author sym
 * @name ChildCommon
 * @title null.java
 * @Date 2024:08:28 11:53:20
 **/
@Data
public class ChildCommon {
    private String ID;
    private String ParentID;
    //数据状态
    private int momDataState = 0;
    //更新时间
    private Date MOMCREATEEDIT_LASTCHANGEDON = new Date();
    //创建时间
    private Date MOMCREATEEDIT_CREATEDON = new Date();
    //是否同步
    private String MomSync = "0";
}
