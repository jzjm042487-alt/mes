package com.yuejun.springboot.lj.completiondataconfirmation.vo;

import com.yuejun.springboot.lj.completiondataconfirmation.entity.CompletionDataConfirmationDetail;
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
