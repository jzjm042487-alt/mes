
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class LJJYHHJLProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/ljjyhhlist_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    SaveHHData(
        data: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/savehhdata',{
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
}