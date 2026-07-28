
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DispatchOrderEntity } from './entities/dispatchorderentity';

import { DispatchOrderProxy } from './dispatchorderproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gstzwh_frm',
    entityType: DispatchOrderEntity
})
export class DispatchOrderRepository extends BefRepository<DispatchOrderEntity> {
    public name = 'DispatchOrderRepository';

    public proxy: DispatchOrderProxy;
    public paginationInfo = {
        DispatchOrderEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DispatchOrderProxy, null);
    }
}