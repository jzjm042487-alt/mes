
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class Modalcontainer3678pcsjwhBasicFormViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    @NgCommand({
        name: 'momPartTypeMomPartTypeMomPartTypeLookupPicking',
        params: {
            gcId: '{DATA~/#{root-component}/momWorkShopId/momWorkShopId}'
        },
        paramDescriptions: {
            gcId: { type: 'any' }
        }
    })
    public momPartTypeMomPartTypeMomPartTypeLookupPicking(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momStartProcessMomStartProcessMomProcessNameLookupPicking',
        params: {
            gcId: '{DATA~/#{root-component}/momWorkShopId/momWorkShopId}'
        },
        paramDescriptions: {
            gcId: { type: 'any' }
        }
    })
    public momStartProcessMomStartProcessMomProcessNameLookupPicking(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momEndProcessMomEndProcessMomProcessNameLookupPicking',
        params: {
            gcId: '{DATA~/#{root-component}/momWorkShopId/momWorkShopId}'
        },
        paramDescriptions: {
            gcId: { type: 'any' }
        }
    })
    public momEndProcessMomEndProcessMomProcessNameLookupPicking(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged',
        params: {
        }
    })
    public momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momPartTypeMomPartTypeMomPartTypeFieldValueChanged',
        params: {
        }
    })
    public momPartTypeMomPartTypeMomPartTypeFieldValueChanged(commandParam?: any): Observable<any> { return; }

}