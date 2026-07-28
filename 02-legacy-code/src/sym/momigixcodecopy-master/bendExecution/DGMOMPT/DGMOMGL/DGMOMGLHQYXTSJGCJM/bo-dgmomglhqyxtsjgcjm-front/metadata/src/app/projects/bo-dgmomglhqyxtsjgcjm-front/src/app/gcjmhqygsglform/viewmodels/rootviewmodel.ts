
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
            refreshCommandName: 'rootviewmodelLoad1',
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
            params: '{"action":"LoadAndView1", "id":"{DATA~/data-grid-component/id}"}',
            idToView: '{DATA~/data-grid-component/id}',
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
            params: '{"action":"LoadAndEdit1", "id":"{DATA~/data-grid-component/id}"}',
            idToEdit: '{DATA~/data-grid-component/id}',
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
            id: '{DATA~/data-grid-component/id}',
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
            filter: '{UISTATE~/root-component/originalFilterConditionList}',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public Filter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'submitWithBizDefKey1',
        params: {
            dataId: '{DATA~/data-grid-component/id}',
            bizDefKey: '',
            action: ''
        },
        paramDescriptions: {
            dataId: { type: 'string' },
            bizDefKey: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public submitWithBizDefKey1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'cancelSubmitWithDataId1',
        params: {
            dataId: '{DATA~/data-grid-component/id}',
            bizDefKey: '',
            action: ''
        },
        paramDescriptions: {
            dataId: { type: 'string' },
            bizDefKey: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public cancelSubmitWithDataId1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"width":"1000","height":"400","cancelChanges":true,"title":"公司管理新增"}',
            modalId: 'modalcontainer_9626',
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
            config: '{"width":"1000","height":"400","cancelChanges":true,"title":"公司管理编辑"}',
            modalId: 'modalcontainer_9626',
            params: '{"id":"{DATA~/data-grid-component/id}","action":"LoadAndEdit1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog3',
        params: {
            config: '{"width":"1000","height":"400","cancelChanges":true,"title":"公司管理查看"}',
            modalId: 'modalcontainer_9626',
            params: '{"id":"{DATA~/data-grid-component/id}","action":"LoadAndView1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelconnectPages1',
        params: {
        }
    })
    public rootviewmodelconnectPages1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeldelete1',
        params: {
            id: '{UISTATE~/data-grid-component/ids}',
            flag: '1',
            momCompanyName: 'null',
            loadCmdName: '',
            loadCmdFrameId: ''
        },
        paramDescriptions: {
            id: { type: 'any' },
            flag: { type: 'any' },
            momCompanyName: { type: 'any' },
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public rootviewmodeldelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelLoad1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootviewmodelLoad1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmethod11',
        params: {
            loadCmdName: '',
            loadCmdFrameId: ''
        },
        paramDescriptions: {
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public rootviewmodelmethod11(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmymethod1',
        params: {
            method: 'rootviewmodelopenDialog2'
        },
        paramDescriptions: {
            method: { type: 'any' }
        }
    })
    public rootviewmodelmymethod1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmymethod2',
        params: {
            method: 'rootviewmodelopenDialog3'
        },
        paramDescriptions: {
            method: { type: 'any' }
        }
    })
    public rootviewmodelmymethod2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmymethod3',
        params: {
            method: 'rootviewmodeldelete1'
        },
        paramDescriptions: {
            method: { type: 'any' }
        }
    })
    public rootviewmodelmymethod3(commandParam?: any): Observable<any> { return; }

}