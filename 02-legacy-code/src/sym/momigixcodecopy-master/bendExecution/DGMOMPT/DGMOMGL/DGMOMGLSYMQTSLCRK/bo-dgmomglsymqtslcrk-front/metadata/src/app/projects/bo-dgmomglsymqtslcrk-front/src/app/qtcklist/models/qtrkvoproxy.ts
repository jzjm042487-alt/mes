
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class QTRKVOProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/qtrkvo';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    DeleteData(
        mainIds: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/deletedata',{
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