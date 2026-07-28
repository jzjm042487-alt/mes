
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer2173gstzwhDispatchOrderProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/gstzwh_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    finishTeamPlan(
        finishTeamPlanReqData: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/finishteamplan',{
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
                finishTeamPlanReqData: finishTeamPlanReqData,
            }
        };
        return this.invoke(url, method, options);
    }
    addGSTZListData(
        datas: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/addgstzlistdata',{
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
                datas: datas,
            }
        };
        return this.invoke(url, method, options);
    }
}