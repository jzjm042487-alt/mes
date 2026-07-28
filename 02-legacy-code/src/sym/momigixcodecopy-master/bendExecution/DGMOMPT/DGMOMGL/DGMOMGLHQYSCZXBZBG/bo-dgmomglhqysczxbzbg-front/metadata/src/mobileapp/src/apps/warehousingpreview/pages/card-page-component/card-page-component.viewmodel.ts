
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
        name: 'Cancel',
        params: {
            id: '{DATA~/card-page-component/id}',
            action: 'cancelAction'
        },
        paramDescriptions: {
            id: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public Cancel(commandParam?: any): Observable<any> { return; }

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
        name: 'cardpageviewmodeltakeData1',
        params: {
        }
    })
    public cardpageviewmodeltakeData1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelreportWare1',
        params: {
            save: 'Save',
            uuid: '{DATA~/card-page-component/id}',
            MomBinBarCode: '{DATA~/card-page-component/momBinBarCode}',
            MomCompletedQuantNo: '{DATA~/card-page-component/momCompletedQuantNo}'
        },
        paramDescriptions: {
            save: { type: 'any' },
            uuid: { type: 'any' },
            MomBinBarCode: { type: 'any' },
            MomCompletedQuantNo: { type: 'any' }
        }
    })
    public cardpageviewmodelreportWare1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelCloseWindow1',
        params: {
        }
    })
    public cardpageviewmodelCloseWindow1(commandParam?: any): Observable<any> { return; }

    @CommandMethodMeta({
        name: 'cardpageviewmodelNavigate1',
        params: {
            path: '/apps/dgmompt/dgmomgl/mob/bo-dgmomglhqysczxbzbg-front/index.html#/WorkReportRecords/list-page-component',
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
    public cardpageviewmodelNavigate1(commandParam?: any): Observable<any> { return; }

}