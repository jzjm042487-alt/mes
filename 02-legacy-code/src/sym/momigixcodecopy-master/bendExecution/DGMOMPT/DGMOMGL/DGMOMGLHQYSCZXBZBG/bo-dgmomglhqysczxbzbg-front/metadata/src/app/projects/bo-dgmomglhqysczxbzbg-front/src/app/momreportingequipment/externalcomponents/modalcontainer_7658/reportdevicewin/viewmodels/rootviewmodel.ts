
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer7658reportdevicewinBasicFormViewmodel } from './basicformviewmodel';

@Injectable()
export class Modalcontainer7658reportdevicewinRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer7658reportdevicewinBasicFormViewmodel' : 'basicFormViewmodel'
    }
    public basicFormViewmodel: Modalcontainer7658reportdevicewinBasicFormViewmodel;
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
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"cancelChanges":true}',
            modalId: 'modalcontainer_7725',
            params: '{"action":"buttonClick","id":"{DATA~/#{basic-form-component}/id}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'buttonClick',
        params: {
            action: ''
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public buttonClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbuttonClick1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelbuttonClick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'buttonClick2',
        params: {
            momCompletedQuantNo: '',
            reportingEquipment: '',
            dispatchOrderId_qty: '',
            finishedNum: ''
        },
        paramDescriptions: {
            momCompletedQuantNo: { type: 'any' },
            reportingEquipment: { type: 'any' },
            dispatchOrderId_qty: { type: 'any' },
            finishedNum: { type: 'any' }
        }
    })
    public buttonClick2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelbuttonClick21',
        params: {
            momCompletedQuantNo: '{DATA~/#{basic-form-component}/momCompletedQuantNo}',
            reportingEquipment: '{DATA~/#{basic-form-component}/reportingEquipment}',
            dispatchOrderId_qty: '{DATA~/#{basic-form-component}/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_qty}',
            finishedNum: '{DATA~/#{basic-form-component}/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_finishedNum}'
        },
        paramDescriptions: {
            momCompletedQuantNo: { type: 'any' },
            reportingEquipment: { type: 'any' },
            dispatchOrderId_qty: { type: 'any' },
            finishedNum: { type: 'any' }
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