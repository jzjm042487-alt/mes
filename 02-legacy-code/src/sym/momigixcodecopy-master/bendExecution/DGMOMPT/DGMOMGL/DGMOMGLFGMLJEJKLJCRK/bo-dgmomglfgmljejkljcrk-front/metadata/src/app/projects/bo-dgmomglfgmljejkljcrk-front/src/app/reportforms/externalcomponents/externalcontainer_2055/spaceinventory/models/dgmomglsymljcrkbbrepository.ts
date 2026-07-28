
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBEntity } from './entities/dgmomglsymljcrkbbentity';

import { Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBProxy } from './dgmomglsymljcrkbbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/spaceinventory_frm',
    entityType: Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBEntity
})
export class Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBRepository extends BefRepository<Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBEntity> {
    public name = 'Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBRepository';

    public proxy: Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBProxy;
    public paginationInfo = {
        Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBProxy, null);
    }
}