
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer0668welddiagramparamwhBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momPipelengthFieldValueChanged',
        params: {
        }
    })
    public momPipelengthFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momPitchFieldValueChanged',
        params: {
        }
    })
    public momPitchFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momFlatSteelPost1FieldValueChanged',
        params: {
        }
    })
    public momFlatSteelPost1FieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momFlatSteelPost2FieldValueChanged',
        params: {
        }
    })
    public momFlatSteelPost2FieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momWeldPos1FieldValueChanged',
        params: {
        }
    })
    public momWeldPos1FieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momWeldPos2FieldValueChanged',
        params: {
        }
    })
    public momWeldPos2FieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momSelDrawLookupPicked',
        params: {
        }
    })
    public momSelDrawLookupPicked(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'basicformviewmodelmomISendValFieldValueChange1',
        params: {
            val: '{DATA~/#{basic-form-component}/momISendVal}'
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public basicformviewmodelmomISendValFieldValueChange1(commandParam?: any): Observable<any> { return; }

}