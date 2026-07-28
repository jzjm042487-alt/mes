
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击查询刷新 */
    @NgDeclaration({
        name: 'search',
        token: 'DGMOMGLSYMKCMX-579124358',
        params: {
            "momWarehouseId": "{UISTATE~/#{root-component}/momWarehouseId}",
            "momReservoirAreaId": "{UISTATE~/#{root-component}/momReservoirAreaId}"
        }
    })
    public search() {  }
}