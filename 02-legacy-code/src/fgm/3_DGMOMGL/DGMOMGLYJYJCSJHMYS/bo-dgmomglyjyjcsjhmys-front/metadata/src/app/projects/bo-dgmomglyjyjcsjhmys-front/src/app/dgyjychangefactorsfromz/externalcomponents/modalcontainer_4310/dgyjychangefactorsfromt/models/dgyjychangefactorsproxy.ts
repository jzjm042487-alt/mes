
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgyjychangefactorsfromt_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
}