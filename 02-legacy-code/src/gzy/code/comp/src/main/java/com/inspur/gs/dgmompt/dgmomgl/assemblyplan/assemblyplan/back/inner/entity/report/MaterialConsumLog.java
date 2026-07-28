package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: AssemblyProcess
 * @projectName code
 * @Description 在制品物料消耗记录
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaterialConsumLog {
    /**
     * ID
     */
    private String id;
    private String xbkId;
    private String dispatchOrderId;
    private String dispatchOrderDetailId;
    private Integer consumNum;
    private String remark;

}
