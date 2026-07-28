
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodel extends ViewModel {
    public bindingPath = '/dgmomglsympdmxs';
    public dom = {};
    @NgCommand({
        name: 'momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking',
        params: {
            momWareHouseId: '{DATA~/#{basic-form-component}/momWareHouseId/momWareHouseId}',
            MomDesignatedPeopleId: '{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}'
        },
        paramDescriptions: {
            momWareHouseId: { type: 'any' },
            MomDesignatedPeopleId: { type: 'any' }
        }
    })
    public momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking(commandParam?: any): Observable<any> { return; }

}