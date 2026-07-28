
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMRCLGXTQQEntity } from './entities/dgmomglsymrclgxtqqentity';

import { DGMOMGLSYMRCLGXTQQProxy } from './dgmomglsymrclgxtqqproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/rclgxtqqlist_frm',
    entityType: DGMOMGLSYMRCLGXTQQEntity
})
export class DGMOMGLSYMRCLGXTQQRepository extends BefRepository<DGMOMGLSYMRCLGXTQQEntity> {
    public name = 'DGMOMGLSYMRCLGXTQQRepository';

    public proxy: DGMOMGLSYMRCLGXTQQProxy;
    public paginationInfo = {
        DGMOMGLSYMRCLGXTQQEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMRCLGXTQQProxy, null);
    }
}