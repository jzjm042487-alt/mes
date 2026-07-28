
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer6481userconnectcardGspUserWithOrgNameProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/userconnectcard_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    SaveEmployeeInfo(
        mainId: any,
        employees: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/saveemployeeinfo',{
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
                employees: employees,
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