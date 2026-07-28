
import { Injector, ViewModel, CommandMethodMeta } from '@farris/mobile-devkit';
import { Observable } from 'rxjs';


export class ChildListDgmomhqybzbgdmxComponentViewModel extends ViewModel {
    public bindingPath = '/dgmomhqybzbgdmxs';
    public id = 'child-list-dgmomhqybzbgdmx-component';

    constructor(injector: Injector){
        super(injector, "child-list-dgmomhqybzbgdmx-component");
    }

    @CommandMethodMeta({
        name: 'OpenChildCardAndEditFordgmomhqybzbgdmx',
        params: {
            path: '/PlanToDispatchWork/child-card-dgmomhqybzbgdmx-page-component',
            queryParams: '{"action":"LoadAndEditForChildCarddgmomhqybzbgdmx","id":"{DATA~/child-list-dgmomhqybzbgdmx-component/id}"}',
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
    public OpenChildCardAndEditFordgmomhqybzbgdmx(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'RemoveChildFordgmomhqybzbgdmx',
        params: {
            path: '/dgmomhqybzbgdmxs',
            id: '{DATA~/child-list-dgmomhqybzbgdmx-component/dgmomhqybzbgdmxs/id}'
        },
        paramDescriptions: {
            path: { type: 'string' },
            id: { type: 'string' }
        }
    })
    public RemoveChildFordgmomhqybzbgdmx(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'changeReportFieldValued9fe',
        params: {
        }
    })
    public changeReportFieldValued9fe(commandParam?: any): Observable<any> { return; }

}