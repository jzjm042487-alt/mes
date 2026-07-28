
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer4053ljpdrwwhBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momEmployeeMomEmployeeNameBeforeShow',
        params: {
            ckId: '{DATA~/#{root-component}/momWarehouseId/momWarehouseId}',
            kqId: '{DATA~/#{root-component}/momReservoirArea/momReservoirArea}'
        }
    })
    public momEmployeeMomEmployeeNameBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow',
        params: {
            ckId: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            ckId: { type: 'any' }
        }
    })
    public momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow',
        params: {
            ckId: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}',
            kqId: '{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}'
        },
        paramDescriptions: {
            ckId: { type: 'any' },
            kqId: { type: 'any' }
        }
    })
    public momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momPartIdBeforeShow',
        params: {
            ckId: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}',
            kqId: '{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}',
            hwId: '{DATA~/#{basic-form-component}/momGoodsAllocation/momGoodsAllocation}'
        },
        paramDescriptions: {
            ckId: { type: 'any' },
            kqId: { type: 'any' },
            hwId: { type: 'any' }
        }
    })
    public momPartIdBeforeShow(commandParam?: any): Observable<any> { return; }

}