
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBEntity } from './entities/dgmomglsymljcrkbbentity';

import { Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBProxy } from './dgmomglsymljcrkbbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/inventoryinquiry_frm',
    entityType: Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBEntity
})
export class Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBRepository extends BefRepository<Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBEntity> {
    public name = 'Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBRepository';

    public proxy: Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBProxy;
    public paginationInfo = {
        Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Externalcontainer6689inventoryinquiryDGMOMGLSYMLJCRKBBProxy, null);
    }
}