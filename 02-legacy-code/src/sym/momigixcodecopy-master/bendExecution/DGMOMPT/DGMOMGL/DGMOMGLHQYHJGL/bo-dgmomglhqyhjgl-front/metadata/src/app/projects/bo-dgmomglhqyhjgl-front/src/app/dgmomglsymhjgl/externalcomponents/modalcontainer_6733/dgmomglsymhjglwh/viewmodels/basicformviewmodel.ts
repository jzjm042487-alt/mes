
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer6733dgmomglsymhjglwhBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking',
        params: {
            id: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            id: { type: 'any' }
        }
    })
    public momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging',
        params: {
            value: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        }
    })
    public momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging(commandParam?: any): Observable<any> { return; }

}