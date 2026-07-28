package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskDto {

    /**
     * 数据ID
     */
    private String id;
    private String processSeqNumber;
    /**
     * 焊缝ID
     */
    private String weldId;
    /**
     * 焊缝明细ID
     */
    private String weldDetailId;
    /**
     * 探伤节点
     */
    private String flawNode;
    /**
     * 探伤方式
     */
    private String flawType;

    /**
     * 母材ID(零件清单)
     */
    private String baseMetalId;

    /**
     * 子材ID(零件清单)
     */
    private String sonMetalId;
    /**
     * 母材材质
     */
    private String baseMetal;
    /**
     * 母材外径
     */
    private String baseMetalDiameter;
    /**
     * 母材壁厚
     */
    private String baseMetalThickness;
    /**
     * 子材材质
     */
    private String sonMetal;
    /**
     * 子材外径
     */
    private String sonMetalDiameter;
    /**
     * 子材壁厚
     */
    private String sonMetalThickness;
    /**
     * 坡口形式
     */
    private String groove;
    /**
     * 焊接方法
     */
    private String weldingMethod;
    /**
     * 焊缝类型名称
     */
    private String weldTypeName;
    /**
     * 焊缝类型ID
     */
    private String weldTypeId;
    /**
     * 焊接工序ID
     */
    private String weldProcessId;
    /**
     * 焊接工序名称
     */
    private String weldProcessName;
    /**
     * 焊缝编号
     */
    private String weldCode;
    /**
     * 焊缝编号合集
     */
    private String weldCodes;
    /**
     * 焊缝条数
     */
    private Integer weldTotalNum;
    /**
     * 1：已同步;2：未同步;3：待删除
     */
    private Integer dataStatus;
    /**
     * 排序号
     */
    private Integer sortNo;
    /**
     * 坡口简图ID
     */
    private String groovePicId;
    /**
     * 焊缝简图ID
     */
    private String weldPicId;
    /**
     * 零件图号
     */
    private String pDrawingNumber;
    /**
     * 查询动态列：
     */
    private List<ProceduresProportion> proceduresProportions;
    /**
     * 提交动态列：
     */
    private List<DynamicColumnFlawData> flawDatas;
}
