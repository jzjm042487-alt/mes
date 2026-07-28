package com.yuejun.springboot.lj.delegationIssuance.vo;

import com.yuejun.springboot.lj.delegationIssuance.entity.DelegationIssuanceDetail;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/14$
 * @see
 */
@Data
public class DelegationIssuanceVo {
    private List<DelegationIssuanceDetail> list;
}
