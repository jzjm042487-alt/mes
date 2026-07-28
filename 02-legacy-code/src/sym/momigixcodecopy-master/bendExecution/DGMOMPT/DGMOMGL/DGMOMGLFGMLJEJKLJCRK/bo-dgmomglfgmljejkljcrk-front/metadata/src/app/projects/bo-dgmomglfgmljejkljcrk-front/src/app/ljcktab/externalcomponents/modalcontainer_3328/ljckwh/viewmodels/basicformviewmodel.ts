
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer3328ljckwhBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momWarehouseIdMomWarehouseIdMomWarehouseNameClear',
        params: {
        }
    })
    public momWarehouseIdMomWarehouseIdMomWarehouseNameClear(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momProductionPlanMomProductionPlanmomJobNumberBeforeShow',
        params: {
            momstoreidck: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            momstoreidck: { type: 'any' }
        }
    })
    public momProductionPlanMomProductionPlanmomJobNumberBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1',
        params: {
        }
    })
    public basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow1',
        params: {
            momstoreidck: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            momstoreidck: { type: 'any' }
        }
    })
    public basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow2',
        params: {
            momstoreidck: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}'
        },
        paramDescriptions: {
            momstoreidck: { type: 'any' }
        }
    })
    public basicformviewmodelmomProductionPlanMomProductionPlanmomJobNumberBeforeShow2(commandParam?: any): Observable<any> { return; }

}