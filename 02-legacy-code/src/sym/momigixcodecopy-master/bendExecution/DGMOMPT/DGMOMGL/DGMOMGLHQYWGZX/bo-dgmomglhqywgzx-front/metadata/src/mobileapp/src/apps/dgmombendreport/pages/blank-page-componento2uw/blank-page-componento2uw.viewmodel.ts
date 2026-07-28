
import { Injector, ViewModel, CommandMethodMeta } from '@farris/mobile-devkit';
import { Observable } from 'rxjs';


export class BlankPageComponento2uwViewModel extends ViewModel {
    public bindingPath = '/';
    public id = 'blank-page-componento2uw';

    constructor(injector: Injector){
        super(injector, "blank-page-componento2uw");
    }

    @CommandMethodMeta({
        name: 'LoadPageo2uw',
        params: {
            commandName: '',
            viewModelId: ''
        },
        paramDescriptions: {
            commandName: { type: 'string' },
            viewModelId: { type: 'string' }
        }
    })
    public LoadPageo2uw(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'GoBacko2uw',
        params: {
            params: '{}'
        },
        paramDescriptions: {
            params: { type: 'any' }
        }
    })
    public GoBacko2uw(commandParam?: any): Observable<any> { return; }

}