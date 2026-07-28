package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
import lombok.Data;

/**
 * @author guozy
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class SopInfo {
    /**
     * ID(新增不传,编辑必传)
     */
    private String id;
    /**
     * 公布信息
     */
    private String stepInformation;
    /**
     * 标准工序ID
     */
    @Association
    private String standardProcessId;
    /**
     * 车间Id
     */
    private String workShopId;


    /**
     * sop名称
     */
    private String sopName;
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 是否可用
     */
    private String hasAvailable = "0";
    /**
     * 附件Id
     */
    private String attachmentId;

    /**
     * sop文件ID
     */
    private String sopFileId;
}
