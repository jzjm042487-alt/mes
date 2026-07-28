
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer6964hqyreportwindowBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'basicformviewmodelinitData_11',
        params: {
            action: 'Create'
        },
        paramDescriptions: {
            action: { type: 'String' }
        }
    })
    public basicformviewmodelinitData_11(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momCompletedQuantNoFieldValueChanged',
        params: {
        }
    })
    public momCompletedQuantNoFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momCompletedQuantNoFieldValueChanged2',
        params: {
            val: ''
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public momCompletedQuantNoFieldValueChanged2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'basicformviewmodelmomCompletedQuantNoFieldValueChanged21',
        params: {
            val: '{DATA~/#{basic-form-component}/momCompletedQuantNo}'
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public basicformviewmodelmomCompletedQuantNoFieldValueChanged21(commandParam?: any): Observable<any> { return; }

}