
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLHQYBZGLProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/bzgllist_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    isDelete(
        mainIds: any,
        flag: any,
        logo: any,
        sonIds: any,){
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
                mainIds: mainIds,
                flag: flag,
                logo: logo,
                sonIds: sonIds,
            }
        };
        return this.invoke(url, method, options);
    }
    SynTeamPersonDataToJK(){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/synteampersondatatojk',{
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