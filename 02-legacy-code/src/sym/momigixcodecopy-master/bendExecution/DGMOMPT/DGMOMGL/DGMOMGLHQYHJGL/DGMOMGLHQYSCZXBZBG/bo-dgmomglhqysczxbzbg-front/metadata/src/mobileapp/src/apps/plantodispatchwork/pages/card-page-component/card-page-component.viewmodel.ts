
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
        name: 'OpenChildCardAndAddFordgmomhqybzbgdmx',
        params: {
            path: '/PlanToDispatchWork/child-card-dgmomhqybzbgdmx-page-component',
            queryParams: '{"action":"LoadAndAddForChildCarddgmomhqybzbgdmx"}',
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
    public OpenChildCardAndAddFordgmomhqybzbgdmx(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelapplyDatas1',
        params: {
        }
    })
    public cardpageviewmodelapplyDatas1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'onUserHelpChangee1ba',
        params: {
        }
    })
    public onUserHelpChangee1ba(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelCancel1',
        params: {
            id: '',
            action: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public cardpageviewmodelCancel1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelmomCompletedQuantNoFieldValueChanged21',
        params: {
        }
    })
    public cardpageviewmodelmomCompletedQuantNoFieldValueChanged21(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodeltoolBarItemClick21',
        params: {
            save: 'Save',
            uuid: '{DATA~/card-page-component/id}'
        },
        paramDescriptions: {
            save: { type: 'any' },
            uuid: { type: 'any' }
        }
    })
    public cardpageviewmodeltoolBarItemClick21(commandParam?: any): Observable<any> { return; }

}