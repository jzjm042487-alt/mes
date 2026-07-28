
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/ljpdmxlist_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    updatePdProcess(
        mainId: any,
        processNum: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updatepdprocess',{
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
                processNum: processNum,
            }
        };
        return this.invoke(url, method, options);
    }
    EndInventory(
        mainId: any,
        reportingLosses: any,
        reportOverflow: any,
        wclIds: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/endinventory',{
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
                reportingLosses: reportingLosses,
                reportOverflow: reportOverflow,
                wclIds: wclIds,
            }
        };
        return this.invoke(url, method, options);
    }
}