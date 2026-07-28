
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/endbakintime_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    EndBakingTime(
        mainId: any,
        kcmxIds: any,
        endTime: any,
        reachTempTime: any,
        actualMinTemp: any,
        actualMaxTemp: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/endbakingtime',{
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
                endTime: endTime,
                reachTempTime: reachTempTime,
                actualMinTemp: actualMinTemp,
                actualMaxTemp: actualMaxTemp,
            }
        };
        return this.invoke(url, method, options);
    }
}