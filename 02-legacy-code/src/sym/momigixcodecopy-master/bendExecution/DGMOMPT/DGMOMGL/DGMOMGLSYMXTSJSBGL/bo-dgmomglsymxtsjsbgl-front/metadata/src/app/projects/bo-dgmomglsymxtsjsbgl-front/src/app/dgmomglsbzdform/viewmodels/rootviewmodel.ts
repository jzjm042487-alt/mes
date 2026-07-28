
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { DataGridComponentViewmodel } from './datagridcomponentviewmodel';

import { DetailFormComponentViewmodel } from './detailformcomponentviewmodel';

@Injectable()
export class RootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'DataGridComponentViewmodel' : 'dataGridComponentViewmodel',
        'DetailFormComponentViewmodel' : 'detailFormComponentViewmodel'
    }
    public dataGridComponentViewmodel: DataGridComponentViewmodel;
    public detailFormComponentViewmodel: DetailFormComponentViewmodel;
    @NgCommand({
        name: 'dataImport1',
        params: {
            type: '0',
            ruleID: '4780ba28-24f1-4edb-8267-2b5b6443ffca',
            option: '{"importdbRefresh":true}'
        },
        paramDescriptions: {
            type: { type: 'int' },
            ruleID: { type: 'string' },
            option: { type: 'string' }
        }
    })
    public dataImport1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dataExport1',
        params: {
        }
    })
    public dataExport1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'listDataExport1',
        params: {
            ruleID: '246104b1-289e-4378-b15c-d8240ddb7ecc',
            option: ''
        },
        paramDescriptions: {
            ruleID: { type: 'string' },
            option: { type: 'string' }
        }
    })
    public listDataExport1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelDataExport1',
        params: {
            type: '0',
            ruleID: 'a5618699-473b-403a-85c0-9962cca75ed3',
            option: ''
        },
        paramDescriptions: {
            type: { type: 'int' },
            ruleID: { type: 'string' },
            option: { type: 'string' }
        }
    })
    public rootviewmodelDataExport1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelDataExport2',
        params: {
            type: '0',
            ruleID: 'a5618699-473b-403a-85c0-9962cca75ed3',
            option: '{"selectFilterGridComponent":"data-grid-component"}'
        },
        paramDescriptions: {
            type: { type: 'int' },
            ruleID: { type: 'string' },
            option: { type: 'string' }
        }
    })
    public rootviewmodelDataExport2(commandParam?: any): Observable<any> { return; }

}