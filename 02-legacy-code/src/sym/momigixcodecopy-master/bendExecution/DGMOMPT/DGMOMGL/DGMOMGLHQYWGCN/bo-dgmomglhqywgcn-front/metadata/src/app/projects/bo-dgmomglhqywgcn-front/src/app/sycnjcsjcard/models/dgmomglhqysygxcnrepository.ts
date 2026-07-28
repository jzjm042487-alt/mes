
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYSYGXCNEntity } from './entities/dgmomglhqysygxcnentity';

import { DGMOMGLHQYSYGXCNProxy } from './dgmomglhqysygxcnproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/sycnjcsjcard_frm',
    entityType: DGMOMGLHQYSYGXCNEntity
})
export class DGMOMGLHQYSYGXCNRepository extends BefRepository<DGMOMGLHQYSYGXCNEntity> {
    public name = 'DGMOMGLHQYSYGXCNRepository';

    public proxy: DGMOMGLHQYSYGXCNProxy;
    public paginationInfo = {
        DGMOMGLHQYSYGXCNEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYSYGXCNProxy, null);
    }
}