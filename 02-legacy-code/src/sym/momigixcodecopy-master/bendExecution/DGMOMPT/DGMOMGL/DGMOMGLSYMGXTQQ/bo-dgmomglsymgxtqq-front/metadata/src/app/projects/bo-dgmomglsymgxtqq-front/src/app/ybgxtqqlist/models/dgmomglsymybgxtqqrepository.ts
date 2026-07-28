
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMYBGXTQQEntity } from './entities/dgmomglsymybgxtqqentity';

import { DGMOMGLSYMYBGXTQQProxy } from './dgmomglsymybgxtqqproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ybgxtqqlist_frm',
    entityType: DGMOMGLSYMYBGXTQQEntity
})
export class DGMOMGLSYMYBGXTQQRepository extends BefRepository<DGMOMGLSYMYBGXTQQEntity> {
    public name = 'DGMOMGLSYMYBGXTQQRepository';

    public proxy: DGMOMGLSYMYBGXTQQProxy;
    public paginationInfo = {
        DGMOMGLSYMYBGXTQQEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMYBGXTQQProxy, null);
    }
}