
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class BasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'basicformviewmodelnewaddtime1',
        params: {
        }
    })
    public basicformviewmodelnewaddtime1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momTeamGroupMomTeamGroupMomTeamNameLookupPicking',
        params: {
        }
    })
    public momTeamGroupMomTeamGroupMomTeamNameLookupPicking(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momTemplateIdMomTemplateIdMomTemplateNameBeforeShow',
        params: {
            storid: '{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}'
        },
        paramDescriptions: {
            storid: { type: 'any' }
        }
    })
    public momTemplateIdMomTemplateIdMomTemplateNameBeforeShow(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged',
        params: {
            storid: '{DATA~/#{basic-form-component}/momWareHouse/momWareHouse}',
            templatenameid: '{DATA~/#{basic-form-component}/momTemplateId/momTemplateId}',
            mainid: '{DATA~/#{root-component}/id}'
        },
        paramDescriptions: {
            storid: { type: 'any' },
            templatenameid: { type: 'any' },
            mainid: { type: 'any' }
        }
    })
    public momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged',
        params: {
        }
    })
    public momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momWareHouseMomWareHouseMomWarehouseNameBeforeShow',
        params: {
            loaduserid: '{DATA~/#{basic-form-component}/momEmployeeID/momEmployeeID}'
        },
        paramDescriptions: {
            loaduserid: { type: 'any' }
        }
    })
    public momWareHouseMomWareHouseMomWarehouseNameBeforeShow(commandParam?: any): Observable<any> { return; }

}