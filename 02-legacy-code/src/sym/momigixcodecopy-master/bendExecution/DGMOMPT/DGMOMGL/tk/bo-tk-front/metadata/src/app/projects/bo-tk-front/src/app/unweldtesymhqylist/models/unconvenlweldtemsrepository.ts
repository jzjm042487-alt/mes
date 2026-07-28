
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { UnconvenlWeldTemsEntity } from './entities/unconvenlweldtemsentity';

import { UnconvenlWeldTemsProxy } from './unconvenlweldtemsproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/unweldtesymhqylist_frm',
    entityType: UnconvenlWeldTemsEntity
})
export class UnconvenlWeldTemsRepository extends BefRepository<UnconvenlWeldTemsEntity> {
    public name = 'UnconvenlWeldTemsRepository';

    public proxy: UnconvenlWeldTemsProxy;
    public paginationInfo = {
        UnconvenlWeldTemsEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(UnconvenlWeldTemsProxy, null);
    }
}