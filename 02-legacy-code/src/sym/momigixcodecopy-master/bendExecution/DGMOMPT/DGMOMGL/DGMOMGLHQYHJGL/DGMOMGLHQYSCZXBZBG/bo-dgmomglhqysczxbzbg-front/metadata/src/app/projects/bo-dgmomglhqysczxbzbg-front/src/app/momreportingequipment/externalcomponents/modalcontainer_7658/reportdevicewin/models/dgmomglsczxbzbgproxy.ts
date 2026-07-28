
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { switchMap, map, catchError } from 'rxjs/operators';
import { BefProxy, UriService, Uri } from '@farris/bef';
@Injectable()
export class Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGProxy extends BefProxy {

    private apiUrl = 'api/dgmompt/dgmomgl/v1.0/reportingequipmentnew';

    constructor(
        httpClient: HttpClient,
        uriService: UriService) {
        super(httpClient, uriService);
        this.baseUri = uriService.extendUri(this.apiUrl);
    }
    EquipmentWorkReporting(
        uuid: any,
        LineId: any,
        MomBinBarCode: any,
        MomCompletedQuantNo: any,){
        const uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/equipmentworkreporting',{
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
                uuid: uuid,
                LineId: LineId,
                MomBinBarCode: MomBinBarCode,
                MomCompletedQuantNo: MomCompletedQuantNo,
            }
        };
        return this.invoke(url, method, options);
    }
}