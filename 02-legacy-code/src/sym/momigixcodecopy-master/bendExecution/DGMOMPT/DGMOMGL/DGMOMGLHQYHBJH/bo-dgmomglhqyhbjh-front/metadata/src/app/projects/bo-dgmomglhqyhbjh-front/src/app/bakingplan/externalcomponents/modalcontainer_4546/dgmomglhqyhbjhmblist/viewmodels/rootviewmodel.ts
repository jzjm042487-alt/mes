
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodel } from './leftdatagridcomponentviewmodel';

import { Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodel } from './rightdatagridcomponentviewmodel';

@Injectable()
export class Modalcontainer4546dgmomglhqyhbjhmblistRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodel' : 'leftDataGridComponentViewmodel',
        'Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodel' : 'rightDataGridComponentViewmodel'
    }
    public leftDataGridComponentViewmodel: Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodel;
    public rightDataGridComponentViewmodel: Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodel;
    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_5178',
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
            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_5178',
            params: '{"action":"LoadAndEdit1","id":"{DATA~/#{left-data-grid-component}/id}"}'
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
            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_5178',
            params: '{"action":"LoadAndView1","id":"{DATA~/#{left-data-grid-component}/id}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog3(commandParam?: any): Observable<any> { return; }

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
        name: 'rootviewmodelRouteToAdd1',
        params: {
            url: '',
            params: '{"action":"LoadAndAdd1"}',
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
        name: 'rootLoad1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootLoad1(commandParam?: any): Observable<any> { return; }

}