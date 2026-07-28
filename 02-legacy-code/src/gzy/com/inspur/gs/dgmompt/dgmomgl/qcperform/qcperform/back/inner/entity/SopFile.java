package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class SopFile {
    /**
     * ID(新增不传,编辑必传)
     */
    private String id;
    /**
     * sop名称
     */
    private String sopName;
    /**
     * 文件名称
     */
    private String fileName;
    private String fileNo;
    /**
     * 附件Id
     */
    private String attachmentId;
    /**
     * 车间Id
     */
    private String workShopId;
}
