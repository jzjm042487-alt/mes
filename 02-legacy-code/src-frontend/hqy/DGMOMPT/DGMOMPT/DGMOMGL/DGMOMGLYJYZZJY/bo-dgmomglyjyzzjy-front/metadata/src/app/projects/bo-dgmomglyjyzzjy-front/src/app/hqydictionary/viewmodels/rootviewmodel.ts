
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
        name: 'rootRemoveRows1',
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
    public rootRemoveRows1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootOpenDialog1',
        params: {
            config: '{"width":"1200","height":"800","title":"","areaResponse":true,"cancelChanges":true}',
            modalId: 'modalcontainer_8557',
            params: '{"action":"LoadAndAdd1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootOpenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootOpenDialog2',
        params: {
            config: '{"width":"1200","height":"800","title":"","areaResponse":true,"cancelChanges":true}',
            modalId: 'modalcontainer_8557',
            params: '{"id":"{DATA~/#{left-data-grid-component}/id}","action":"LoadAndEdit1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootOpenDialog2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootOpenDialog3',
        params: {
            config: '{"width":"1200","height":"800","title":"","areaResponse":true,"cancelChanges":true}',
            modalId: 'modalcontainer_8557',
            params: '{"id":"{DATA~/#{left-data-grid-component}/id}","action":"LoadAndView1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootOpenDialog3(commandParam?: any): Observable<any> { return; }

}