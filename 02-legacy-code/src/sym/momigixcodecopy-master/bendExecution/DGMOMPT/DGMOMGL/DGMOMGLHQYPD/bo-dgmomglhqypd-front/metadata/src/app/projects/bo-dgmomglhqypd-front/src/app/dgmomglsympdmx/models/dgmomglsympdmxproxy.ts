
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLSYMPDMXProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglsympdmxvo';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    GenerateLossOverflowData(
        ids: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/generatelossoverflowdata',{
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
    UpdateTaskState(
        flag: any,
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updatetaskstate',{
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
                flag: flag,
                mainId: mainId,
            }
        };
        return this.invoke(url, method, options);
    }
}