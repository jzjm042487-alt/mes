
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodel } from './datagridcomponentviewmodel';

@Injectable()
export class Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodel' : 'dataGridComponentViewmodel'
    }
    public dataGridComponentViewmodel: Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodel;
    @NgCommand({
        name: 'Load1',
        params: {
            filter: '',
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
        name: 'rootviewmodelFilter1',
        params: {
            filter: '{UISTATE~/#{root-component}/originalFilterConditionList}',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootviewmodelFilter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemoveRows1',
        params: {
            ids: '{UISTATE~/#{data-grid-component}/ids}',
            refreshCommandName: '',
            refreshCommandFrameId: '#{data-grid-component}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'decimal' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelRemoveRows1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'querySchemeOnQuery',
        params: {
        }
    })
    public querySchemeOnQuery(commandParam?: any): Observable<any> { return; }

}