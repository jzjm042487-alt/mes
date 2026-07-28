package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: Fpis
 * @projectName code
 * @Description TODO
 * @date 2023年10月18日 18:22
 */
@Data
public class Fpis {
    /**
     * id 新增不传 编辑必传
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 制造标准ID
     */
    @Association
    @TypeConversion(dataPropertyName = "facStandardId",association = @Association(propertyName = "facStandardId"))
    private String facStandardId;
    /**
     * 制造标准名称
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "facStandardId",association = @Association(propertyName = "facStandardId_MomLevelName"))
    private String facStandardName;
    /**
     * 部件类型
     */
    @Association
    @TypeConversion(dataPropertyName = "partTypeId",association = @Association(propertyName = "partTypeId"))
    private String partTypeId;
    /**
     * 部件类型名称
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "partTypeId",association = @Association(propertyName = "partTypeId_MomPartType"))
    private String partTypeName;
    /**
     * 备注
     */
    private String remark;
    /**
     * 标准工序模板列表
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private List<FpisDetail> fpisDetail;
}
