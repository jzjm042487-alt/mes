
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMXZRYEntity } from './entities/dgmomglsymxzryentity';

import { DGMOMGLSYMXZRYProxy } from './dgmomglsymxzryproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymxzrylist_frm',
    entityType: DGMOMGLSYMXZRYEntity
})
export class DGMOMGLSYMXZRYRepository extends BefRepository<DGMOMGLSYMXZRYEntity> {
    public name = 'DGMOMGLSYMXZRYRepository';

    public proxy: DGMOMGLSYMXZRYProxy;
    public paginationInfo = {
        DGMOMGLSYMXZRYEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMXZRYProxy, null);
    }
}