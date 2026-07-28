
import { Injector, ViewModel, CommandMethodMeta } from '@farris/mobile-devkit';
import { Observable } from 'rxjs';


export class ListPageComponentViewModel extends ViewModel {
    public bindingPath = '/';
    public id = 'list-page-component';

    constructor(injector: Injector){
        super(injector, "list-page-component");
    }

    @CommandMethodMeta({
        name: 'LoadPageForList',
        params: {
            commandName: 'LoadDataForList',
            viewModelId: ''
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            viewModelId: { type: 'string' }
        }
    })
    public LoadPageForList(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadDataForList',
        params: {
            filters: '[]',
            sorts: '[]',
            autoMerge: 'true'
        },
        paramDescriptions: {
            filters: { type: 'any' },
            sorts: { type: 'any' },
            autoMerge: { type: 'boolean' }
        }
    })
    public LoadDataForList(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'OpenCardAndAdd',
        params: {
            path: '/MomReportingEquapp/card-page-component',
            queryParams: '{ "action": "LoadAndAddForCard" }',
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
    public OpenCardAndAdd(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'OpenCardAndEdit',
        params: {
            path: '/MomReportingEquapp/card-page-component',
            queryParams: '{ "action": "LoadAndEditForCard", "id":"{DATA~/list-page-component/id}"}',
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
    public OpenCardAndEdit(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'RemoveById',
        params: {
            id: '{DATA~/list-page-component/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public RemoveById(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'RemoveByIds',
        params: {
            ids: ''
        },
        paramDescriptions: {
            ids: { type: 'any' }
        }
    })
    public RemoveByIds(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'GoBack',
        params: {
            params: '{}'
        },
        paramDescriptions: {
            params: { type: 'any' }
        }
    })
    public GoBack(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelNavigate1',
        params: {
            path: '/apps/dgmompt/dgmomgl/mob/bo-dgmomglhqysczxbzbg-front/index.html#/FullContainerStorage/card-page-component',
            queryParams: '{"action":"cardpageviewmodeltakeData1","detailsid":"{DATA~/list-page-component/id}","productionLineInfo":"{DATA~/list-page-component/productionLineInfo}","productionLineName":"{DATA~/list-page-component/productionLineName}","productionLineCode":"{DATA~/list-page-component/productionLineCode}","projectName":"{DATA~/list-page-component/dispatchOrderId/dispatchOrderId_projectName}","jobNumber":"{DATA~/list-page-component/dispatchOrderId/dispatchOrderId_jobNumber}","partsDrawingNumber":"{DATA~/list-page-component/dispatchOrderId/dispatchOrderId_partsDrawingNumber}","partsDrawingName":"{DATA~/list-page-component/dispatchOrderId/dispatchOrderId_partsDrawingName}","componentDrawingNumber":"{DATA~/list-page-component/dispatchOrderId/dispatchOrderId_componentDrawingNumber}","componentDrawingName":"{DATA~/list-page-component/dispatchOrderId/dispatchOrderId_componentDrawingName}","executeProcess":"{DATA~/list-page-component/executeProcess}","reportingEquipment":"{DATA~/list-page-component/reportingEquipment}","dispatchNumber":"{DATA~/list-page-component/dispatchNumber}","reportQty":"{DATA~/list-page-component/reportQty}","planDate":"{DATA~/list-page-component/planDate}","planEndDate":"{DATA~/list-page-component/planEndDate}","lineid":"{UISTATE~/list-page-component/lineid}"}',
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
    public listpageviewmodelNavigate1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelsendData1',
        params: {
        }
    })
    public listpageviewmodelsendData1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelquerySchemeOnQuery1',
        params: {
        }
    })
    public listpageviewmodelquerySchemeOnQuery1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelproductionLineCode1',
        params: {
            val: '{DATA~/list-page-component/reportCode}'
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public listpageviewmodelproductionLineCode1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelNavigate2',
        params: {
            path: '/apps/dgmompt/dgmomgl/mob/bo-dgmomglhqysczxbzbg-front/index.html#/WorkReportRecords/list-page-component',
            queryParams: '',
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
    public listpageviewmodelNavigate2(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelmyload1',
        params: {
        }
    })
    public listpageviewmodelmyload1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'buttonClick',
        params: {
        }
    })
    public buttonClick(commandParam?: any): Observable<any> { return; }

}