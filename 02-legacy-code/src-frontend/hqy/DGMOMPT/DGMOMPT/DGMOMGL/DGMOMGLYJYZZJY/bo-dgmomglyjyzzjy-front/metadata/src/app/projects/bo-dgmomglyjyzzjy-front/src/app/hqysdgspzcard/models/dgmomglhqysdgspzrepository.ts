
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYSDGSPZEntity } from './entities/dgmomglhqysdgspzentity';

import { DGMOMGLHQYSDGSPZProxy } from './dgmomglhqysdgspzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/hqysdgspzcard_frm',
    entityType: DGMOMGLHQYSDGSPZEntity
})
export class DGMOMGLHQYSDGSPZRepository extends BefRepository<DGMOMGLHQYSDGSPZEntity> {
    public name = 'DGMOMGLHQYSDGSPZRepository';

    public proxy: DGMOMGLHQYSDGSPZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYSDGSPZProxy, null);
    }
}