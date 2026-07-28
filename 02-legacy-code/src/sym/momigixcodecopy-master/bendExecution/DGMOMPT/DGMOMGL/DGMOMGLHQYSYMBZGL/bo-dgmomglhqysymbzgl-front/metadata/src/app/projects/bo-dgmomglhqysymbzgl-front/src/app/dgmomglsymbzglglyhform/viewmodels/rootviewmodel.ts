
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { MultiSelectComponentViewmodel } from './multiselectcomponentviewmodel';

@Injectable()
export class RootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'MultiSelectComponentViewmodel' : 'multiSelectComponentViewmodel'
    }
    public multiSelectComponentViewmodel: MultiSelectComponentViewmodel;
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
        name: 'rootviewmodeladdActEmployee1',
        params: {
            successMsg: ''
        },
        paramDescriptions: {
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodeladdActEmployee1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelFilter1',
        params: {
            commandName: '',
            frameId: ''
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public rootviewmodelFilter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelSearch1',
        params: {
            filter: '',
            sort: '',
            pageSize: '100',
            pageIndex: '1',
            specialFilterValues: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' },
            pageSize: { type: 'int' },
            pageIndex: { type: 'int' },
            specialFilterValues: { type: 'string' }
        }
    })
    public rootviewmodelSearch1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelinit1',
        params: {
        }
    })
    public rootviewmodelinit1(commandParam?: any): Observable<any> { return; }

}