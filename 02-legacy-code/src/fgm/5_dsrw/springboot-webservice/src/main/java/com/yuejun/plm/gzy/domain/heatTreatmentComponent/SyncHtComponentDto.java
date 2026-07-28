package com.yuejun.plm.gzy.domain.heatTreatmentComponent;

import com.yuejun.plm.gzy.domain.Common;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author guozy
 * @title: SyncHtComponent
 * @projectName springboot-webservice
 */
@Data
public class SyncHtComponentDto extends Common {
    @NotEmpty
    @Valid
    private List<SyncHtComponent> data;

    public List<SyncHtComponent> buildSyncHtComponents() {
        data.forEach(x -> {
            x.setSsbjbb(super.getSsbjbb());
            x.setSsbjguid(super.getBjth() + "-" + x.getCardversion());
        });
        return data;
    }
}
