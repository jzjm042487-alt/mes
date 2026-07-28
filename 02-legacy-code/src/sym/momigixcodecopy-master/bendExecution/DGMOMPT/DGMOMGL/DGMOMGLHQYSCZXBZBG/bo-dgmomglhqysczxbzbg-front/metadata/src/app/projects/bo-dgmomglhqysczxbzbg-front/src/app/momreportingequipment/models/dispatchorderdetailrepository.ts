
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DispatchOrderDetailEntity } from './entities/dispatchorderdetailentity';

import { DispatchOrderDetailProxy } from './dispatchorderdetailproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/reportingequipment',
    entityType: DispatchOrderDetailEntity
})
export class DispatchOrderDetailRepository extends BefRepository<DispatchOrderDetailEntity> {
    public name = 'DispatchOrderDetailRepository';

    public proxy: DispatchOrderDetailProxy;
    @NgVariable({
        mapping: 'productionLineCode',
        originalDataType: 'String',
        category: "remote"
    })
    public productionLineCode: any;

    @NgVariable({
        mapping: 'lineid',
        originalDataType: 'String',
        category: "remote"
    })
    public lineid: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DispatchOrderDetailProxy, null);
    }
}