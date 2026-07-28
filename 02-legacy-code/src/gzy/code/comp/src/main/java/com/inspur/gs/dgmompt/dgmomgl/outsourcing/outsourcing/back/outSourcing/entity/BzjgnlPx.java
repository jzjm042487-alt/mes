package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.*;
import lombok.Data;

/**
 * @author guozy
 * @title: UpGradedVersionLog
 * @projectName code
 * @Description TODO
 * @date 2025年04月03日 10:28
 */
@Data
public class BzjgnlPx {

    private String id;
    /**
     * 工序ID(去掉不传)
     */
    @TypeConversion(upsert = @Upsert(association = @Association(associationBe = true)))
    private String gxId;
    /**
     * 工序编码
     */
    private String processNo;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 班组加工能力三级工序id
     */
    private String bzjgnlpzId;
}
