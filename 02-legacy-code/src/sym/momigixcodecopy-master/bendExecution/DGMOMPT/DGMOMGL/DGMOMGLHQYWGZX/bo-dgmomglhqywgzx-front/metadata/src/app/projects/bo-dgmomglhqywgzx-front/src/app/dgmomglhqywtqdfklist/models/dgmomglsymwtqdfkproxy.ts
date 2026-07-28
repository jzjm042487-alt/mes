
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLSYMWTQDFKProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglhqywtqdfklist_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    BatchSyn(
        ids: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/batchsyn',{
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
    batchRevoke(
        MomProblemNumbers: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/batchrevoke',{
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
                MomProblemNumbers: MomProblemNumbers,
            }
        };
        return this.invoke(url, method, options);
    }
}