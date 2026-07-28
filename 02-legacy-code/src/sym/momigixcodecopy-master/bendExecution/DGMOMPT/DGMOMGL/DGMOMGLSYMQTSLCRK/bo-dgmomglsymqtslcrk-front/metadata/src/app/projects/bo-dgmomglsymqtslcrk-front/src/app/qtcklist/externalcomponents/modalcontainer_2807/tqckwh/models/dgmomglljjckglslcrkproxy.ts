
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/tqckwh_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    RKCopyData(
        id: any,
        copyid: any,
        flag: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/rkcopydata',{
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
                id: id,
                copyid: copyid,
                flag: flag,
            }
        };
        return this.invoke(url, method, options);
    }
    GetDefaultCkInfo(){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/getdefaultckinfo',{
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
    GetTeamGroupInfo(){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/getteamgroupinfo',{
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
    SaveData(
        data: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/savedata',{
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
                data: data,
            }
        };
        return this.invoke(url, method, options);
    }
    GetDefaultLoginInfo(){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/getdefaultlogininfo',{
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
    UpdateHjStatus(
        id: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updatehjstatus',{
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
                id: id,
            }
        };
        return this.invoke(url, method, options);
    }
}