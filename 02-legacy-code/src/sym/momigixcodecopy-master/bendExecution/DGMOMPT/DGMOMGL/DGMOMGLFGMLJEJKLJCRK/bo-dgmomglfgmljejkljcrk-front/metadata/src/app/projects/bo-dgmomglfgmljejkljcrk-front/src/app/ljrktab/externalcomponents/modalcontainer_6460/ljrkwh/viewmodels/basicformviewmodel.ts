
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer6460ljrkwhBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momManufacturersLookupPicking',
        params: {
            ckId: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            ckId: { type: 'any' }
        }
    })
    public momManufacturersLookupPicking(commandParam?: any): Observable<any> { return; }

}