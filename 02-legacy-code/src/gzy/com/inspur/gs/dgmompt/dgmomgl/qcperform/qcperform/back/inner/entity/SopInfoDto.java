package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2023年10月27日 23:48
 */
@Data
public class SopInfoDto {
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
     * sop文件ID
     */
    private List<String> sopFileIds;
}
