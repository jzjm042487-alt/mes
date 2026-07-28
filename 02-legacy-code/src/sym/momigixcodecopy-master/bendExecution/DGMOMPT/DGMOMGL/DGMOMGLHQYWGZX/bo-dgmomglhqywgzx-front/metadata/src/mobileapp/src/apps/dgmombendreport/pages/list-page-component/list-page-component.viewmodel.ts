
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
            commandName: 'listpageviewmodelmyLoadData1',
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
            path: '/DGMOMBendReport/card-page-component',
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
            path: '/DGMOMBendReport/card-page-component',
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
            path: '/DGMOMBendReport/card-page-componentkvnb',
            queryParams: '{ "action": "LoadAndEditForCardkvnb", "id":"{DATA~/list-page-component/id}","num":"{DATA~/list-page-component/scoringCompletionAmount}"}',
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
        name: 'listpageviewmodelNavigate2',
        params: {
            path: '/DGMOMBendReport/card-page-component8i7c',
            queryParams: '{ "action": "LoadAndEditForCard8i7c", "id":"{DATA~/list-page-component/id}","num":"{DATA~/list-page-component/{DATA~/list-page-component/bendNumber}"}',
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
        name: 'listpageviewmodelbuttonClick1',
        params: {
            lineationFinshNum: '{DATA~/list-page-component/lineationFinshNum}',
            dispatchNumber: '{DATA~/list-page-component/dispatchNumber}'
        },
        paramDescriptions: {
            lineationFinshNum: { type: 'any' },
            dispatchNumber: { type: 'any' }
        }
    })
    public listpageviewmodelbuttonClick1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelshowDraw1',
        params: {
            drawid: '{DATA~/list-page-component/elBowId/elBowId_MomSchematicNo}',
            path: '/DGMOMBendReport/blank-page-componento2uw',
            queryParams: '',
            backParams: '',
            backPath: ''
        },
        paramDescriptions: {
            drawid: { type: 'any' },
            path: { type: 'any' },
            queryParams: { type: 'any' },
            backParams: { type: 'any' },
            backPath: { type: 'any' }
        }
    })
    public listpageviewmodelshowDraw1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelmyLoadData1',
        params: {
        }
    })
    public listpageviewmodelmyLoadData1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelbendbuttonClick1',
        params: {
            lineationFinshNum: '{DATA~/list-page-component/lineationFinshNum}',
            reportQty: '{DATA~/list-page-component/reportQty}'
        },
        paramDescriptions: {
            lineationFinshNum: { type: 'any' },
            reportQty: { type: 'any' }
        }
    })
    public listpageviewmodelbendbuttonClick1(commandParam?: any): Observable<any> { return; }

}