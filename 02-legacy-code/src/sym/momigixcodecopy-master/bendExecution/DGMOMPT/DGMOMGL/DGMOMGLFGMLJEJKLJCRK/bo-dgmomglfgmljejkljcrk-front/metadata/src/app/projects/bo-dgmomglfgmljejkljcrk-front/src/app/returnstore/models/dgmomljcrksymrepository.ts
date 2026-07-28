
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMLJCRKSYMEntity } from './entities/dgmomljcrksymentity';

import { DGMOMLJCRKSYMProxy } from './dgmomljcrksymproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/returnstore_frm',
    entityType: DGMOMLJCRKSYMEntity
})
export class DGMOMLJCRKSYMRepository extends BefRepository<DGMOMLJCRKSYMEntity> {
    public name = 'DGMOMLJCRKSYMRepository';

    public proxy: DGMOMLJCRKSYMProxy;
    public paginationInfo = {
        DGMOMLJCRKSYMEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMLJCRKSYMProxy, null);
    }
}