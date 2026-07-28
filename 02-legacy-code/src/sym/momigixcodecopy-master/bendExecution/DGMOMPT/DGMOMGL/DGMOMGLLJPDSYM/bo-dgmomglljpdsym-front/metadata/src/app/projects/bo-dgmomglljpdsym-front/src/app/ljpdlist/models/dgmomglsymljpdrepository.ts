
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMLJPDEntity } from './entities/dgmomglsymljpdentity';

import { DGMOMGLSYMLJPDProxy } from './dgmomglsymljpdproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljpdlist_frm',
    entityType: DGMOMGLSYMLJPDEntity
})
export class DGMOMGLSYMLJPDRepository extends BefRepository<DGMOMGLSYMLJPDEntity> {
    public name = 'DGMOMGLSYMLJPDRepository';

    public proxy: DGMOMGLSYMLJPDProxy;
    public paginationInfo = {
        DGMOMGLSYMLJPDEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMLJPDProxy, null);
    }
}