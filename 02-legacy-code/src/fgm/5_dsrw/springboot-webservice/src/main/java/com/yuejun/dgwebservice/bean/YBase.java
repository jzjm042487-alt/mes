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
public class YBase implements Serializable {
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

    /**
     * 公司信息ID
     */
    private String COMPID;

    /**
     * 所属工厂
     */
    private String FACTORY;
}
