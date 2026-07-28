
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMLJCRKBBEntity } from './entities/dgmomglsymljcrkbbentity';

import { DGMOMGLSYMLJCRKBBProxy } from './dgmomglsymljcrkbbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/partslistinventory_frm',
    entityType: DGMOMGLSYMLJCRKBBEntity
})
export class DGMOMGLSYMLJCRKBBRepository extends BefRepository<DGMOMGLSYMLJCRKBBEntity> {
    public name = 'DGMOMGLSYMLJCRKBBRepository';

    public proxy: DGMOMGLSYMLJCRKBBProxy;
    public paginationInfo = {
        DGMOMGLSYMLJCRKBBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMLJCRKBBProxy, null);
    }
}