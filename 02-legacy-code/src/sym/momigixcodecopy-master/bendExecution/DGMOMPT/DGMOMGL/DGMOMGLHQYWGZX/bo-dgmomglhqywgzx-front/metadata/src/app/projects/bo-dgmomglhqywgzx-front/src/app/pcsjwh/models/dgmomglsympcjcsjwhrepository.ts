
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMPCJCSJWHEntity } from './entities/dgmomglsympcjcsjwhentity';

import { DGMOMGLSYMPCJCSJWHProxy } from './dgmomglsympcjcsjwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/pcsjwh_frm',
    entityType: DGMOMGLSYMPCJCSJWHEntity
})
export class DGMOMGLSYMPCJCSJWHRepository extends BefRepository<DGMOMGLSYMPCJCSJWHEntity> {
    public name = 'DGMOMGLSYMPCJCSJWHRepository';

    public proxy: DGMOMGLSYMPCJCSJWHProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMPCJCSJWHProxy, null);
    }
}