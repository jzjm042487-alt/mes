
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer2114qthcrkwhBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momAssignmentGroupLookupPicking',
        params: {
            EmployeeId: '{DATA~/#{basic-form-component}/momApplicant}'
        },
        paramDescriptions: {
            EmployeeId: { type: 'any' }
        }
    })
    public momAssignmentGroupLookupPicking(commandParam?: any): Observable<any> { return; }

}