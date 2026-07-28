
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMHJGLEntity } from './entities/dgmomglsymhjglentity';

import { DGMOMGLSYMHJGLProxy } from './dgmomglsymhjglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymhjgl_frm',
    entityType: DGMOMGLSYMHJGLEntity
})
export class DGMOMGLSYMHJGLRepository extends BefRepository<DGMOMGLSYMHJGLEntity> {
    public name = 'DGMOMGLSYMHJGLRepository';

    public proxy: DGMOMGLSYMHJGLProxy;
    public paginationInfo = {
        DGMOMGLSYMHJGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMHJGLProxy, null);
    }
}