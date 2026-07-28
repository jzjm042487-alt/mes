
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/startbakingtime_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    SaveHBJLK(
        mainId: any,
        kcmxIds: any,
        startTime: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/savehbjlk',{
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
                kcmxIds: kcmxIds,
                startTime: startTime,
            }
        };
        return this.invoke(url, method, options);
    }
}