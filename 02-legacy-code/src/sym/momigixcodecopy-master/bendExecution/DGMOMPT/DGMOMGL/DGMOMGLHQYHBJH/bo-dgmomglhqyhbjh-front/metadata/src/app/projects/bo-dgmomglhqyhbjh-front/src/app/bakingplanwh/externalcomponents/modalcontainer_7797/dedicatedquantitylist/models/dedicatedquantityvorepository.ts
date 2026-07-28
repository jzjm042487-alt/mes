
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoEntity } from './entities/dedicatedquantityvoentity';

import { Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoProxy } from './dedicatedquantityvoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dedicatedquantityvo',
    entityType: Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoEntity
})
export class Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoRepository extends BefRepository<Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoEntity> {
    public name = 'Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoRepository';

    public proxy: Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoProxy;
    public paginationInfo = {
        Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoProxy, null);
    }
}