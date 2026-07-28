
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglhqypbjhwh_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    IsDelete(
        id: any,
        flag: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/isdelete',{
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
                flag: flag,
            }
        };
        return this.invoke(url, method, options);
    }
}