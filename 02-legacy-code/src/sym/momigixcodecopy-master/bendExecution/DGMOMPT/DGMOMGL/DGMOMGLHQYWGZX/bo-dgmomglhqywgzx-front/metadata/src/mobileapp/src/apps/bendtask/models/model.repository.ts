
import { Injector } from '@farris/mobile-devkit';
import { BefRepository, VariablePropMeta } from '@farris/mobile-bef';
import { DispatchOrderEntity } from './entities/dispatchorderentity.entity';

import { DispatchOrderProxy } from './model.proxy';

export class ModelRepository extends BefRepository<DispatchOrderEntity> {
    public name = 'DispatchOrderRepository';

    public apiProxyType = DispatchOrderProxy;
    public entityType = DispatchOrderEntity;
    public paginationInfo = {
        pageSize: 20
    };
    @VariablePropMeta({
        mapping: 'dispatcherOrderId'
    })
    public dispatcherOrderId: string;
    
    constructor(injector: Injector) {
        super(injector);
        this.init();
    }
}