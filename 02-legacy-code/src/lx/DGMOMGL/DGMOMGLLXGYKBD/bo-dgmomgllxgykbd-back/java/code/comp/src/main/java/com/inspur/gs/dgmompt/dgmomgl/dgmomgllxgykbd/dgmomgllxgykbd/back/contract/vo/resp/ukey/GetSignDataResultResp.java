package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.ukey;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.view.DocumentHashVO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * 获取待签名原文响应
 * @author pjw
 */
@Setter
@Getter
public class GetSignDataResultResp {

    /**
     * 文档哈希列表
     */
    private List<DocumentHashVO> ukeyHashList;

}
