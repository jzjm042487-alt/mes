package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/18$
 * @see
 */
@Data
public class DelegationIssuanceDetail {
   /**
    * id
    */
   @ExcelIgnore
   private String id;
   /**
    * 工号
    */
   @ExcelProperty(value = "工号", index = 0)
   @ColumnWidth(20)
   private String jobNumber;
   /**
    * 部件图号
    */
   @ExcelProperty(value = "部件图号", index = 1)
   private String partDrawingNumber;
   /**
    * 部件名称
    */
   @ExcelProperty(value = "部件名称", index = 2)
   private String partDrawingName;
   /**
    * 流程号
    */
   @ExcelProperty(value = "流程号", index = 3)
   private String assemblyBatchNo;
   /**
    * 焊缝类型
    */
   @ExcelProperty(value = "焊缝类型", index = 4)
   private String weldTypeName;
   /**
    * 零件图号
    */
   @ExcelProperty(value = "零件图号", index = 5)
   private String pDrawingNumber;
   /**
    * 零件名称
    */
   @ExcelProperty(value = "零件名称", index = 6)
   private String pDrawingName;
   /**
    * 母材材质
    */
   @ExcelProperty(value = "母材材质", index = 7)
   private String baseMetal;
   /**
    * 母材外径
    */
   @ExcelProperty(value = "母材外径", index = 8)
   private String baseMetalDiameter;
   /**
    * 母材壁厚
    */
   @ExcelProperty(value = "母材壁厚", index = 9)
   private String baseMetalThickness;
   /**
    * 子材零件图号
    */
   @ExcelProperty(value = "子材零件图号", index = 10)
   private String sDrawingLNumber;
   /**
    * 子材零件名称
    */
   @ExcelProperty(value = "子材零件名称", index = 11)
   private String sDrawingName;
   /**
    * 子材材质
    */
   @ExcelProperty(value = "子材材质", index = 12)
   private String sonMetal;
   /**
    * 子材外径
    */
   @ExcelProperty(value = "子材外径", index = 13)
   private String sonMetalDiameter;
   /**
    * 子材壁厚
    */
   @ExcelProperty(value = "子材壁厚", index = 14)
   private String sonMetalThickness;
   /**
    * 焊缝编码
    */
   @ExcelProperty(value = "焊缝编码", index = 15)
   private String weldCode;
   /**
    * 焊接方法
    */
   @ExcelProperty(value = "焊接方法", index = 16)
   private String weldingMethod;
   /**
    * 焊缝数量
    */
   @ExcelProperty(value = "焊缝数量", index = 17)
   private BigDecimal weldTotalNum;
   /**
    * 完工状态
    */
   @ExcelIgnore
   private String taskStatus;
   /**
    * 是否合格
    */
   @ExcelIgnore
   private String qualified;
   /**
    * 焊接方法
    */
   @ExcelProperty(value = "焊接方法", index = 18)
   private BigDecimal samplingProportion;
   /**
    * 探伤方式
    */
   @ExcelProperty(value = "探伤方式", index = 19)
   private String flawType;
   /**
    * 探伤节点
    */
   @ExcelProperty(value = "探伤节点", index = 20)
   private String flawNode;
   /**
    * 类型
    */
   @ExcelIgnore
   private String qcTaskType;
   /**
    * 是否下发
    */
   @ExcelIgnore
   private String delegateIssue;
   /**
    * 标准
    */
   @ExcelProperty(value = "标准", index = 21)
   private String momLLevelCode;
   /**
    *  坡口名称
    */
   @ExcelProperty(value = "坡口名称", index = 22)
   private String momDiagramName;
   /**
    *  简图名称
    */
   @ExcelProperty(value = "简图名称", index = 23)
   private String momDiagramNameC;
   /**
    *  车间短名
    */
   @ExcelIgnore
   private String momFactoryShortName;
   /**
    *  创建时间
    */
   @ExcelIgnore
   private String createTime;
   /**
    * 总数
    */
   @ExcelIgnore
   private BigDecimal total;
}
