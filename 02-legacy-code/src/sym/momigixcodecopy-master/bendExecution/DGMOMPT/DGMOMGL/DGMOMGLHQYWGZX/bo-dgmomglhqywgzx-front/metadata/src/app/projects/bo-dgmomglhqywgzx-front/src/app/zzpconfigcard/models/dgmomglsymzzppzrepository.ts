
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMZZPPZEntity } from './entities/dgmomglsymzzppzentity';

import { DGMOMGLSYMZZPPZProxy } from './dgmomglsymzzppzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/zzpconfigcard_frm',
    entityType: DGMOMGLSYMZZPPZEntity
})
export class DGMOMGLSYMZZPPZRepository extends BefRepository<DGMOMGLSYMZZPPZEntity> {
    public name = 'DGMOMGLSYMZZPPZRepository';

    public proxy: DGMOMGLSYMZZPPZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMZZPPZProxy, null);
    }
}