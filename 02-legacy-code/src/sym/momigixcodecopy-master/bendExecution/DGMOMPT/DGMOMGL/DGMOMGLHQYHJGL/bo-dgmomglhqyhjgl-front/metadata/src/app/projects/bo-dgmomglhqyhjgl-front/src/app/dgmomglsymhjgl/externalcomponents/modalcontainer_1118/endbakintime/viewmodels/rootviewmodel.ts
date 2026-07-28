
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer1118endbakintimeBasicFormViewmodel } from './basicformviewmodel';

@Injectable()
export class Modalcontainer1118endbakintimeRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer1118endbakintimeBasicFormViewmodel' : 'basicFormViewmodel'
    }
    public basicFormViewmodel: Modalcontainer1118endbakintimeBasicFormViewmodel;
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
        name: 'rootviewmodelbuttonClick1',
        params: {
            endTime: '{DATA~/#{basic-form-component}/momEndBakingTime}',
            arrtime: '{DATA~/#{basic-form-component}/momReachTempTime}',
            reachTempTime: '{DATA~/#{basic-form-component}/momReachTempTime}',
            actualMaxTemp: '{DATA~/#{basic-form-component}/momActualMaxTemp}',
            actualMinTemp: '{DATA~/#{basic-form-component}/momActualMinTemp}'
        },
        paramDescriptions: {
            endTime: { type: 'any' },
            arrtime: { type: 'any' },
            reachTempTime: { type: 'any' },
            actualMaxTemp: { type: 'any' },
            actualMinTemp: { type: 'any' }
        }
    })
    public rootviewmodelbuttonClick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbuttonClick21',
        params: {
        }
    })
    public rootviewmodelbuttonClick21(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelLoad1',
        params: {
            action: '{UISTATE~/#{root-component}/action}'
        },
        paramDescriptions: {
            action: { type: 'string' }
        }
    })
    public rootviewmodelLoad1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbuttonClick22',
        params: {
        }
    })
    public rootviewmodelbuttonClick22(commandParam?: any): Observable<any> { return; }

}