
import { Injector, ViewModel, CommandMethodMeta } from '@farris/mobile-devkit';
import { Observable } from 'rxjs';


export class CardPageComponent8i7cViewModel extends ViewModel {
    public bindingPath = '/';
    public id = 'card-page-component8i7c';

    constructor(injector: Injector){
        super(injector, "card-page-component8i7c");
    }

    @CommandMethodMeta({
        name: 'LoadPageForCard8i7c',
        params: {
            commandName: '{UISTATE~/card-page-component8i7c/routerState/queryParams/action}',
            viewModelId: ''
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            viewModelId: { type: 'string' }
        }
    })
    public LoadPageForCard8i7c(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadAndAddForCard8i7c',
        params: {
            action: 'addAction'
        },
        paramDescriptions: {
            action: { type: 'any' }
        }
    })
    public LoadAndAddForCard8i7c(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadAndEditForCard8i7c',
        params: {
            id: '{UISTATE~/card-page-component8i7c/routerState/queryParams/id}',
            action: 'editAction'
        },
        paramDescriptions: {
            id: { type: 'any' },
            action: { type: 'any' }
        }
    })
    public LoadAndEditForCard8i7c(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'Save8i7c',
        params: {
            action: 'saveAction',
            id: ''
        },
        paramDescriptions: {
            action: { type: 'string' },
            id: { type: 'string' }
        }
    })
    public Save8i7c(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'Cancel8i7c',
        params: {
            id: '{DATA~/card-page-component8i7c/id}',
            action: 'cancelAction'
        },
        paramDescriptions: {
            id: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public Cancel8i7c(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'GoBackAndCheck8i7c',
        params: {
            params: '{}'
        },
        paramDescriptions: {
            params: { type: 'any' }
        }
    })
    public GoBackAndCheck8i7c(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'numericBoxFieldValueChanged2',
        params: {
            dispatchNumber: '{DATA~/list-page-component/dispatchNumber}',
            reportQty: '{DATA~/card-page-component8i7c/reportQty}'
        },
        paramDescriptions: {
            dispatchNumber: { type: 'any' },
            reportQty: { type: 'any' }
        }
    })
    public numericBoxFieldValueChanged2(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodel8i7cbendreport1',
        params: {
            btn: 'button_5486',
            benNumber: '{DATA~/card-page-component8i7c/reportQty}',
            scribeNumber: '',
            dispatcherDetailId: '{DATA~/list-page-component/id}',
            lineationFinshNum: '{DATA~/list-page-component/lineationFinshNum}',
            reportQty: '{DATA~/list-page-component/reportQty}',
            dispatchNumber: '{DATA~/list-page-component/dispatchNumber}'
        },
        paramDescriptions: {
            btn: { type: 'any' },
            benNumber: { type: 'any' },
            scribeNumber: { type: 'any' },
            dispatcherDetailId: { type: 'any' },
            lineationFinshNum: { type: 'any' },
            reportQty: { type: 'any' },
            dispatchNumber: { type: 'any' }
        }
    })
    public cardpageviewmodel8i7cbendreport1(commandParam?: any): Observable<any> { return; }

}