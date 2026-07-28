
import { Injector } from '@farris/mobile-devkit';
import { BefRepository, VariablePropMeta } from '@farris/mobile-bef';
import { DispatchOrderDetailEntity } from './entities/dispatchorderdetailentity.entity';

import { DispatchOrderDetailProxy } from './model.proxy';

export class ModelRepository extends BefRepository<DispatchOrderDetailEntity> {
    public name = 'DispatchOrderDetailRepository';

    public apiProxyType = DispatchOrderDetailProxy;
    public entityType = DispatchOrderDetailEntity;
    public paginationInfo = {
        pageSize: 0
    };
    @VariablePropMeta({
        mapping: 'productionLineCode'
    })
    public productionLineCode: string;
    
    @VariablePropMeta({
        mapping: 'lineid'
    })
    public lineid: string;
    
    constructor(injector: Injector) {
        super(injector);
        this.init();
    }
}