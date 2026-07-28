
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodel } from './datagridcomponentviewmodel';

@Injectable()
export class Modalcontainer0593dgmomglhqypdmxformRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodel' : 'dataGridComponentViewmodel'
    }
    public dataGridComponentViewmodel: Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodel;
    @NgCommand({
        name: 'Load1',
        params: {
            filter: '[{"filterField":"ParentID","value":"{UISTATE~/#{root-component}/mainId}","lbracket":"","rbracket":"","relation":0,"compare":0,"expresstype":0}]',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public Load1(commandParam?: any): Observable<any> { return; }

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
            transitionAction: { type: 'string' }
        }
    })
    public Edit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Save1',
        params: {
            transitionAction: 'Save',
            commandName: '',
            frameId: '',
            successMsg: ''
        },
        paramDescriptions: {
            transitionAction: { type: 'string' },
            commandName: { type: 'string' },
            frameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public Save1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Cancel1',
        params: {
            transitionAction: 'Cancel',
            loadCmdName: '',
            loadCmdFrameId: ''
        },
        paramDescriptions: {
            transitionAction: { type: 'string' },
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public Cancel1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Remove1',
        params: {
            id: '{DATA~/#{data-grid-component}/id}',
            ifSave: '{STATEMACHINE~/renderStates/canEdit}',
            refreshCommandName: '',
            refreshCommandFrameId: '',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            ifSave: { type: 'string' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public Remove1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick',
        params: {
            mainId: ''
        },
        paramDescriptions: {
            mainId: { type: 'any' }
        }
    })
    public toolBarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltoolBarItemClick1',
        params: {
            mainId: '{DATA~/#{root-component}/parentID}'
        },
        paramDescriptions: {
            mainId: { type: 'any' }
        }
    })
    public rootviewmodeltoolBarItemClick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelinitload1',
        params: {
        }
    })
    public rootviewmodelinitload1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick2',
        params: {
        }
    })
    public toolBarItemClick2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelFilter1',
        params: {
            filter: '{UISTATE~/root-component/originalFilterConditionList}',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootviewmodelFilter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick3',
        params: {
        }
    })
    public toolBarItemClick3(commandParam?: any): Observable<any> { return; }

}