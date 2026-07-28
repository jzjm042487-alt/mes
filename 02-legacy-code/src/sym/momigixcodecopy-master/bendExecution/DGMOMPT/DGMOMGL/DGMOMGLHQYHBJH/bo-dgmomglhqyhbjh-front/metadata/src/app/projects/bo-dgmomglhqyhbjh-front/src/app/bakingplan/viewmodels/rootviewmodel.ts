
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
        name: 'toolBarItemClick',
        params: {
        }
    })
    public toolBarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyclick1',
        params: {
            state: '{DATA~/#{left-data-grid-component}/momBakingStatus}'
        },
        paramDescriptions: {
            state: { type: 'any' }
        }
    })
    public rootviewmodelmyclick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"cancelChanges":true,"width":"2000","height":"1000","title":""}',
            modalId: 'modalcontainer_2250',
            params: '{"action":"rootviewmodelhqyhelpAdd1"}'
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
            config: '{"cancelChanges":true,"width":"2000","height":"800","title":""}',
            modalId: 'modalcontainer_2250',
            params: '{"id":"{DATA~/#{left-data-grid-component}/id}","action":"LoadAndEdit1"}'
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
            config: '{"cancelChanges":true,"width":"2000","height":"800","title":""}',
            modalId: 'modalcontainer_2250',
            params: '{"id":"{DATA~/#{left-data-grid-component}/id}","action":"rootviewmodelmyaddhqy1"}'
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
        name: 'rootviewmodelopenDialog4',
        params: {
            config: '{"cancelChanges":true,"width":"1500","height":"800","title":""}',
            modalId: 'modalcontainer_2250',
            params: '{"id":"{DATA~/#{left-data-grid-component}/id}","action":"LoadAndView1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog4(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmymethod1',
        params: {
            method: 'rootviewmodelopenDialog2',
            state: '{DATA~/#{left-data-grid-component}/momBakingStatus}',
            component: 'left-data-grid-component',
            grid: 'left-data-grid'
        },
        paramDescriptions: {
            method: { type: 'any' },
            state: { type: 'any' },
            component: { type: 'any' },
            grid: { type: 'any' }
        }
    })
    public rootviewmodelmymethod1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmymethod2',
        params: {
            method: 'rootviewmodelopenDialog4',
            state: '{DATA~/#{left-data-grid-component}/momBakingStatus}',
            component: 'left-data-grid-component',
            grid: 'left-data-grid'
        },
        paramDescriptions: {
            method: { type: 'any' },
            state: { type: 'any' },
            component: { type: 'any' },
            grid: { type: 'any' }
        }
    })
    public rootviewmodelmymethod2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltoolBarItemClick21',
        params: {
        }
    })
    public rootviewmodeltoolBarItemClick21(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick3',
        params: {
        }
    })
    public toolBarItemClick3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog5',
        params: {
            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_4546',
            params: '{"action":"rootLoad1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog5(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltoolBarItemClick41',
        params: {
        }
    })
    public rootviewmodeltoolBarItemClick41(commandParam?: any): Observable<any> { return; }

}