package com.yuejun.dgwebservice.bean;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author guozy
 * @title: Base
 * @projectName springboot-webservice
 * @Description 公有属性
 * @date 2022年07月18日 15:01
 */
@Data
public class BaseP implements Serializable {


    private String ID;
    /**
     * 部件GUID
     */
    private String BJGUID;
    /**
     * CAPP工艺文件GUID
     */
    private String FILEGUID;
    /**
     * CAPP工艺文件ID
     */
    private String FILEID;
    /**
     * CAPP工艺文件代号
     */
    private String CODE;
    /**
     * CAPP工艺文件版本
     */
    private String CAPPREVISION;
    /**
     * 所属零件GUID
     */
    private String SSLJGUID;
    /**
     * 所属零件代号
     */
    private String SSLJDH;
    /**
     * 所属零件版本
     */
    private String SSLJBB;
    /**
     * 所属部件GUID
     */
    private String SSBJGUID;
    /**
     * 所属部件代号
     */
    private String SSBJDH;
    /**
     * 所属部件版本
     */
    private String SSBJBB;
    /**
     * 创建人
     */
    private String CREATEUSER;
    /**
     * 创建时间
     */
    private Date CREATETIME;
    /**
     * 修改人
     */
    private String MODIFYUSER;
    /**
     * 修改时间
     */
    private Date MODIFYDATE;
    /**
     * 数据状态
     */
    private Integer STATUS;


}










































































































































