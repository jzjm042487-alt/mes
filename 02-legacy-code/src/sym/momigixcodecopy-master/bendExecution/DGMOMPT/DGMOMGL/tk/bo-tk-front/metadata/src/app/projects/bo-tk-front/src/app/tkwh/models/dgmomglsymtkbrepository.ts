
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMTKBEntity } from './entities/dgmomglsymtkbentity';

import { DGMOMGLSYMTKBProxy } from './dgmomglsymtkbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/tkwh_frm',
    entityType: DGMOMGLSYMTKBEntity
})
export class DGMOMGLSYMTKBRepository extends BefRepository<DGMOMGLSYMTKBEntity> {
    public name = 'DGMOMGLSYMTKBRepository';

    public proxy: DGMOMGLSYMTKBProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMTKBProxy, null);
    }
}