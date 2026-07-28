
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer5248ljthhelplistLJTHHelpVoEntity } from './entities/ljthhelpvoentity';

import { Modalcontainer5248ljthhelplistLJTHHelpVoProxy } from './ljthhelpvoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljthhelpvo',
    entityType: Modalcontainer5248ljthhelplistLJTHHelpVoEntity
})
export class Modalcontainer5248ljthhelplistLJTHHelpVoRepository extends BefRepository<Modalcontainer5248ljthhelplistLJTHHelpVoEntity> {
    public name = 'Modalcontainer5248ljthhelplistLJTHHelpVoRepository';

    public proxy: Modalcontainer5248ljthhelplistLJTHHelpVoProxy;
    public paginationInfo = {
        Modalcontainer5248ljthhelplistLJTHHelpVoEntity: {
            pageSize: 50,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer5248ljthhelplistLJTHHelpVoProxy, null);
    }
}