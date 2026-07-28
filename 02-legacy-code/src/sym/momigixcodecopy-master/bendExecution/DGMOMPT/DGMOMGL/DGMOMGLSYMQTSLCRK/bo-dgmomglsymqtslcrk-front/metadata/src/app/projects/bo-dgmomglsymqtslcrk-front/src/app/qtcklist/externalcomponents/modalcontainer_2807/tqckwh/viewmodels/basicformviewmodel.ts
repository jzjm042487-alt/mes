
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer2807tqckwhBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momApplicantLookupPicking',
        params: {
            groupid: '{DATA~/#{basic-form-component}/momAssignmentGroup}',
            type: '{DATA~/#{basic-form-component}/momDocumentType}'
        },
        paramDescriptions: {
            groupid: { type: 'any' },
            type: { type: 'any' }
        }
    })
    public momApplicantLookupPicking(commandParam?: any): Observable<any> { return; }

}