package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 部件表（主）
 *
 * @author 王杰
 * @date 2023-10-13 11:03
 */
@Data
@TableName(value = "DGMOMPTDGFGMPARTTYPE")
public class DgMomPartType {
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
     * 部件类型类别
     */
    private String MOMDATATYPE;

    /**
     * 关键字
     */
    private String MOMKEYWORDS;

    /**
     * 部件类型
     */
    private String MOMPARTTYPE;

    /**
     * 状态
     */
    private String MOMSTATE;
}
