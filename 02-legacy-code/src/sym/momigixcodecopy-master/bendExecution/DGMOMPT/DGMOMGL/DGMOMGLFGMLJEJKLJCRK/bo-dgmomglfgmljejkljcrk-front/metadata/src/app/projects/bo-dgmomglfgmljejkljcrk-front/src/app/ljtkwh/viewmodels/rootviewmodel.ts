
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { BasicFormViewmodel } from './basicformviewmodel';

import { DgmomljcrkmxsymComponentViewmodel } from './dgmomljcrkmxsymcomponentviewmodel';

@Injectable()
export class RootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'BasicFormViewmodel' : 'basicFormViewmodel',
        'DgmomljcrkmxsymComponentViewmodel' : 'dgmomljcrkmxsymComponentViewmodel'
    }
    public basicFormViewmodel: BasicFormViewmodel;
    public dgmomljcrkmxsymComponentViewmodel: DgmomljcrkmxsymComponentViewmodel;
    @NgCommand({
        name: 'Load1',
        params: {
            action: '{UISTATE~/#{root-component}/action}'
        },
        paramDescriptions: {
            action: { type: 'string' }
        }
    })
    public Load1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndAdd1',
        params: {
            transitionAction: 'Create'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public LoadAndAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndView1',
        params: {
            id: '{UISTATE~/#{root-component}/id}',
            transitionAction: 'Cancel',
            transitionActionParamName: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            transitionAction: { type: 'string' },
            transitionActionParamName: { type: 'string' }
        }
    })
    public LoadAndView1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndEdit1',
        params: {
            id: '{UISTATE~/#{root-component}/id}',
            transitionAction: 'Edit',
            transitionActionParamName: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            transitionAction: { type: 'string' },
            transitionActionParamName: { type: 'string' }
        }
    })
    public LoadAndEdit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Add1',
        params: {
            transitionAction: 'Create'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public Add1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Edit1',
        params: {
            transitionAction: 'Edit'
        },
        paramDescriptions: {
            transitionAction: { type: '' }
        }
    })
    public Edit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Save1',
        params: {
            transitionAction: 'Cancel',
            successMsg: ''
        },
        paramDescriptions: {
            transitionAction: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public Save1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Cancel1',
        params: {
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public Cancel1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangeItem1',
        params: {
            id: '{DATA~/#{root-component}/id}',
            type: 'prev',
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            id: { type: 'string' },
            type: { type: 'string' },
            transitionAction: { type: 'string' }
        }
    })
    public ChangeItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangeItem2',
        params: {
            id: '{DATA~/#{root-component}/id}',
            type: 'next',
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            id: { type: 'string' },
            type: { type: 'string' },
            transitionAction: { type: 'string' }
        }
    })
    public ChangeItem2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelcopytk1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelcopytk1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelinitadd1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelinitadd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelSaveAndClose1',
        params: {
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public rootviewmodelSaveAndClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick',
        params: {
            mainid: '{DATA~/#{root-component}/id}'
        },
        paramDescriptions: {
            mainid: { type: 'any' }
        }
    })
    public toolBarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltoolBarItemClicktk1',
        params: {
        }
    })
    public rootviewmodeltoolBarItemClicktk1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelreturnadd1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelreturnadd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenHiddenHelp1',
        params: {
            helpId: 'helpId'
        },
        paramDescriptions: {
            helpId: { type: 'string' }
        }
    })
    public rootviewmodelopenHiddenHelp1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltabToolbarItemClick21',
        params: {
            val: '{DATA~/#{basic-form-component}/momWarehouseId/momWarehouseId}',
            reservoirareaid: '{DATA~/#{dgmomljcrkmxsym-component}/dgmomljcrkmxsyms/momGoodsAllocation/momGoodsAllocation_MomReservoirAreaMessage}'
        },
        paramDescriptions: {
            val: { type: 'any' },
            reservoirareaid: { type: 'any' }
        }
    })
    public rootviewmodeltabToolbarItemClick21(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyload11',
        params: {
        }
    })
    public rootviewmodelmyload11(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'tabToolbarItemClick',
        params: {
        }
    })
    public tabToolbarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelopenDialog1',
        params: {
            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
            modalId: 'modalcontainer_8700',
            params: '{"action":"View1","originalFilterConditionList":"{DATA~/#{root-component}/momProductionPlan/momProductionPlan_momPartsDrawingNumber}","type":"tuiku"}'
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public rootviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltableAdd1',
        params: {
        }
    })
    public rootviewmodeltableAdd1(commandParam?: any): Observable<any> { return; }

}