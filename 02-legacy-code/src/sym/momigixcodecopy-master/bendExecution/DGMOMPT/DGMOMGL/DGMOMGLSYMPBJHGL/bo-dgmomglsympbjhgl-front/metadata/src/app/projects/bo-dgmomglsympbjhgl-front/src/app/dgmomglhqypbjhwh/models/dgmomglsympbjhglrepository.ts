
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMPBJHGLEntity } from './entities/dgmomglsympbjhglentity';

import { DGMOMGLSYMPBJHGLProxy } from './dgmomglsympbjhglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqypbjhwh_frm',
    entityType: DGMOMGLSYMPBJHGLEntity
})
export class DGMOMGLSYMPBJHGLRepository extends BefRepository<DGMOMGLSYMPBJHGLEntity> {
    public name = 'DGMOMGLSYMPBJHGLRepository';

    public proxy: DGMOMGLSYMPBJHGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMPBJHGLProxy, null);
    }
}