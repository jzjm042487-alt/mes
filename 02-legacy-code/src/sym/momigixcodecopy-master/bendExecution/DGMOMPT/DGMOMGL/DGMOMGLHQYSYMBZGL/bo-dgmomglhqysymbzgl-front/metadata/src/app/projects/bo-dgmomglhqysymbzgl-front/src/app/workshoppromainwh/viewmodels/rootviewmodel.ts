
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
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"width":"1200","height":"800","title":"","areaResponse":true,"cancelChanges":true}',
            modalId: 'modalcontainer_3991',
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
            config: '{"width":"1200","height":"800","title":"","areaResponse":true,"cancelChanges":true}',
            modalId: 'modalcontainer_3991',
            params: '{"id":"{DATA~/#{root-component}/id}","action":"LoadAndEdit1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelFilter1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootviewmodelFilter1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog3',
        params: {
            config: '{"width":"1200","height":"800","title":"","areaResponse":true,"cancelChanges":true}',
            modalId: 'modalcontainer_3991',
            params: '{"id":"{DATA~/#{root-component}/id}","action":"LoadAndView1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelRemoveRows1',
        params: {
            ids: '{UISTATE~/#{left-data-grid-component}/ids}',
            refreshCommandName: '',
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
        name: 'toolBarItemClick',
        params: {
        }
    })
    public toolBarItemClick(commandParam?: any): Observable<any> { return; }

}