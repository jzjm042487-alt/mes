
import { Injector, ViewModel, CommandMethodMeta } from '@farris/mobile-devkit';
import { Observable } from 'rxjs';


export class ListPageComponent1c8zViewModel extends ViewModel {
    public bindingPath = '/';
    public id = 'list-page-component1c8z';

    constructor(injector: Injector){
        super(injector, "list-page-component1c8z");
    }

    @CommandMethodMeta({
        name: 'LoadPageForList1c8z',
        params: {
            commandName: 'listpageviewmodel1c8zmysendcode1',
            viewModelId: ''
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            viewModelId: { type: 'string' }
        }
    })
    public LoadPageForList1c8z(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadDataForList1c8z',
        params: {
            filters: '[]',
            sorts: '[]',
            autoMerge: ''
        },
        paramDescriptions: {
            filters: { type: '' },
            sorts: { type: '' },
            autoMerge: { type: 'boolean' }
        }
    })
    public LoadDataForList1c8z(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'OpenCardAndAdd1c8z',
        params: {
            path: '/HoleComponentTask/card-page-component',
            queryParams: '{ "action": "LoadAndAddForCard" }',
            backParams: '',
            backPath: ''
        },
        paramDescriptions: {
            path: { type: '' },
            queryParams: { type: '' },
            backParams: { type: '' },
            backPath: { type: '' }
        }
    })
    public OpenCardAndAdd1c8z(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'OpenCardAndEdit1c8z',
        params: {
            path: '/HoleComponentTask/card-page-component',
            queryParams: '{ "action": "LoadAndEditForCard", "id":"{DATA~/list-page-component1c8z/id}"}',
            backParams: '',
            backPath: ''
        },
        paramDescriptions: {
            path: { type: '' },
            queryParams: { type: '' },
            backParams: { type: '' },
            backPath: { type: '' }
        }
    })
    public OpenCardAndEdit1c8z(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'RemoveById1c8z',
        params: {
            id: '{DATA~/list-page-component1c8z/id}'
        },
        paramDescriptions: {
            id: { type: 'string' }
        }
    })
    public RemoveById1c8z(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'RemoveByIds1c8z',
        params: {
            ids: ''
        },
        paramDescriptions: {
            ids: { type: '' }
        }
    })
    public RemoveByIds1c8z(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'GoBack1c8z',
        params: {
            params: '{}'
        },
        paramDescriptions: {
            params: { type: '' }
        }
    })
    public GoBack1c8z(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodel1c8zmysendcode1',
        params: {
        }
    })
    public listpageviewmodel1c8zmysendcode1(commandParam?: any): Observable<any> { return; }

}