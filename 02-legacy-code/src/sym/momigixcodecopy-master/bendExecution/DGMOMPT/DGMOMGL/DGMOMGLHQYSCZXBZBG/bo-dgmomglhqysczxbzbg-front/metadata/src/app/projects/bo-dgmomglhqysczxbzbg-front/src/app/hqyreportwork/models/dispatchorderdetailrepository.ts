
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DispatchOrderDetailEntity } from './entities/dispatchorderdetailentity';

import { DispatchOrderDetailProxy } from './dispatchorderdetailproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/hqyreportwork_frm',
    entityType: DispatchOrderDetailEntity
})
export class DispatchOrderDetailRepository extends BefRepository<DispatchOrderDetailEntity> {
    public name = 'DispatchOrderDetailRepository';

    public proxy: DispatchOrderDetailProxy;
    public paginationInfo = {
        DispatchOrderDetailEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DispatchOrderDetailProxy, null);
    }
}