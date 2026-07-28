
import { Injector, ViewModel, CommandMethodMeta } from '@farris/mobile-devkit';
import { Observable } from 'rxjs';


export class CardPageComponentViewModel extends ViewModel {
    public bindingPath = '/';
    public id = 'card-page-component';

    constructor(injector: Injector){
        super(injector, "card-page-component");
    }

    @CommandMethodMeta({
        name: 'LoadPageForCard',
        params: {
            commandName: '{UISTATE~/card-page-component/routerState/queryParams/action}',
            viewModelId: ''
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            viewModelId: { type: 'string' }
        }
    })
    public LoadPageForCard(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadAndAddForCard',
        params: {
            action: 'addAction'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public LoadAndAddForCard(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadAndEditForCard',
        params: {
            id: '{UISTATE~/card-page-component/routerState/queryParams/id}',
            action: 'editAction'
        },
        paramDescriptions: {
            id: { type: 'any' },
            action: { type: 'any' }
        }
    })
    public LoadAndEditForCard(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'Save',
        params: {
            action: 'saveAction',
            id: ''
        },
        paramDescriptions: {
            action: { type: 'string' },
            id: { type: 'string' }
        }
    })
    public Save(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'Cancel',
        params: {
            id: '{DATA~/card-page-component/id}',
            action: 'cancelAction'
        },
        paramDescriptions: {
            id: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public Cancel(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'GoBackAndCheck',
        params: {
            params: '{}'
        },
        paramDescriptions: {
            params: { type: 'any' }
        }
    })
    public GoBackAndCheck(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodeltakeData1',
        params: {
        }
    })
    public cardpageviewmodeltakeData1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelNavigate1',
        params: {
            path: '/apps/dgmompt/dgmomgl/mob/bo-dgmomglhqysczxbzbg-front/index.html#/WarehousingPreview/card-page-component',
            queryParams: '{"action":"cardpageviewmodeltakeData1","momDispatchOrderDetail":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail}","productionLineInfo":"{DATA~/card-page-component/productionLineInfo}","productionLineName":"{DATA~/card-page-component/productionLineName}","productionLineCode":"{DATA~/card-page-component/productionLineCode}","projectName":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_projectName}","jobNumber":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_jobNumber}","partsDrawingName":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_partsDrawingName}","partsDrawingNumber":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber}","componentDrawingName":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_componentDrawingName}","componentDrawingNumber":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber}","executeProcess":"{DATA~/card-page-component/executeProcess}","dispatchOrderId_qty":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail_dispatchOrderId_qty}","reportQty":"{DATA~/card-page-component/momDispatchOrderDetail/momDispatchOrderDetail_reportQty}","reportingEquipment":"{DATA~/card-page-component/reportingEquipment}","momCompletedQuantNo":"{DATA~/card-page-component/momCompletedQuantNo}","momBinBarCode":"{DATA~/card-page-component/momBinBarCode}","lineid":"{UISTATE~/card-page-component/lineid}"}',
            backParams: '',
            backPath: ''
        },
        paramDescriptions: {
            path: { type: 'any' },
            queryParams: { type: 'any' },
            backParams: { type: 'any' },
            backPath: { type: 'any' }
        }
    })
    public cardpageviewmodelNavigate1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelreportFull1',
        params: {
        }
    })
    public cardpageviewmodelreportFull1(commandParam?: any): Observable<any> { return; }

}