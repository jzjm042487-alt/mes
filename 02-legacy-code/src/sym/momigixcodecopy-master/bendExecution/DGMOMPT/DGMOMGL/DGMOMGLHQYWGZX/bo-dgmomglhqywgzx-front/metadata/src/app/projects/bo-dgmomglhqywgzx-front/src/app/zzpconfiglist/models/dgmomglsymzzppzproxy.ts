
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLSYMZZPPZProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/zzpconfiglist_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    ModifyEnableStatus(
        mainIds: any,
        flag: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/modifyenablestatus',{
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
                flag: flag,
            }
        };
        return this.invoke(url, method, options);
    }
}