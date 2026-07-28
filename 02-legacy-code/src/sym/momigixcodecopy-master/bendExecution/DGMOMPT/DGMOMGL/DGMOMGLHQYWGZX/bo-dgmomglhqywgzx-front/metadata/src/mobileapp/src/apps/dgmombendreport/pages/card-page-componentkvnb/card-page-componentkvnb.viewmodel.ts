
import { Injector, ViewModel, CommandMethodMeta } from '@farris/mobile-devkit';
import { Observable } from 'rxjs';


export class CardPageComponentkvnbViewModel extends ViewModel {
    public bindingPath = '/';
    public id = 'card-page-componentkvnb';

    constructor(injector: Injector){
        super(injector, "card-page-componentkvnb");
    }

    @CommandMethodMeta({
        name: 'LoadPageForCardkvnb',
        params: {
            commandName: '{UISTATE~/card-page-componentkvnb/routerState/queryParams/action}',
            viewModelId: ''
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            viewModelId: { type: 'string' }
        }
    })
    public LoadPageForCardkvnb(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadAndAddForCardkvnb',
        params: {
            action: 'addAction'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public LoadAndAddForCardkvnb(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadAndEditForCardkvnb',
        params: {
            id: '{UISTATE~/card-page-componentkvnb/routerState/queryParams/id}',
            action: 'editAction'
        },
        paramDescriptions: {
            id: { type: 'any' },
            action: { type: 'any' }
        }
    })
    public LoadAndEditForCardkvnb(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'Savekvnb',
        params: {
            action: 'saveAction',
            id: ''
        },
        paramDescriptions: {
            action: { type: 'string' },
            id: { type: 'string' }
        }
    })
    public Savekvnb(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'Cancelkvnb',
        params: {
            id: '{DATA~/card-page-componentkvnb/id}',
            action: 'cancelAction'
        },
        paramDescriptions: {
            id: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public Cancelkvnb(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'GoBackAndCheckkvnb',
        params: {
            params: '{}'
        },
        paramDescriptions: {
            params: { type: 'any' }
        }
    })
    public GoBackAndCheckkvnb(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'numericBoxFieldValueChanged',
        params: {
            lineationFinshNum: '{DATA~/card-page-componentkvnb/lineationFinshNum}',
            dispatchNumber: '{DATA~/list-page-component/dispatchNumber}'
        },
        paramDescriptions: {
            lineationFinshNum: { type: 'any' },
            dispatchNumber: { type: 'any' }
        }
    })
    public numericBoxFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelkvnbnumericBoxFieldreport1',
        params: {
            lineationFinshNum: '{DATA~/card-page-componentkvnb/lineationFinshNum}',
            dispatchNumber: '{DATA~/list-page-component/dispatchNumber}',
            btn: 'button_4693',
            dispatcherDetailId: '{DATA~/list-page-component/lineationId}',
            benNumber: '',
            scribeNumber: '{DATA~/card-page-componentkvnb/lineationFinshNum}'
        },
        paramDescriptions: {
            lineationFinshNum: { type: 'any' },
            dispatchNumber: { type: 'any' },
            btn: { type: 'any' },
            dispatcherDetailId: { type: 'any' },
            benNumber: { type: 'any' },
            scribeNumber: { type: 'any' }
        }
    })
    public cardpageviewmodelkvnbnumericBoxFieldreport1(commandParam?: any): Observable<any> { return; }

}