package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class WeldPipeRepair {
    /**
     * 首次探伤人
     */
    private String firstUser;
    /**
     * 末次探伤人
     */
    private String lastUser;
    /**
     * 首次探伤时间
     */
    private Date firstDate;
    /**
     * 末次探伤时间
     */
    private Date lastDate;

}
