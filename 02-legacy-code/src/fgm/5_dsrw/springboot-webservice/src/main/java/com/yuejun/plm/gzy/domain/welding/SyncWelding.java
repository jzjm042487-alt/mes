package com.yuejun.plm.gzy.domain.welding;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.validation.Valid;
import java.util.List;

/**
 * @author guozy
 * @title: SyncWelding
 * @projectName springboot-webservice
 * @Description TODO
 */
@Data
@TableName(value = "DGMOMPTSYNCWELDING")
public class SyncWelding {
    @TableField(value = "ID")
    //@NotEmpty
    private String idoftheprimarytable;

    /**
     * 一体化版本
     */
    //@NotEmpty
    private String version;

    /**
     * 区分不同的业务类型
     */
    //@NotEmpty
    private String objecttype;
    /**
     * 零件图号
     */
    //@NotEmpty
    private String ljqdth;

    /**
     * 部件名称
     */
    //@NotEmpty
    private String partname;
    /**
     * 所属部件
     */
    //@NotEmpty
    private String bepart;

    /**
     * 所属部件GUID
     */
    private String ssbjguid;
    /**
     * 所属部件版本
     */
    private String ssbjbb;

    /**
     * 所属部件图号
     */
    @TableField(exist = false)
    private String bjth;


    /**
     * 单焊缝明细
      */
    @TableField(exist = false)
    //@NotEmpty
    @Valid
    private List<SyncWeldingDetail> hfmxb;
}
