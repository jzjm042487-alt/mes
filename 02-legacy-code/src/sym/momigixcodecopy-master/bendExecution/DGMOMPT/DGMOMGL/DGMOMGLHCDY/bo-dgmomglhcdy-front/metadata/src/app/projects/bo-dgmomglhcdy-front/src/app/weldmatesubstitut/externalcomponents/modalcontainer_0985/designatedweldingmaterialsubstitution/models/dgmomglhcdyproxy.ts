
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/designatedweldingmaterialsubstitution_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    UpdateMergeFields(
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updatemergefields',{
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
            }
        };
        return this.invoke(url, method, options);
    }
}