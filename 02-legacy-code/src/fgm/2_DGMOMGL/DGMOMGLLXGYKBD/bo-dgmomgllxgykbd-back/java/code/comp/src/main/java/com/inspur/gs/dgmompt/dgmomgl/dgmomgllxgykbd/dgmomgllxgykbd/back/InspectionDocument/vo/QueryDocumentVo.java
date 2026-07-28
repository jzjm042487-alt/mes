package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.vo;

import lombok.Data;

@Data
public class QueryDocumentVo {
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    private String ids;
    /**
     * 检验编号
     */
    private String mominspectionnumber;
    /**
     *  文件名称
     */
    private String momfilename;
    /**
     * 文件类型
     */
    private String momtype;
}
