
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer3945gstzwhDispatchOrderEntity } from './entities/dispatchorderentity';

import { Modalcontainer3945gstzwhDispatchOrderProxy } from './dispatchorderproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gstzwh_frm',
    entityType: Modalcontainer3945gstzwhDispatchOrderEntity
})
export class Modalcontainer3945gstzwhDispatchOrderRepository extends BefRepository<Modalcontainer3945gstzwhDispatchOrderEntity> {
    public name = 'Modalcontainer3945gstzwhDispatchOrderRepository';

    public proxy: Modalcontainer3945gstzwhDispatchOrderProxy;
    public paginationInfo = {
        Modalcontainer3945gstzwhDispatchOrderEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer3945gstzwhDispatchOrderProxy, null);
    }
}