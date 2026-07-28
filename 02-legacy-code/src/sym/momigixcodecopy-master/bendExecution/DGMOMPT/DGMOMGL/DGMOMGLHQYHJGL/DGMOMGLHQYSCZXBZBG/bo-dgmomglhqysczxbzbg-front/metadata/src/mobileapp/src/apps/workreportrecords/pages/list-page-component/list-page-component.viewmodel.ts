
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
            path: '/WorkReportRecords/card-page-component',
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
            path: '/WorkReportRecords/card-page-component',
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
        name: 'listpageviewmodelfirstloadquery1',
        params: {
        }
    })
    public listpageviewmodelfirstloadquery1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'listpageviewmodelmyLoadData1',
        params: {
        }
    })
    public listpageviewmodelmyLoadData1(commandParam?: any): Observable<any> { return; }

}