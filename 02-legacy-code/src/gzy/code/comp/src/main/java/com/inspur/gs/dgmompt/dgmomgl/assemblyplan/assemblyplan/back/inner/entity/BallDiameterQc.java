package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.LcpIgnore;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: BallBiameterQc
 * @projectName code
 * @Description TODO
 * @date 2024年12月25日 11:37
 */
@Data
public class BallDiameterQc {
    private String id;
    private String jobNumber;
    private String partsDrawingNumber;
    private String componentDrawingNumber;
    private String reportStatus = "0";
    private Integer total;
    private Integer checkedTotal = 0;
    @LcpIgnore
    private List<BdQcDetail> bdQcDetails;
}
