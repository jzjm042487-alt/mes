package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Data
public class StandardSystemDetail implements Serializable {
    private String id;
    private String parentId;
    /**
     * 生产人员名称
     */
    private String hgxm;
    /**
     * 员工号
     */
    private String ygbh;
    /**
     * 钢印
     */
    private String gyh;
    /**
     * 焊工资格标准体系
     */
    private String bztx;
    /**
     * 焊接方法
     */
    private String hjff;
    /**
     * 证书编号
     */
    private String zsbh;
    /**
     * 项目代号
     */
    private String xmdh;
    /**
     * 签证日期
     */
    private String qzrq;
    /**
     * 证书有效期
     */
    private String zsyxq;
    /**
     * 授权有效期
     */
    private String sqrq;
    /**
     * 证书附件
     */
    private List<StandardSystemFile> zsfj;
    /**
     * 用户id
     */
    private String userId;
}
