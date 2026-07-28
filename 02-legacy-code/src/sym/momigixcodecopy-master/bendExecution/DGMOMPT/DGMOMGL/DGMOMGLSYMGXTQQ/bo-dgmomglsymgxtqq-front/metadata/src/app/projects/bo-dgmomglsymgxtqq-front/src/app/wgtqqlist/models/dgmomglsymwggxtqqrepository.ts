
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMWGGXTQQEntity } from './entities/dgmomglsymwggxtqqentity';

import { DGMOMGLSYMWGGXTQQProxy } from './dgmomglsymwggxtqqproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/wgtqqlist_frm',
    entityType: DGMOMGLSYMWGGXTQQEntity
})
export class DGMOMGLSYMWGGXTQQRepository extends BefRepository<DGMOMGLSYMWGGXTQQEntity> {
    public name = 'DGMOMGLSYMWGGXTQQRepository';

    public proxy: DGMOMGLSYMWGGXTQQProxy;
    public paginationInfo = {
        DGMOMGLSYMWGGXTQQEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMWGGXTQQProxy, null);
    }
}