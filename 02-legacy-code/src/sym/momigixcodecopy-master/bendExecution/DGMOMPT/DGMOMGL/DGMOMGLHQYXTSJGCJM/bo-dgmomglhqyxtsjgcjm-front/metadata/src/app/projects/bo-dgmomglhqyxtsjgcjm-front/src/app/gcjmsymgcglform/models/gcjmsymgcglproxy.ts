
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class GCJMSYMGCGLProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    IsDelete(
        id: any,
        flag: any,
        momFactoryName: any,){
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
                momFactoryName: momFactoryName,
            }
        };
        return this.invoke(url, method, options);
    }
}