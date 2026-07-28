package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.vo;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.entity.CompletionDataConfirmationDetail;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/24$
 * @see
 */
@Data
public class CompletionDataConfirmationVo {
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartDrawNo;

    private List<CompletionDataConfirmationDetail> details;
}
