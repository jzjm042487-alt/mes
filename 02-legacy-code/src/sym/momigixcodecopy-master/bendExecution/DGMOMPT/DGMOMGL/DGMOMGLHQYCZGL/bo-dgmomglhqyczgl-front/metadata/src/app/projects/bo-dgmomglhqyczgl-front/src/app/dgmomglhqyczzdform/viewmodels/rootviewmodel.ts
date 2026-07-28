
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
            ruleID: 'cf280f41-b833-4b0f-a444-79dadc036279',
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
        }
    })
    public listDataExport1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelDataExport1',
        params: {
            type: '0',
            ruleID: '37293faa-27e9-4f94-9788-b9fa3f35cb23',
            option: '{"selectFilterGridComponent":"data-grid-component"}'
        },
        paramDescriptions: {
            type: { type: 'int' },
            ruleID: { type: 'string' },
            option: { type: 'string' }
        }
    })
    public rootviewmodelDataExport1(commandParam?: any): Observable<any> { return; }

}