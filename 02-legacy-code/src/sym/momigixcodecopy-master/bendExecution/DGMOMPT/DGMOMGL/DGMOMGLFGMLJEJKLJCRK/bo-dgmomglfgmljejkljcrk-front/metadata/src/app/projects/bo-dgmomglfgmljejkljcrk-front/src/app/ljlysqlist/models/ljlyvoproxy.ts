
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class LJLYVOProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/ljlyvo';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    PartsDistribution(
        data: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/partsdistribution',{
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
                data: data,
            }
        };
        return this.invoke(url, method, options);
    }
    CloseApplication(
        childIds: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/closeapplication',{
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
                childIds: childIds,
            }
        };
        return this.invoke(url, method, options);
    }
}