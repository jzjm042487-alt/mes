package com.yuejun.plm.gzy.domain.wiStructured;

import com.yuejun.plm.gzy.domain.Common;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author guozy
 * @title: SyncWeldProcedure
 * @projectName springboot-webservice
 */
@Data
public class SyncWeldProcedureDto extends Common {
    @NotEmpty
    @Valid
    private List<SyncWeldProcedure> data;
    public List<SyncWeldProcedure> buildSyncWeldProcedures(){
        data.forEach(x->{
            x.setSsbjbb(super.getSsbjbb());
            x.setSsbjguid(super.getBjth() + "-" + x.getSsbjbb());
            List<SyncWeldProcedureSub> rclmx = x.getRclmx();
            rclmx.forEach(ps->{
                ps.setParentid(x.getId());
            });
        });
        return data;
    }
}
