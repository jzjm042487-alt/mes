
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
            path: '/BendTask/card-page-component',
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
            path: '/BendTask/card-page-component',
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
            path: '/apps/dgmompt/dgmomgl/mob/bo-dgmomglhqywgzx-front/index.html#/DGMOMBendReport/list-page-component',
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
    public listpageviewmodelNavigate1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelmysendrouter1',
        params: {
            dispatcherOrderId: '{DATA~/list-page-component/id}',
            path: '/apps/dgmompt/dgmomgl/mob/bo-dgmomglhqywgzx-front/index.html#/DGMOMBendReport/list-page-component',
            queryParams: '',
            backParams: '',
            backPath: ''
        },
        paramDescriptions: {
            dispatcherOrderId: { type: 'any' },
            path: { type: 'any' },
            queryParams: { type: 'any' },
            backParams: { type: 'any' },
            backPath: { type: 'any' }
        }
    })
    public listpageviewmodelmysendrouter1(commandParam?: any): Observable<any> { return; }

}