
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Externalcontainer4890aboutuserslistAboutUsersProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    setTeamLeader(
        ids: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/setteamleader',{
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
            }
        };
        return this.invoke(url, method, options);
    }
    setForman(
        ids: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/setforman',{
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
    cancleConnect(
        mainId: any,
        childIds: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/cancleconnect',{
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
                childIds: childIds,
            }
        };
        return this.invoke(url, method, options);
    }
}