
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer7725reportdeviceconBasicFormViewmodel } from './basicformviewmodel';

@Injectable()
export class Modalcontainer7725reportdeviceconRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer7725reportdeviceconBasicFormViewmodel' : 'basicFormViewmodel'
    }
    public basicFormViewmodel: Modalcontainer7725reportdeviceconBasicFormViewmodel;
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
            action: 'Edit',
            transitionActionParamName: '',
            id: '{UISTATE~/#{root-component}/id}'
        },
        paramDescriptions: {
            action: { type: 'any' },
            transitionActionParamName: { type: 'any' },
            id: { type: 'any' }
        }
    })
    public buttonClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'buttonClick2',
        params: {
            uuid: '{DATA~/#{basic-form-component}/uuid}',
            MomBinBarCode: '{DATA~/#{basic-form-component}/momBinBarCode}',
            MomCompletedQuantNo: '{DATA~/#{basic-form-component}/momCompletedQuantNo}'
        },
        paramDescriptions: {
            uuid: { type: 'any' },
            MomBinBarCode: { type: 'any' },
            MomCompletedQuantNo: { type: 'any' }
        }
    })
    public buttonClick2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbuttonClick1',
        params: {
            action: '',
            transitionActionParamName: '',
            id: ''
        },
        paramDescriptions: {
            action: { type: 'any' },
            transitionActionParamName: { type: 'any' },
            id: { type: 'any' }
        }
    })
    public rootviewmodelbuttonClick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbuttonClick21',
        params: {
            uuid: '{DATA~/#{basic-form-component}/id}',
            MomBinBarCode: '{DATA~/#{basic-form-component}/momBinBarCode}',
            MomCompletedQuantNo: '{DATA~/#{basic-form-component}/momCompletedQuantNo}'
        },
        paramDescriptions: {
            uuid: { type: 'any' },
            MomBinBarCode: { type: 'any' },
            MomCompletedQuantNo: { type: 'any' }
        }
    })
    public rootviewmodelbuttonClick21(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

}