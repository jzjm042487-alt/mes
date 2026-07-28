
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { LJTHHelpVoEntity } from './entities/ljthhelpvoentity';

import { LJTHHelpVoProxy } from './ljthhelpvoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljthhelpvo',
    entityType: LJTHHelpVoEntity
})
export class LJTHHelpVoRepository extends BefRepository<LJTHHelpVoEntity> {
    public name = 'LJTHHelpVoRepository';

    public proxy: LJTHHelpVoProxy;
    public paginationInfo = {
        LJTHHelpVoEntity: {
            pageSize: 50,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(LJTHHelpVoProxy, null);
    }
}