
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZEntity } from './entities/dgmomglhqyjxpzentity';

import { Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZProxy } from './dgmomglhqyjxpzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/performanceallocationwh_frm',
    entityType: Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZEntity
})
export class Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZRepository extends BefRepository<Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZEntity> {
    public name = 'Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZRepository';

    public proxy: Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZProxy, null);
    }
}