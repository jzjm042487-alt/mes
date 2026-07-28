
import { Injector, ViewModel, CommandMethodMeta } from '@farris/mobile-devkit';
import { Observable } from 'rxjs';


export class CardPageComponentejzaViewModel extends ViewModel {
    public bindingPath = '/';
    public id = 'card-page-componentejza';

    constructor(injector: Injector){
        super(injector, "card-page-componentejza");
    }

    @CommandMethodMeta({
        name: 'LoadPageForCardejza',
        params: {
            commandName: '{UISTATE~/card-page-componentejza/routerState/queryParams/action}',
            viewModelId: ''
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            viewModelId: { type: 'string' }
        }
    })
    public LoadPageForCardejza(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadAndAddForCardejza',
        params: {
            action: 'addAction'
        },
        paramDescriptions: {
            action: { type: '' }
        }
    })
    public LoadAndAddForCardejza(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'LoadAndEditForCardejza',
        params: {
            id: '{UISTATE~/card-page-componentejza/routerState/queryParams/id}',
            action: 'editAction'
        },
        paramDescriptions: {
            id: { type: '' },
            action: { type: '' }
        }
    })
    public LoadAndEditForCardejza(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'Saveejza',
        params: {
            action: 'saveAction',
            id: ''
        },
        paramDescriptions: {
            action: { type: 'string' },
            id: { type: 'string' }
        }
    })
    public Saveejza(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'Cancelejza',
        params: {
            id: '{DATA~/card-page-componentejza/id}',
            action: 'cancelAction'
        },
        paramDescriptions: {
            id: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public Cancelejza(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'GoBackAndCheckejza',
        params: {
            params: '{}'
        },
        paramDescriptions: {
            params: { type: '' }
        }
    })
    public GoBackAndCheckejza(commandParam?: any): Observable<any> { return; }

}