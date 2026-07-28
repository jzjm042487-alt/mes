
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer3328ljckwhBasicFormViewmodel } from './basicformviewmodel';

import { Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodel } from './dgmomljcrkmxsymcomponentviewmodel';

@Injectable()
export class Modalcontainer3328ljckwhRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer3328ljckwhBasicFormViewmodel' : 'basicFormViewmodel',
        'Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodel' : 'dgmomljcrkmxsymComponentViewmodel'
    }
    public basicFormViewmodel: Modalcontainer3328ljckwhBasicFormViewmodel;
    public dgmomljcrkmxsymComponentViewmodel: Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodel;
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
        name: 'toolBarItemClick',
        params: {
        }
    })
    public toolBarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelSaveAndClose1',
        params: {
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public rootviewmodelSaveAndClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelcopyck1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelcopyck1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelinitadd1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelinitadd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmysave1',
        params: {
            mainId: '{DATA~/#{root-component}/id}'
        },
        paramDescriptions: {
            mainId: { type: 'any' }
        }
    })
    public rootviewmodelmysave1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyload11',
        params: {
        }
    })
    public rootviewmodelmyload11(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'tabToolbarItemClick',
        params: {
        }
    })
    public tabToolbarItemClick(commandParam?: any): Observable<any> { return; }

}