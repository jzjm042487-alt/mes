package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.vo;

import lombok.Data;

/**
 * 部件选择
 *
 * @Author sym
 * @name GHAndBjhVo
 * @title null.java
 * @Date 2024:12:02 17:29:12
 **/
@Data
public class GHAndBjhVo {

    //部件订单id
    private String ID;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTSDRAWINGNUMBER;
    //部件名称
    private String MOMPARTSDRAWINGNAME;
    //所属部件guid
    private String SSBJID;

}
