
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMSTJLBEntity } from './entities/dgmomglsymstjlbentity';

import { DGMOMGLSYMSTJLBProxy } from './dgmomglsymstjlbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/tkstjllist_frm',
    entityType: DGMOMGLSYMSTJLBEntity
})
export class DGMOMGLSYMSTJLBRepository extends BefRepository<DGMOMGLSYMSTJLBEntity> {
    public name = 'DGMOMGLSYMSTJLBRepository';

    public proxy: DGMOMGLSYMSTJLBProxy;
    public paginationInfo = {
        DGMOMGLSYMSTJLBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMSTJLBProxy, null);
    }
}