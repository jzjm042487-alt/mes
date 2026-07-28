
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 查询 */
    @NgDeclaration({
        name: 'onquery',
        token: 'DGMOMGLSYMHJGL-7847487527',
        params: {
            "applymomwarehouseId": "{DATA~/data-grid-component/momWarehouseId/momWarehouseId}",
            "applymomReservoirAreaId": "{DATA~/data-grid-component/momReservoirAreaId/momReservoirAreaId}"
        }
    })
    public onquery() {  }
    /* 表格行切换 */
    @NgDeclaration({
        name: 'selectChange',
        token: 'DGMOMGLSYMHJGL-7847484652',
        params: {
            "applymomwarehouseId": "{DATA~/data-grid-component/momWarehouseId/momWarehouseId}",
            "applymomReservoirAreaId": "{DATA~/data-grid-component/momReservoirAreaId/momReservoirAreaId}"
        }
    })
    public selectChange() {  }
}