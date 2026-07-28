
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLHQYXZBZGLProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzgllist_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    SaveXZEmployee(
        mainId: any,
        employeeIds: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/savexzemployee',{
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
                mainId: mainId,
                employeeIds: employeeIds,
            }
        };
        return this.invoke(url, method, options);
    }
    checkStatus(
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/checkstatus',{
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
                mainId: mainId,
            }
        };
        return this.invoke(url, method, options);
    }
    GetDefaultTeam(){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/getdefaultteam',{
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
            }
        };
        return this.invoke(url, method, options);
    }
    SetDefaultTeam(
        mainId: any,
        teamId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/setdefaultteam',{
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
                mainId: mainId,
                teamId: teamId,
            }
        };
        return this.invoke(url, method, options);
    }
    CancelDefault(
        mainIds: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/canceldefault',{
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
                mainIds: mainIds,
            }
        };
        return this.invoke(url, method, options);
    }
    SaveBZXZInfo(
        mainIds: any,
        teamId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/savebzxzinfo',{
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
                mainIds: mainIds,
                teamId: teamId,
            }
        };
        return this.invoke(url, method, options);
    }
}