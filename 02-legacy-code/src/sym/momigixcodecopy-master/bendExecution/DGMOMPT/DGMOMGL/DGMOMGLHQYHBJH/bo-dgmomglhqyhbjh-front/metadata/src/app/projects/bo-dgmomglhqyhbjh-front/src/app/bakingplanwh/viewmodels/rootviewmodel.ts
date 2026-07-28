
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { BasicFormViewmodel } from './basicformviewmodel';

import { DgmomglhqyhbjhmxComponentViewmodel } from './dgmomglhqyhbjhmxcomponentviewmodel';

@Injectable()
export class RootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'BasicFormViewmodel' : 'basicFormViewmodel',
        'DgmomglhqyhbjhmxComponentViewmodel' : 'dgmomglhqyhbjhmxComponentViewmodel'
    }
    public basicFormViewmodel: BasicFormViewmodel;
    public dgmomglhqyhbjhmxComponentViewmodel: DgmomglhqyhbjhmxComponentViewmodel;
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
        name: 'buttonClick',
        params: {
        }
    })
    public buttonClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndAddNew1',
        params: {
            execute_命令名称: 'LoadAndAdd1',
            execute_框架id: 'root-component'
        },
        paramDescriptions: {
            execute_命令名称: { type: 'any' },
            execute_框架id: { type: 'any' }
        }
    })
    public LoadAndAddNew1(commandParam?: any): Observable<any> { return; }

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
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'AddBtnCmd1',
        params: {
            execute_命令名称: 'LoadAndAdd1',
            execute_框架id: 'root-component',
            momTeamGroupMomTeamGroupMomTeamNameLookupPicking_returnValue: ''
        },
        paramDescriptions: {
            execute_命令名称: { type: 'any' },
            execute_框架id: { type: 'any' },
            momTeamGroupMomTeamGroupMomTeamNameLookupPicking_returnValue: { type: 'any' }
        }
    })
    public AddBtnCmd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyhbjhmxcomponentviewmodelRemoveRows1',
        params: {
            ids: '{UISTATE~/dgmomglhqyhbjhmx-component/ids}',
            refreshCommandName: '',
            refreshCommandFrameId: '#{dgmomglhqyhbjhmx-component}',
            successMsg: ''
        },
        paramDescriptions: {
            ids: { type: 'decimal' },
            refreshCommandName: { type: 'string' },
            refreshCommandFrameId: { type: 'string' },
            successMsg: { type: 'string' }
        }
    })
    public dgmomglhqyhbjhmxcomponentviewmodelRemoveRows1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dgmomglhqyhbjhmxcomponentviewmodelopenDialog1',
        params: {
            config: '{"width":"1200","height":"1000"}',
            modalId: 'modalcontainer_5530',
            params: ''
        },
        paramDescriptions: {
            config: { type: 'string' },
            modalId: { type: 'string' },
            params: { type: 'string' }
        }
    })
    public dgmomglhqyhbjhmxcomponentviewmodelopenDialog1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelhqyhelpAdd1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelhqyhelpAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyedit1',
        params: {
            momBakingStatus: '{DATA~/#{basic-form-component}/momBakingStatus}'
        },
        paramDescriptions: {
            momBakingStatus: { type: 'any' }
        }
    })
    public rootviewmodelmyedit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyaddhqy1',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public rootviewmodelmyaddhqy1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyloadstore1',
        params: {
        }
    })
    public rootviewmodelmyloadstore1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeltoolBarItemClick1',
        params: {
            mainid: '{DATA~/#{root-component}/id}',
            a: '{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup}',
            b: '{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup_ID}',
            c: '{DATA~/#{basic-form-component}/momTeamGroup/momTeamGroup_MomTeamName}'
        },
        paramDescriptions: {
            mainid: { type: 'any' },
            a: { type: 'any' },
            b: { type: 'any' },
            c: { type: 'any' }
        }
    })
    public rootviewmodeltoolBarItemClick1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelLoadDataInit1',
        params: {
        }
    })
    public rootviewmodelLoadDataInit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodeljsseldata1',
        params: {
        }
    })
    public rootviewmodeljsseldata1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootSubmitWithBizDefKey1',
        params: {
            dataId: '',
            bizDefKey: '',
            action: ''
        },
        paramDescriptions: {
            dataId: { type: 'string' },
            bizDefKey: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public rootSubmitWithBizDefKey1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelsubmitWithBizDefKey1',
        params: {
            dataId: '{DATA~/#{root-component}/id}',
            bizDefKey: 'd5ae5107-5d21-4458-937e-f37c9707ab4b',
            action: ''
        },
        paramDescriptions: {
            dataId: { type: 'string' },
            bizDefKey: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public rootviewmodelsubmitWithBizDefKey1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelcancelSubmitWithDataId1',
        params: {
            dataId: '{DATA~/#{root-component}/id}',
            bizDefKey: 'd5ae5107-5d21-4458-937e-f37c9707ab4b',
            action: ''
        },
        paramDescriptions: {
            dataId: { type: 'string' },
            bizDefKey: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public rootviewmodelcancelSubmitWithDataId1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick2',
        params: {
        }
    })
    public toolBarItemClick2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootComponentAfterViewInit1',
        params: {
            ckid: '{DATA~/#{root-component}/momWareHouse/momWareHouse}'
        },
        paramDescriptions: {
            ckid: { type: 'any' }
        }
    })
    public rootComponentAfterViewInit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick3',
        params: {
        }
    })
    public toolBarItemClick3(commandParam?: any): Observable<any> { return; }

}