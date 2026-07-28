package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.addSignerByFile.ControlApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.addSignerByFile.CrossControlApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.addSignerByFile.KeywordControlApiVO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract.addSignerByFile.XYControlApiVO;
import lombok.Data;

import java.util.List;

/**
 * 添加签署人请求参数
 * @author pjw
 */
@Data
public class AddSignerReq {

    /**
     * 结算审批主表ID
     */
    private String approveId;

    /**
     * 签署人坐标轴控件信息列表
     */
    private List<SignerControl> signers;

    /**
     * 签署人控件信息
     */
    @Data
    public static class SignerControl {
        /**
         * 签署人用户ID
         */
        private String userId;

        /**
         * 企业ID
         */
        private String enterpriseId;

        /**
         * 签署顺序
         */
        private Integer sequence;

        /**
         * 签署类型（1-个人 2-企业）
         */
        private Integer signerType;

        /**
         * 坐标轴控件列表
         */
        private List<XYControlApiVO> xyControls;

        /**
         * 关键字控件列表
         */
        private List<KeywordControlApiVO> keywordControls;

        /**
         * 骑缝章控件列表
         */
        private List<CrossControlApiVO> crossControls;
    }
}