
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
        name: 'rootviewmodelLoad1',
        params: {
            filter: 'null',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public rootviewmodelLoad1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"title":"设备产能表","width":"1000","height":"800","cancelChanges":true}',
            modalId: 'modalcontainer_8029',
            params: '{"sysOrgID":"{UISTATE~/root-component/tarSysOrgID}","sysOrgName":"{UISTATE~/root-component/tarSysOrgName}","action":"rootviewmodelinitData2","ParentIDMy":"{DATA~/#{left-data-grid-component}/id}","mainTableCode":"{DATA~/#{left-data-grid-component}/momEquipmentNumber}","mainTableName":"{DATA~/#{left-data-grid-component}/momEquipmentName}","momBy1":"1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelrefresh1',
        params: {
            commandName: 'rootviewmodelrefresh1',
            frameId: 'right-data-grid-component'
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            frameId: { type: 'string' }
        }
    })
    public rootviewmodelrefresh1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog2',
        params: {
            config: '{"title":"设备维护","width":"1000","height":"800","cancelChanges":true}',
            modalId: 'modalcontainer_8029',
            params: '{"id":"{DATA~/right-data-grid-component/sbcnxqs/id}","action":"LoadAndEdit1","momBy1":"2"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmethod11',
        params: {
            methods: 'rootviewmodelopenDialog1'
        },
        paramDescriptions: {
            methods: { type: 'any' }
        }
    })
    public rootviewmodelmethod11(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rightdatagridcomponentviewmodelRemoveRows1',
        params: {
            ids: '{UISTATE~/#{right-data-grid-component}/ids}',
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
    public rightdatagridcomponentviewmodelRemoveRows1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rightdatagridcomponentviewmodelRemove1',
        params: {
            id: '{DATA~/#{right-data-grid-component}/sbcnxqs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public rightdatagridcomponentviewmodelRemove1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Remove1',
        params: {
            id: '{DATA~/#{right-data-grid-component}/sbcnxqs/id}',
            successMsg: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public Remove1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog3',
        params: {
            config: '{"title":"设备产能表","width":"1000","height":"800","cancelChanges":true}',
            modalId: 'modalcontainer_8029',
            params: '{"action":"rootviewmodelinitData2","id":"{DATA~/#{left-data-grid-component}/id}","ParentIDMy":"{DATA~/#{left-data-grid-component}/id}","mainTableCode":"{DATA~/#{left-data-grid-component}/momEquipmentNumber}","mainTableName":"{DATA~/#{left-data-grid-component}/momEquipmentName}"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeldelete1',
        params: {
            mainid: '{DATA~/#{left-data-grid-component}/id}',
            sonid: '{UISTATE~/right-data-grid-component/ids}',
            loadCmdName: '',
            loadCmdFrameId: ''
        },
        paramDescriptions: {
            mainid: { type: 'any' },
            sonid: { type: 'any' },
            loadCmdName: { type: 'string' },
            loadCmdFrameId: { type: 'string' }
        }
    })
    public rootviewmodeldelete1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmethod12',
        params: {
            methods: 'rootviewmodelopenDialog2'
        },
        paramDescriptions: {
            methods: { type: 'any' }
        }
    })
    public rootviewmodelmethod12(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmethod13',
        params: {
            methods: 'rootviewmodeldelete1'
        },
        paramDescriptions: {
            methods: { type: 'any' }
        }
    })
    public rootviewmodelmethod13(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog4',
        params: {
            config: '{"title":"设备产能表","width":"1000","height":"800","cancelChanges":true}',
            modalId: 'modalcontainer_8029',
            params: '{"sysOrgID":"{UISTATE~/root-component/tarSysOrgID}","sysOrgName":"{UISTATE~/root-component/tarSysOrgName}","action":"rootviewmodelinitData2","ParentIDMy":"{DATA~/#{left-data-grid-component}/id}","mainTableCode":"{DATA~/#{left-data-grid-component}/momEquipmentNumber}","mainTableName":"{DATA~/#{left-data-grid-component}/momEquipmentName}","momBy1":"1"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog4(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmethod14',
        params: {
            methods: 'rootviewmodelopenDialog2'
        },
        paramDescriptions: {
            methods: { type: 'any' }
        }
    })
    public rootviewmodelmethod14(commandParam?: any): Observable<any> { return; }

}