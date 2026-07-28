
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { DataGridComponentViewmodel } from './datagridcomponentviewmodel';

@Injectable()
export class RootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'DataGridComponentViewmodel' : 'dataGridComponentViewmodel'
    }
    public dataGridComponentViewmodel: DataGridComponentViewmodel;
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
        name: 'Search1',
        params: {
            filter: '',
            sort: '',
            pageSize: '',
            pageIndex: '',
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
    public Search1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'RemoveRows1',
        params: {
            ids: '{UISTATE~/#{data-grid-component}/ids}',
            refreshCommandName: '',
            refreshCommandFrameId: '',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'decimal' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public RemoveRows1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Add1',
        params: {
            url: '',
            params: '{"action":"LoadAndAdd1"}',
            enableRefresh: '',
            tabName: '',
            destructuring: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            enableRefresh: { type: 'string' },
            tabName: { type: 'string' },
            destructuring: { type: 'string' }
        }
    })
    public Add1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'View1',
        params: {
            url: '',
            params: '{"action":"LoadAndView1", "id":"{DATA~/#{data-grid-component}/id}"}',
            idToView: '{DATA~/#{data-grid-component}/id}',
            enableRefresh: '',
            tabName: '',
            destructuring: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            idToView: { type: 'string' },
            enableRefresh: { type: 'string' },
            tabName: { type: 'string' },
            destructuring: { type: 'string' }
        }
    })
    public View1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Edit1',
        params: {
            url: '',
            params: '{"action":"LoadAndEdit1", "id":"{DATA~/#{data-grid-component}/id}"}',
            idToEdit: '{DATA~/#{data-grid-component}/id}',
            enableRefresh: '',
            tabName: '',
            destructuring: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            idToEdit: { type: 'string' },
            enableRefresh: { type: 'string' },
            tabName: { type: 'string' },
            destructuring: { type: 'string' }
        }
    })
    public Edit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Remove1',
        params: {
            id: '{DATA~/#{data-grid-component}/id}',
            refreshCommandName: '',
            refreshCommandFrameId: '',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public Remove1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Filter1',
        params: {
            filter: '{UISTATE~/#{root-component}/originalFilterConditionList}',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public Filter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"title":"新增热处理典卡","cancelChanges":true,"height":"800","width":"1200"}',
            modalId: 'modalcontainer_0549',
            params: '{"action":"LoadAndAdd1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog2',
        params: {
            config: '{"title":"修改典卡号","cancelChanges":true,"height":"800","width":"1200"}',
            modalId: 'modalcontainer_0549',
            params: '{"action":"LoadAndEdit1","id":"{UISTATE~/data-grid-component/ids}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemoveRows1',
        params: {
            ids: '{UISTATE~/data-grid-component/ids}',
            refreshCommandName: 'Load1',
            refreshCommandFrameId: '#{root-component}',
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
        name: 'rootviewmodelselectOpenTk1',
        params: {
            id: '{UISTATE~/data-grid-component/ids}',
            method: 'rootviewmodelopenDialog2'
        },
        paramDescriptions: {
            id: { type: 'any' },
            method: { type: 'any' }
        }
    })
    public rootviewmodelselectOpenTk1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelstopdata1',
        params: {
        }
    })
    public rootviewmodelstopdata1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopendata1',
        params: {
        }
    })
    public rootviewmodelopendata1(commandParam?: any): Observable<any> { return; }

}