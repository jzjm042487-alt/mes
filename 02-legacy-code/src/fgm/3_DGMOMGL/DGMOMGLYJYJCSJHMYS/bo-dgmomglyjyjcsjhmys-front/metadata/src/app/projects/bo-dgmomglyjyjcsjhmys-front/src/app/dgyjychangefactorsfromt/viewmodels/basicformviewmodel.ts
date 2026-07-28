
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class BasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'method1',
        params: {
        }
    })
    public method1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'basicformviewmodelbeforeEmp1',
        params: {
        }
    })
    public basicformviewmodelbeforeEmp1(commandParam?: any): Observable<any> { return; }

}