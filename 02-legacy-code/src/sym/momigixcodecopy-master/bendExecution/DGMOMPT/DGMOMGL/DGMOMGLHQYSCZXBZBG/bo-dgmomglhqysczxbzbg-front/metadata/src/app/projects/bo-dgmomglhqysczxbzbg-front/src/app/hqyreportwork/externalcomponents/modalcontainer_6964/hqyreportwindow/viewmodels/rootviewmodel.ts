
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer6964hqyreportwindowBasicFormViewmodel } from './basicformviewmodel';

import { Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodel } from './dgmomhqybzbgdmxcomponentviewmodel';

@Injectable()
export class Modalcontainer6964hqyreportwindowRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer6964hqyreportwindowBasicFormViewmodel' : 'basicFormViewmodel',
        'Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodel' : 'dgmomhqybzbgdmxComponentViewmodel'
    }
    public basicFormViewmodel: Modalcontainer6964hqyreportwindowBasicFormViewmodel;
    public dgmomhqybzbgdmxComponentViewmodel: Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodel;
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
        name: 'rootviewmodelLoadAndAdd1',
        params: {
            transitionAction: 'Create'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public rootviewmodelLoadAndAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"title":"选择报工人员","width":"1000","height":"500","cancelChanges":true}',
            modalId: 'modalcontainer_1383',
            params: '{"action":"Load1","userdatahqy":"{UISTATE~/#{root-component}/userdatahqy}","teamid2":"{UISTATE~/#{root-component}/teamid2}","userids":"{UISTATE~/#{root-component}/userids}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelinitData_11',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'String' }
        }
    })
    public rootviewmodelinitData_11(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick',
        params: {
        }
    })
    public toolBarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltoolBarItemClick1',
        params: {
        }
    })
    public rootviewmodeltoolBarItemClick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltoolBarItemClick2',
        params: {
        }
    })
    public rootviewmodeltoolBarItemClick2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'basicformviewmodelinitData_12',
        params: {
            action: ''
        },
        paramDescriptions: {
            action: { type: 'String' }
        }
    })
    public basicformviewmodelinitData_12(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'tabToolbarItemClick',
        params: {
        }
    })
    public tabToolbarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelSave1',
        params: {
            transitionAction: 'Cancel',
            successMsg: ''
        },
        paramDescriptions: {
            transitionAction: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public rootviewmodelSave1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick2',
        params: {
            save: 'Save1',
            uuid: '{DATA~/#{basic-form-component}/id}'
        },
        paramDescriptions: {
            save: { type: 'any' },
            uuid: { type: 'any' }
        }
    })
    public toolBarItemClick2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelrefresh1',
        params: {
            commandName: 'Load1',
            frameId: '#{root-component}'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public rootviewmodelrefresh1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeluserAdd1',
        params: {
        }
    })
    public rootviewmodeluserAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

}