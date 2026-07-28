package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BatchSignReq {

    public Integer signerType;
    private String userId;
    private String enterpriseId;
    /**
     * 合同id集合
     */
    private List<Long> contractIds;
    /**
     * 是否要做意愿认证；默认false；<br />false 否 用户自己做意愿认证， <br />true 是 需要天威诚信做意愿认证 ； |
     */
    private boolean userWishes;
    /**
     *  意愿认证方式；1 验证码认证方式（默认），后续会扩展认证方式；<br />isUserWishes参数为true时必填<br />
     */
    private Integer userWishesWay;
    /**
     * 验证码编号
     */
    private String codeNumber;
    /**
     * 验证码
     */
    private String verifyCode;
    /**
     * 控件值  支持 base64:xxx 和 sealId:123
     */
    private String signControlValue;
    /**
     * 经办人签名控件值，支持 base64:xxx 和 sealId:123
     */
    private String agentStampControlValue;

    private Integer channel;
}
