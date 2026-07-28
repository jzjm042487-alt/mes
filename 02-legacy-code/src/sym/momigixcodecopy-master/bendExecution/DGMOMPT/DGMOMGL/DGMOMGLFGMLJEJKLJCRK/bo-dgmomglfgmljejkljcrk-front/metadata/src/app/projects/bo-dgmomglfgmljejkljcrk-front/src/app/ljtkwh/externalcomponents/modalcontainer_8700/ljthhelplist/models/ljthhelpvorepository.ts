
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer8700ljthhelplistLJTHHelpVoEntity } from './entities/ljthhelpvoentity';

import { Modalcontainer8700ljthhelplistLJTHHelpVoProxy } from './ljthhelpvoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljthhelpvo',
    entityType: Modalcontainer8700ljthhelplistLJTHHelpVoEntity
})
export class Modalcontainer8700ljthhelplistLJTHHelpVoRepository extends BefRepository<Modalcontainer8700ljthhelplistLJTHHelpVoEntity> {
    public name = 'Modalcontainer8700ljthhelplistLJTHHelpVoRepository';

    public proxy: Modalcontainer8700ljthhelplistLJTHHelpVoProxy;
    public paginationInfo = {
        Modalcontainer8700ljthhelplistLJTHHelpVoEntity: {
            pageSize: 50,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer8700ljthhelplistLJTHHelpVoProxy, null);
    }
}