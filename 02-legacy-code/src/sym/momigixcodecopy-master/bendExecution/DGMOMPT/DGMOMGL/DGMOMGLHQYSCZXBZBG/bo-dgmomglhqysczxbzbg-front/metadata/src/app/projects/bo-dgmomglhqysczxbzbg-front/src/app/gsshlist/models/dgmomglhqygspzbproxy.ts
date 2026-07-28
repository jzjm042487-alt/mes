
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLHQYGSPZBProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/gsshlist_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    updateData(
        datas: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updatedata',{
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
                datas: datas,
            }
        };
        return this.invoke(url, method, options);
    }
    Verify(
        datas: any,
        flag: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/verify',{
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
                datas: datas,
                flag: flag,
            }
        };
        return this.invoke(url, method, options);
    }
}