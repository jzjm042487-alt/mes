
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/ljpdrwwh_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    SavePdTask(
        pdCode: any,
        ckId: any,
        kqId: any,
        hwId: any,
        partId: any,
        ryId: any,
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/savepdtask',{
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
                pdCode: pdCode,
                ckId: ckId,
                kqId: kqId,
                hwId: hwId,
                partId: partId,
                ryId: ryId,
                mainId: mainId,
            }
        };
        return this.invoke(url, method, options);
    }
}