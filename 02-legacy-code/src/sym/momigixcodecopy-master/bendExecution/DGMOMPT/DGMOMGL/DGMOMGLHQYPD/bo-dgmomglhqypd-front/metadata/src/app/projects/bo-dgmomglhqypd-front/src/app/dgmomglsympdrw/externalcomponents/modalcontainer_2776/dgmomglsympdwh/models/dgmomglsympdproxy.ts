
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglsympdwh_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    CheckSaveData(
        ckId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/checksavedata',{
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
                ckId: ckId,
            }
        };
        return this.invoke(url, method, options);
    }
    GenerateInventoryTask(
        id: any,
        inventoryMxId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/generateinventorytask',{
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
                inventoryMxId: inventoryMxId,
            }
        };
        return this.invoke(url, method, options);
    }
}