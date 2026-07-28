
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DedicatedQuantityVoEntity } from './entities/dedicatedquantityvoentity';

import { DedicatedQuantityVoProxy } from './dedicatedquantityvoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dedicatedquantityvo',
    entityType: DedicatedQuantityVoEntity
})
export class DedicatedQuantityVoRepository extends BefRepository<DedicatedQuantityVoEntity> {
    public name = 'DedicatedQuantityVoRepository';

    public proxy: DedicatedQuantityVoProxy;
    public paginationInfo = {
        DedicatedQuantityVoEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DedicatedQuantityVoProxy, null);
    }
}