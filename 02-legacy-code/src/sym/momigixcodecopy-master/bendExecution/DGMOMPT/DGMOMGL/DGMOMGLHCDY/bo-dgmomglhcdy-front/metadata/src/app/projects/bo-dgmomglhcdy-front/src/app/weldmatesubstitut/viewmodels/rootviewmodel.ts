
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
            filter: 'null',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootviewmodelLoadNavList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRouteToAdd1',
        params: {
            url: '',
            params: '',
            tabName: '',
            enableRefresh: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            tabName: { type: 'string' },
            enableRefresh: { type: 'string' }
        }
    })
    public rootviewmodelRouteToAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRouteToEdit1',
        params: {
            url: '',
            params: '',
            idToEdit: '',
            tabName: '',
            enableRefresh: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            idToEdit: { type: 'string' },
            tabName: { type: 'string' },
            enableRefresh: { type: 'string' }
        }
    })
    public rootviewmodelRouteToEdit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRouteToView1',
        params: {
            url: '',
            params: '',
            idToView: '',
            tabName: '',
            enableRefresh: ''
        },
        paramDescriptions: {
            url: { type: 'string' },
            params: { type: 'string' },
            idToView: { type: 'string' },
            tabName: { type: 'string' },
            enableRefresh: { type: 'string' }
        }
    })
    public rootviewmodelRouteToView1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemove1',
        params: {
            id: '',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public rootviewmodelRemove1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelChangePage1',
        params: {
            loadCommandName: '',
            loadCommandFrameId: ''
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public rootviewmodelChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog2',
        params: {
            config: '{"cancelChanges":true,"width":"1200","height":"800"}',
            modalId: 'modalcontainer_0985',
            params: '{"action":"LoadAndAdd1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"width":"1200","height":"800","cancelChanges":true}',
            modalId: 'modalcontainer_0985',
            params: '{"action":"LoadAndEdit1","id":"{DATA~/#{root-component}/id}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyDelete1',
        params: {
        }
    })
    public rootviewmodelmyDelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelrefresh1',
        params: {
            commandName: 'rootviewmodelLoadNavList1',
            frameId: '#{root-component}'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public rootviewmodelrefresh1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemoveRows1',
        params: {
            ids: '{UISTATE~/#{left-data-grid-component}/ids}',
            refreshCommandName: 'rootviewmodelrefresh1',
            refreshCommandFrameId: '',
            successMsg: '删除成功！'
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
        name: 'rootviewmodelLoadSubList1',
        params: {
            fid: '{DATA~/#{right-data-grid-component}/dgmomglhcdymxs/id}',
            frameId: 'right-data-grid-component'
        },
        paramDescriptions: {
            fid: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public rootviewmodelLoadSubList1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmymethod1',
        params: {
            method: 'rootviewmodelopenDialog1',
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

}