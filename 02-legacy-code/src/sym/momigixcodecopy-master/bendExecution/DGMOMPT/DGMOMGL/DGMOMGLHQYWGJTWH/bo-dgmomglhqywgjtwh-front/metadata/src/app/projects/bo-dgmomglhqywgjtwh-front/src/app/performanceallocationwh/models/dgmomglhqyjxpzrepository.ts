
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYJXPZEntity } from './entities/dgmomglhqyjxpzentity';

import { DGMOMGLHQYJXPZProxy } from './dgmomglhqyjxpzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/performanceallocationwh_frm',
    entityType: DGMOMGLHQYJXPZEntity
})
export class DGMOMGLHQYJXPZRepository extends BefRepository<DGMOMGLHQYJXPZEntity> {
    public name = 'DGMOMGLHQYJXPZRepository';

    public proxy: DGMOMGLHQYJXPZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYJXPZProxy, null);
    }
}