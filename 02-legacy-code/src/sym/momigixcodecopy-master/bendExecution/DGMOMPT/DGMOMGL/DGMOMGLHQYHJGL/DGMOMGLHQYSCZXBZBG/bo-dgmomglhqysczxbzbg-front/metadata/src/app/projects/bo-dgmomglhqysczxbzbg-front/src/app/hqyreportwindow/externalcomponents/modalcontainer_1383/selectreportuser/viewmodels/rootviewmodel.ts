
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer1383selectreportuserMultiSelectComponentViewmodel } from './multiselectcomponentviewmodel';

@Injectable()
export class Modalcontainer1383selectreportuserRootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer1383selectreportuserMultiSelectComponentViewmodel' : 'multiSelectComponentViewmodel'
    }
    public multiSelectComponentViewmodel: Modalcontainer1383selectreportuserMultiSelectComponentViewmodel;
    @NgCommand({
        name: 'Load1',
        params: {
            filter: '',
            sort: ''
        },
        paramDescriptions: {
            filter: { type: 'string' },
            sort: { type: 'string' }
        }
    })
    public Load1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelClose1',
        params: {
        }
    })
    public rootviewmodelClose1(commandParam?: any): Observable<any> { return; }

}