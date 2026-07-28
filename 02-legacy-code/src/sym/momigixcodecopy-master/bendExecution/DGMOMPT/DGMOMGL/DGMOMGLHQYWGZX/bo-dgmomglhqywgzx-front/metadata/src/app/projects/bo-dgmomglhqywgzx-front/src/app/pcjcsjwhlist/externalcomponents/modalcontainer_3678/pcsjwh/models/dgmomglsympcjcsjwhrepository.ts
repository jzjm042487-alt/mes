
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHEntity } from './entities/dgmomglsympcjcsjwhentity';

import { Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHProxy } from './dgmomglsympcjcsjwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/pcsjwh_frm',
    entityType: Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHEntity
})
export class Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHRepository extends BefRepository<Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHEntity> {
    public name = 'Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHRepository';

    public proxy: Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHProxy, null);
    }
}