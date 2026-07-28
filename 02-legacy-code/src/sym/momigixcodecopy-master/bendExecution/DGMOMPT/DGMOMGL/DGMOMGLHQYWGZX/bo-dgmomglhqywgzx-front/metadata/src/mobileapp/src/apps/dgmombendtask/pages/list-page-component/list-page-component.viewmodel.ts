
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
            filters: { type: '' },
            sorts: { type: '' },
            autoMerge: { type: 'boolean' }
        }
    })
    public LoadDataForList(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'OpenCardAndAdd',
        params: {
            path: '/DGMOMBendTask/card-page-component',
            queryParams: '{ "action": "LoadAndAddForCard" }'
        },
        paramDescriptions: {
            path: { type: '' },
            queryParams: { type: '' }
        }
    })
    public OpenCardAndAdd(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'OpenCardAndEdit',
        params: {
            path: '/DGMOMBendTask/card-page-component',
            queryParams: '{ "action": "LoadAndEditForCard", "id":"{DATA~/list-page-component/id}"}'
        },
        paramDescriptions: {
            path: { type: '' },
            queryParams: { type: '' }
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
            ids: { type: '' }
        }
    })
    public RemoveByIds(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'GoBack',
        params: {
            params: '{}'
        },
        paramDescriptions: {
            params: { type: '' }
        }
    })
    public GoBack(commandParam?: any): Observable<any> { return; }

}