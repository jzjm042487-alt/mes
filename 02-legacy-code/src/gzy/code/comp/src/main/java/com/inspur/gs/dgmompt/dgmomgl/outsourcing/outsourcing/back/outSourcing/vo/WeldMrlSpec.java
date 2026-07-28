package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class WeldMrlSpec {
    /**
     * 材质
     */
    private String mrl;
    /**
     * 图号
     */
    private String drawing;
    /**
     * 材质
     */
    private String spec;
    /**
     * 序号
     */
    private String seqNo;
    private String diameter;
    private String thick;
}
