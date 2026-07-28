package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: AssemblyProcess
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssemblyXbk {
    /**
     * 线边库Ids
     */
    private String xbkIds;
    /**
     * 物料消耗ID
     */
    private String assemblyComponentId;
    /**
     * 二维码
     */
    private String qrCode;
    /**
     * 物料ID
     */
    private String componentGid;
}
