
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglsymbzglglyhform_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    AddEmployees(
        employeeIds: any,
        actId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/addemployees',{
        });
        const url = uri.toString();
        const method = 'PUT';
        const options = {
            params: {
            },
            headers: {
            },
            body: {
                requestInfo: null,
                employeeIds: employeeIds,
                actId: actId,
            }
        };
        return this.invoke(url, method, options);
    }
}