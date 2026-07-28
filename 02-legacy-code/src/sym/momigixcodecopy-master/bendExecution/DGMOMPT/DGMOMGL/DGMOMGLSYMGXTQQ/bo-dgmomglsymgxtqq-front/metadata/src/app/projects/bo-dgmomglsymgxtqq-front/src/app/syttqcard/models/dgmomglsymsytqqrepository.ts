
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMSYTQQEntity } from './entities/dgmomglsymsytqqentity';

import { DGMOMGLSYMSYTQQProxy } from './dgmomglsymsytqqproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/syttqcard_frm',
    entityType: DGMOMGLSYMSYTQQEntity
})
export class DGMOMGLSYMSYTQQRepository extends BefRepository<DGMOMGLSYMSYTQQEntity> {
    public name = 'DGMOMGLSYMSYTQQRepository';

    public proxy: DGMOMGLSYMSYTQQProxy;
    public paginationInfo = {
        DGMOMGLSYMSYTQQEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMSYTQQProxy, null);
    }
}