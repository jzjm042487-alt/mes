
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class DGMOMGLHQYHBJHProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/bakingplanwh_frm';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    copyData(
        id: any,
        copyid: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/copydata',{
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
    GetTeamGroupInfo(
        userId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/getteamgroupinfo',{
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
                userId: userId,
            }
        };
        return this.invoke(url, method, options);
    }
    QueryAvailableStock(
        ckId: any,
        wlId: any,
        childId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/queryavailablestock',{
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
                wlId: wlId,
                childId: childId,
            }
        };
        return this.invoke(url, method, options);
    }
    QueryWareHouse(
        userId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/querywarehouse',{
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
                userId: userId,
            }
        };
        return this.invoke(url, method, options);
    }
    queryHBJHMX(
        ckId: any,
        templateId: any,
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/queryhbjhmx',{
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
                templateId: templateId,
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
    QueryAvailableStockAndBaked(
        data: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/queryavailablestockandbaked',{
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
    BatchMigrationTaskNew(
        mainId: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/batchmigrationtasknew',{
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