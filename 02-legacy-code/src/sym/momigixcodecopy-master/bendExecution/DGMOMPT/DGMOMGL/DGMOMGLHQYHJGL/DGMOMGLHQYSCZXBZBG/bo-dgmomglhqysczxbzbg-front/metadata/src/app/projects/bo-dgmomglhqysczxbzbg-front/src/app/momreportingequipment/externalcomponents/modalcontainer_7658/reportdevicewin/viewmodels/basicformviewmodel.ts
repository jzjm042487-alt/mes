
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer7658reportdevicewinBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'basicformviewmodelbuttonClick1',
        params: {
            action: ''
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public basicformviewmodelbuttonClick1(commandParam?: any): Observable<any> { return; }

}