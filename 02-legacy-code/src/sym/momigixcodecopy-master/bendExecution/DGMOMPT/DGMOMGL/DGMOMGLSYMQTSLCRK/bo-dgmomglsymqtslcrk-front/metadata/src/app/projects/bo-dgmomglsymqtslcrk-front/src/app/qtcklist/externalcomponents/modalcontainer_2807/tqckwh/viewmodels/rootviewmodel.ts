
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer2807tqckwhBasicFormViewmodel } from './basicformviewmodel';

import { Modalcontainer2807tqckwhLjslcrkmxComponentViewmodel } from './ljslcrkmxcomponentviewmodel';

@Injectable()
export class Modalcontainer2807tqckwhRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer2807tqckwhBasicFormViewmodel' : 'basicFormViewmodel',
        'Modalcontainer2807tqckwhLjslcrkmxComponentViewmodel' : 'ljslcrkmxComponentViewmodel'
    }
    public basicFormViewmodel: Modalcontainer2807tqckwhBasicFormViewmodel;
    public ljslcrkmxComponentViewmodel: Modalcontainer2807tqckwhLjslcrkmxComponentViewmodel;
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
        name: 'rootviewmodeltabToolbarItemClick1',
        params: {
        }
    })
    public rootviewmodeltabToolbarItemClick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltableAdd1',
        params: {
        }
    })
    public rootviewmodeltableAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmysave1',
        params: {
            mainid: '{DATA~/#{basic-form-component}/id}',
            ckid: '{DATA~/#{basic-form-component}/momWarehouse/momWarehouse}',
            ckName: '{DATA~/#{basic-form-component}/momWarehouse/momWarehouse_MomWarehouseName}',
            momApplicant: '{DATA~/#{basic-form-component}/momApplicant}',
            bzId: '{DATA~/#{basic-form-component}/momAssignmentGroup}',
            notes: '{DATA~/#{basic-form-component}/momNotes}',
            djsj: '{DATA~/#{basic-form-component}/momDocumentTime}',
            djlx: '{DATA~/#{basic-form-component}/momDocumentType}'
        },
        paramDescriptions: {
            mainid: { type: 'any' },
            ckid: { type: 'any' },
            ckName: { type: 'any' },
            momApplicant: { type: 'any' },
            bzId: { type: 'any' },
            notes: { type: 'any' },
            djsj: { type: 'any' },
            djlx: { type: 'any' }
        }
    })
    public rootviewmodelmysave1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelcuncaogao1',
        params: {
            mainid: '{DATA~/#{basic-form-component}/id}',
            ckid: '{DATA~/#{basic-form-component}/momWarehouse/momWarehouse}',
            ckName: '{DATA~/#{basic-form-component}/momWarehouse/momWarehouse_MomWarehouseName}',
            momApplicant: '{DATA~/#{basic-form-component}/momApplicant}',
            bzId: '{DATA~/#{basic-form-component}/momAssignmentGroup}',
            notes: '{DATA~/#{basic-form-component}/momNotes}',
            djsj: '{DATA~/#{basic-form-component}/momDocumentTime}',
            djlx: '{DATA~/#{basic-form-component}/momDocumentType}'
        },
        paramDescriptions: {
            mainid: { type: 'any' },
            ckid: { type: 'any' },
            ckName: { type: 'any' },
            momApplicant: { type: 'any' },
            bzId: { type: 'any' },
            notes: { type: 'any' },
            djsj: { type: 'any' },
            djlx: { type: 'any' }
        }
    })
    public rootviewmodelcuncaogao1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelcopy1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelcopy1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyload11',
        params: {
        }
    })
    public rootviewmodelmyload11(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose2',
        params: {
        }
    })
    public rootviewmodelClose2(commandParam?: any): Observable<any> { return; }

}