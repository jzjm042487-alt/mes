
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBEntity } from './entities/dgmomglsymljcrkbbentity';

import { Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBProxy } from './dgmomglsymljcrkbbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/partslistinventory_frm',
    entityType: Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBEntity
})
export class Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBRepository extends BefRepository<Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBEntity> {
    public name = 'Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBRepository';

    public proxy: Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBProxy;
    public paginationInfo = {
        Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBProxy, null);
    }
}