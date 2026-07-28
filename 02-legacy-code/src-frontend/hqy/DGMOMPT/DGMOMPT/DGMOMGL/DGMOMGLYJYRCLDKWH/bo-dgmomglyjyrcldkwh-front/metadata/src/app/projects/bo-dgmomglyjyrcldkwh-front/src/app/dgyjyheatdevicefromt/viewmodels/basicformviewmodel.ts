
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class BasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged',
        params: {
        }
    })
    public momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1',
        params: {
            id: ''
        }
    })
    public basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1(commandParam?: any): Observable<any> { return; }

}