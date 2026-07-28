package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 项次
 * @author guozy
 * @title: QcItemGroup
 * @projectName code
 * @date 2023年10月04日 11:29
 */
@Data
public class QcItem {
    /**
     * id
     */
    private String id;
    /**
     * 项次名称
     */
    private String name;
    /**
     * 项次执行类型(1:检查,2:探伤,3:生产,4:缺陷,5:评片)
     */
    private String performType;
    /**
     * 项次分组名称
     */
    private String groupName;
    /**
     * 项次分组ID
     */
    @Association
    @TypeConversion(association = @Association(propertyName = "groupId"))
    private String groupId;
    /**
     * 部件类型名称
     */
    private String partTypeName;
    /**
     * 部件类型ID
     */
    private String partTypeId;
    /**
     * 项次qc类型(1:定性,2:定量,3:自定义)
     */
    private String qcType;
    /**
     * 项次控件类型(1:字符串输入框,2:数字输入框,3:单选框,4:多选框,5:文件上传)
     */
    private String moduleType;
    /**
     * 技术文件
     */
    private String technicalFile;
    /**
     * 备注
     */
    @TypeConversion(ignore = true)
    private String remark;
    /**
     * 项次值(多个用英文逗号隔开)
     */
    private String itemValue;
    /**
     * 小数位精度
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer precisionNum;

}
