package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.view.DocumentHashVO;
import lombok.Data;

import java.util.List;

/**
 * @author pjw
 */
@Data
public class BuildApiReq {

    /**
     * 合同id
     */
    private Long contractId;

    /**
     * 签署人id
     */
    private Long signerId;


    /**
     * ukey hash
     */
    private List<DocumentHashVO> ukeyHashList;

}
