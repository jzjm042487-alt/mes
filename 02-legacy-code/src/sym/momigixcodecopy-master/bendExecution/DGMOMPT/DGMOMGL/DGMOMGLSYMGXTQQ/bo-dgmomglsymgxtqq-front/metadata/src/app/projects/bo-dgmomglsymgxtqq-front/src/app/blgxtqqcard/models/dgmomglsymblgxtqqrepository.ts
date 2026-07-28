
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMBLGXTQQEntity } from './entities/dgmomglsymblgxtqqentity';

import { DGMOMGLSYMBLGXTQQProxy } from './dgmomglsymblgxtqqproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/blgxtqqcard_frm',
    entityType: DGMOMGLSYMBLGXTQQEntity
})
export class DGMOMGLSYMBLGXTQQRepository extends BefRepository<DGMOMGLSYMBLGXTQQEntity> {
    public name = 'DGMOMGLSYMBLGXTQQRepository';

    public proxy: DGMOMGLSYMBLGXTQQProxy;
    public paginationInfo = {
        DGMOMGLSYMBLGXTQQEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMBLGXTQQProxy, null);
    }
}