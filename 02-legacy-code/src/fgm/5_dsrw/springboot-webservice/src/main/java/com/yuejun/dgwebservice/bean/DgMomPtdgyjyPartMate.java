package com.yuejun.dgwebservice.bean;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 部件明细表
 *
 * @author 王杰
 * @date 2023-10-13 11:05
 */
@Data
@TableName(value = "DGMOMPTDGYJYPARTMATE")
public class DgMomPtdgyjyPartMate {
    /**
     * id
     */
    private String id;

    /**
     * 版本
     */
    private Date Version;

    /**
     * 创建人
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * 创建时间
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * 更新人
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * 更新时间
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态
     */
    private String MOMDATASTATE;

    /**
     * 部件名称
     */
    private String MOMPARTNAME;

    /**
     * 上级对象主键
     */
    private String PARENTID;


}
