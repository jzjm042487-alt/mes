
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer1923dgmomglykrwcardBasicFormViewmodel } from './basicformviewmodel';

import { Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodel } from './dgmomglykrwmxcomponentviewmodel';

@Injectable()
export class Modalcontainer1923dgmomglykrwcardRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer1923dgmomglykrwcardBasicFormViewmodel' : 'basicFormViewmodel',
        'Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodel' : 'dgmomglykrwmxComponentViewmodel'
    }
    public basicFormViewmodel: Modalcontainer1923dgmomglykrwcardBasicFormViewmodel;
    public dgmomglykrwmxComponentViewmodel: Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodel;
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
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmysave1',
        params: {
            ckid: '{DATA~/#{root-component}/momWarehouseId/momWarehouseId}',
            mainid: '{DATA~/#{root-component}/id}',
            scfs: '{DATA~/#{root-component}/momGenerationMethod}'
        },
        paramDescriptions: {
            ckid: { type: 'any' },
            mainid: { type: 'any' },
            scfs: { type: 'any' }
        }
    })
    public rootviewmodelmysave1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'tabToolbarItemClick',
        params: {
        }
    })
    public tabToolbarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momEmployeeldMomEmployeeldCodeLookupPicked',
        params: {
        }
    })
    public momEmployeeldMomEmployeeldCodeLookupPicked(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'tabToolbarItemClick2',
        params: {
            scfs: '{DATA~/#{root-component}/momGenerationMethod}'
        },
        paramDescriptions: {
            scfs: { type: 'any' }
        }
    })
    public tabToolbarItemClick2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelmyloadinit1',
        params: {
        }
    })
    public rootviewmodelmyloadinit1(commandParam?: any): Observable<any> { return; }

}