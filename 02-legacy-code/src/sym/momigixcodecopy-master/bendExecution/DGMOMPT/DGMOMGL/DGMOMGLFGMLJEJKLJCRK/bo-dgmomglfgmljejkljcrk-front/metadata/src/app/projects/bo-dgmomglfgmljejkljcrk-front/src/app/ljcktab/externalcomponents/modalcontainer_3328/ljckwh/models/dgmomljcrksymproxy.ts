
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer3328ljckwhDGMOMLJCRKSYMProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/ljckwh_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    copyDataCK(
        id: any,
        copyid: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/copydatack',{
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
                copyid: copyid,
            }
        };
        return this.invoke(url, method, options);
    }
    GetDefaultCkInfo(){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/getdefaultckinfo',{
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
    updateInventory(
        ids: any,
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updateinventory',{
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
                mainId: mainId,
            }
        };
        return this.invoke(url, method, options);
    }
}