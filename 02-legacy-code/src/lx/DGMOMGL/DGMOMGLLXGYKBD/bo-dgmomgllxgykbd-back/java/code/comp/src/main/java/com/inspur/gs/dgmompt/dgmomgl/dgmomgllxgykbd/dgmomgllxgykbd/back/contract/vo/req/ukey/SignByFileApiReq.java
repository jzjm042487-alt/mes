package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.signByFile.SignSignerApiVO;
import lombok.Data;

/**
 * @author pjw
 */
@Data
public class SignByFileApiReq {

    /**
     * 合同id
     */
    private Long contractId;

    /**
     * 合同签署人
     */
    private SignSignerApiVO signer;

}
