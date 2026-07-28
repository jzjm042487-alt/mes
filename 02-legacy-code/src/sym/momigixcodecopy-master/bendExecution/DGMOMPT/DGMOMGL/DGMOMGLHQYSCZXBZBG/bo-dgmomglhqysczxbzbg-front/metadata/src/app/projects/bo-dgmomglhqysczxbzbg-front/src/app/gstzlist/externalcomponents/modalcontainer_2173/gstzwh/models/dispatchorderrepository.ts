
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2173gstzwhDispatchOrderEntity } from './entities/dispatchorderentity';

import { Modalcontainer2173gstzwhDispatchOrderProxy } from './dispatchorderproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gstzwh_frm',
    entityType: Modalcontainer2173gstzwhDispatchOrderEntity
})
export class Modalcontainer2173gstzwhDispatchOrderRepository extends BefRepository<Modalcontainer2173gstzwhDispatchOrderEntity> {
    public name = 'Modalcontainer2173gstzwhDispatchOrderRepository';

    public proxy: Modalcontainer2173gstzwhDispatchOrderProxy;
    public paginationInfo = {
        Modalcontainer2173gstzwhDispatchOrderEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2173gstzwhDispatchOrderProxy, null);
    }
}