
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLSYMXTSJSBTZProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglsymxtsjsbtzform_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    EnableDeactivate(
        ids: any,
        flag: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/enabledeactivate',{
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
            }
        };
        return this.invoke(url, method, options);
    }
    SynDataToJK(){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/syndatatojk',{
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
            }
        };
        return this.invoke(url, method, options);
    }
}