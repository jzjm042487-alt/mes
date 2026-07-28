
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgmomglykrwcard_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    updateMomlnventory(
        migrationTaskIds: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updatemomlnventory',{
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
                migrationTaskIds: migrationTaskIds,
            }
        };
        return this.invoke(url, method, options);
    }
    CheckHJStatus(
        ckId: any,
        kqId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/checkhjstatus',{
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
                kqId: kqId,
            }
        };
        return this.invoke(url, method, options);
    }
    UpdateHBJHState(
        datas: any,
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updatehbjhstate',{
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
                mainId: mainId,
            }
        };
        return this.invoke(url, method, options);
    }
    GetCKData(){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/getckdata',{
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