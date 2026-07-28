package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: InOutBoundEvent
 * @projectName code
 * @Description 出入库事件
 * @date 2023年11月13日 19:27
 */
@Data
public class InOutBoundEvent {
    private String id;
    /**
     * 类型
     */
    private String boundType;
    /**
     * 类型明细
     */
    private String boundTypeDetail;
}
