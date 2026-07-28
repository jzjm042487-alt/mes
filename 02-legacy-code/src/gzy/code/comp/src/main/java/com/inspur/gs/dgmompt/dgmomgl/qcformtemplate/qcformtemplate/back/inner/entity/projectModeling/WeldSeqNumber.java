package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import lombok.Data;

/**
 * @author guozy
 * @projectName code
 * @date 2023年10月19日 16:41
 */
@Data
public class WeldSeqNumber {
    /**
     * 序号
     */
    private String seqNumber;
    /**
     * 焊缝编号合集
     */
    private String weldCodes;
    /**
     * 焊缝条数
     */
    private Integer weldTotalNum;
}
