
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { LeftDataGridComponentViewmodel } from './leftdatagridcomponentviewmodel';

import { RightDataGridComponentViewmodel } from './rightdatagridcomponentviewmodel';

@Injectable()
export class RootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'LeftDataGridComponentViewmodel' : 'leftDataGridComponentViewmodel',
        'RightDataGridComponentViewmodel' : 'rightDataGridComponentViewmodel'
    }
    public leftDataGridComponentViewmodel: LeftDataGridComponentViewmodel;
    public rightDataGridComponentViewmodel: RightDataGridComponentViewmodel;
    @NgCommand({
        name: 'rootviewmodelLoadNavList1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootviewmodelLoadNavList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"title":"班组管理维护","cancelChanges":true,"width":"1000","height":"400"}',
            modalId: 'modalcontainer_1443',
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
            config: '{"title":"关联用户"}',
            modalId: 'modalcontainer_5343',
            params: 'null'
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
            config: '{"title":"班组管理维护","cancelChanges":true,"width":"1000","height":"400"}',
            modalId: 'modalcontainer_1443',
            params: '{"id":"{DATA~/left-data-grid-component/id}","action":"LoadAndEdit1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelLoad1',
        params: {
            action: ''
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
        name: 'rootviewmodelopenDialog',
        params: {
            config: '{"title":"关联用户"}',
            modalId: 'modalcontainer_5343',
            params: '{"action":"rootviewmodelinitData1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog4',
        params: {
            config: '{"title":"关联用户","cancelChanges":true,"width":"1000","height":"600"}',
            modalId: 'modalcontainer_5343',
            params: '{"action":"rootviewmodeladdActEmployee1","id":"{DATA~/left-data-grid-component/id}","actEmployees":"#{right-data-grid-component}","actEmployees2":"{DATA~/right-data-grid-component/aboutUserss/momEmployeeID/momEmployeeID}","ids":"{UISTATE~/root-component/employeeIds}","actEmployeesName":"{DATA~/right-data-grid-component/aboutUserss/momEmployeeID/momEmployeeID_Name}","aa":"#{root-component}","bb":"#{left-data-grid-component}","cc":"#{right-data-grid-component}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog4(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelisDelete1',
        params: {
            mainIds: '{UISTATE~/left-data-grid-component/ids}',
            flag: '1',
            logo: '0',
            sonIds: '{UISTATE~/right-data-grid-component/ids}',
            loadCmdName: 'rootviewmodelrefresh1',
            loadCmdFrameId: 'root-component'
        },
        paramDescriptions: {
            mainIds: { type: 'any' },
            flag: { type: 'any' },
            logo: { type: 'any' },
            sonIds: { type: 'any' },
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public rootviewmodelisDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemove1',
        params: {
            id: '{DATA~/right-data-grid-component/aboutUserss/id}',
            refreshCommandName: 'null',
            refreshCommandFrameId: 'right-data-grid-component',
            successMsg: '666'
        },
        paramDescriptions: {
            id: { type: 'string' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelRemove1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelrefresh1',
        params: {
            commandName: 'LoadNavList1',
            frameId: 'left-data-grid-component'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public rootviewmodelrefresh1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelisDelete2',
        params: {
            mainIds: '{UISTATE~/left-data-grid-component/ids}',
            flag: '1',
            logo: '1',
            sonIds: '{UISTATE~/right-data-grid-component/ids}',
            loadCmdName: '',
            loadCmdFrameId: ''
        },
        paramDescriptions: {
            mainIds: { type: 'any' },
            flag: { type: 'any' },
            logo: { type: 'any' },
            sonIds: { type: 'any' },
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public rootviewmodelisDelete2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmymethod1',
        params: {
            method: 'rootviewmodelopenDialog3',
            component: 'left-data-grid-component',
            dataGrid: 'left-data-grid'
        },
        paramDescriptions: {
            method: { type: 'any' },
            component: { type: 'any' },
            dataGrid: { type: 'any' }
        }
    })
    public rootviewmodelmymethod1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmymethod2',
        params: {
            method: 'rootviewmodelopenDialog4',
            component: 'left-data-grid-component',
            dataGrid: 'left-data-grid'
        },
        paramDescriptions: {
            method: { type: 'any' },
            component: { type: 'any' },
            dataGrid: { type: 'any' }
        }
    })
    public rootviewmodelmymethod2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelisDeletenew1',
        params: {
            mainIds: '{UISTATE~/left-data-grid-component/ids}',
            flag: '1',
            logo: '0',
            sonIds: '{UISTATE~/right-data-grid-component/ids}',
            component: 'left-data-grid-component',
            dataGrid: 'left-data-grid',
            loadCmdName: 'rootviewmodelrefresh1',
            loadCmdFrameId: 'root-component'
        },
        paramDescriptions: {
            mainIds: { type: 'any' },
            flag: { type: 'any' },
            logo: { type: 'any' },
            sonIds: { type: 'any' },
            component: { type: 'any' },
            dataGrid: { type: 'any' },
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public rootviewmodelisDeletenew1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelisDeletenew2',
        params: {
            mainIds: '{UISTATE~/left-data-grid-component/ids}',
            flag: '1',
            logo: '1',
            sonIds: '{UISTATE~/right-data-grid-component/ids}',
            component: 'right-data-grid-component',
            dataGrid: 'right-data-grid',
            loadCmdName: 'leftdatagridcomponentviewmodelFilter1',
            loadCmdFrameId: ''
        },
        paramDescriptions: {
            mainIds: { type: 'any' },
            flag: { type: 'any' },
            logo: { type: 'any' },
            sonIds: { type: 'any' },
            component: { type: 'any' },
            dataGrid: { type: 'any' },
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public rootviewmodelisDeletenew2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemoveRows1',
        params: {
            ids: '{UISTATE~/left-data-grid-component/ids}',
            refreshCommandName: 'rootviewmodelLoadNavList1',
            refreshCommandFrameId: '#{left-data-grid-component}',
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
        name: 'rootviewmodelRemove2',
        params: {
            id: '{DATA~/#{right-data-grid-component}/aboutUserss/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public rootviewmodelRemove2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemove3',
        params: {
            id: '{UISTATE~/#{right-data-grid-component}/aboutUserss/ids}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public rootviewmodelRemove3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemoveRows2',
        params: {
            ids: '{UISTATE~/right-data-grid-component/ids}',
            refreshCommandName: 'LoadSubList1',
            refreshCommandFrameId: '#{right-data-grid-component}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'decimal' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelRemoveRows2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemoveRows3',
        params: {
            ids: '{UISTATE~/#{right-data-grid-component}/aboutUserss/ids}',
            refreshCommandName: '',
            refreshCommandFrameId: '#{right-data-grid-component}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'decimal' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public rootviewmodelRemoveRows3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelisDeletenew21',
        params: {
            sonIds: '{UISTATE~/right-data-grid-component/ids}',
            component: 'right-data-grid-component',
            dataGrid: 'right-data-grid',
            mainId: '{DATA~/#{root-component}/id}'
        },
        paramDescriptions: {
            sonIds: { type: 'any' },
            component: { type: 'any' },
            dataGrid: { type: 'any' },
            mainId: { type: 'any' }
        }
    })
    public rootviewmodelisDeletenew21(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelLoad2',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootviewmodelLoad2(commandParam?: any): Observable<any> { return; }

}