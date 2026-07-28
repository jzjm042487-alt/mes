package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.vo;

import lombok.Data;

/**
 * @Author sym
 * @name SelectProcessInfoByPfMxIdVo
 * @title null.java
 * @Date 2024:12:13 16:19:10
 **/

@Data
public class SelectProcessInfoByPfMxIdVo {

    //模板明细ID
    private String MBMXID;
    //模板ID
    private String MBID;
    //模板名称
    private String MOMPROCESSTEMPLATENAME;
    //工序编码
    private String MOMPROCESSCODE;
    //工序名称
    private String MOMPROCESSNAME;
    //控制点
    private String MOMQUALITYPOINT;
    //工序内容
    private String MOMPROCESSCONTENT;
    //工种
    private String MOMTYPEWORKNAME;
    //排料工序信息ID
    private String PLXXID;
    //合计工时
    private String MOMWORKINGHOURS;
}
