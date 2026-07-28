
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer4053ljpdrwwhBasicFormViewmodel } from './basicformviewmodel';

@Injectable()
export class Modalcontainer4053ljpdrwwhRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer4053ljpdrwwhBasicFormViewmodel' : 'basicFormViewmodel'
    }
    public basicFormViewmodel: Modalcontainer4053ljpdrwwhBasicFormViewmodel;
    @NgCommand({
        name: 'Load1',
        params: {
            action: '{UISTATE~/#{root-component}/action}'
        },
        paramDescriptions: {
            action: { type: 'string' }
        }
    })
    public Load1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndAdd1',
        params: {
            transitionAction: 'Create'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public LoadAndAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndView1',
        params: {
            id: '{UISTATE~/#{root-component}/id}',
            transitionAction: 'Cancel',
            transitionActionParamName: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            transitionAction: { type: 'string' },
            transitionActionParamName: { type: 'string' }
        }
    })
    public LoadAndView1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndEdit1',
        params: {
            id: '{UISTATE~/#{root-component}/id}',
            transitionAction: 'Edit',
            transitionActionParamName: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            transitionAction: { type: 'string' },
            transitionActionParamName: { type: 'string' }
        }
    })
    public LoadAndEdit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Add1',
        params: {
            transitionAction: 'Create'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public Add1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Edit1',
        params: {
            transitionAction: 'Edit'
        },
        paramDescriptions: {
            transitionAction: { type: '' }
        }
    })
    public Edit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Save1',
        params: {
            transitionAction: 'Cancel',
            successMsg: ''
        },
        paramDescriptions: {
            transitionAction: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public Save1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Cancel1',
        params: {
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public Cancel1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangeItem1',
        params: {
            id: '{DATA~/#{root-component}/id}',
            type: 'prev',
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            id: { type: 'string' },
            type: { type: 'string' },
            transitionAction: { type: 'string' }
        }
    })
    public ChangeItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangeItem2',
        params: {
            id: '{DATA~/#{root-component}/id}',
            type: 'next',
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            id: { type: 'string' },
            type: { type: 'string' },
            transitionAction: { type: 'string' }
        }
    })
    public ChangeItem2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'buttonClick',
        params: {
            pdCode: '',
            ckId: '',
            kqId: '',
            hwId: '',
            partId: '',
            ryId: '',
            mainId: ''
        },
        paramDescriptions: {
            pdCode: { type: 'any' },
            ckId: { type: 'any' },
            kqId: { type: 'any' },
            hwId: { type: 'any' },
            partId: { type: 'any' },
            ryId: { type: 'any' },
            mainId: { type: 'any' }
        }
    })
    public buttonClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbuttonClick1',
        params: {
            pdCode: '{DATA~/#{basic-form-component}/momCode}',
            ckId: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}',
            kqId: '{DATA~/#{basic-form-component}/momReservoirArea/momReservoirArea}',
            hwId: '{DATA~/#{basic-form-component}/momGoodsAllocation/momGoodsAllocation}',
            partId: '{DATA~/#{root-component}/momPartId}',
            ryId: '{DATA~/#{basic-form-component}/momEmployee/momEmployee}',
            mainId: '{DATA~/#{basic-form-component}/id}'
        },
        paramDescriptions: {
            pdCode: { type: 'any' },
            ckId: { type: 'any' },
            kqId: { type: 'any' },
            hwId: { type: 'any' },
            partId: { type: 'any' },
            ryId: { type: 'any' },
            mainId: { type: 'any' }
        }
    })
    public rootviewmodelbuttonClick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

}