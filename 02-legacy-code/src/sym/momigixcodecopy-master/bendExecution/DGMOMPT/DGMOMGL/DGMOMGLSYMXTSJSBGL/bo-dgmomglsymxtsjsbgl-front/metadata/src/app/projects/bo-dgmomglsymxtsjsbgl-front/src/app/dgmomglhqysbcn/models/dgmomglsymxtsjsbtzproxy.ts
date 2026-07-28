
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLSYMXTSJSBTZProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglhqysbcn_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    IsDelete(
        mainID: any,
        sonID: any,){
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
                mainID: mainID,
                sonID: sonID,
            }
        };
        return this.invoke(url, method, options);
    }
    CustomSearchChildData(
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/customsearchchilddata',{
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
}