package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.vo;

import lombok.Data;

/**
 * 工序模板明细vo
 *
 * @Author sym
 * @name ProcessTemplateMxVo
 * @title null.java
 * @Date 2024:12:04 12:03:57
 **/
@Data
public class ProcessTemplateMxVo {

    //模板明细
    private String ID;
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
    //排料信息表ID  ID为空时表示是新增
    private String PLXXID;
    //工时
    private String MOMWORKINGHOURS;
}
