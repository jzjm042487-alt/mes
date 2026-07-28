
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLSYMHJGLProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglsymhjgl_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    StartCompleteBakingTime(
        ids: any,
        flag: any,
        momWarehouseIds: any,
        hjids: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/startcompletebakingtime',{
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
                ids: ids,
                flag: flag,
                momWarehouseIds: momWarehouseIds,
                hjids: hjids,
            }
        };
        return this.invoke(url, method, options);
    }
    Overhaul(
        ids: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/overhaul',{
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
                ids: ids,
            }
        };
        return this.invoke(url, method, options);
    }
    PauseBaking(
        mainIds: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/pausebaking',{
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
}