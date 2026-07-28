
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYJCGXTQQEntity } from './entities/dgmomglhqyjcgxtqqentity';

import { DGMOMGLHQYJCGXTQQProxy } from './dgmomglhqyjcgxtqqproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/jcgxttqwh_frm',
    entityType: DGMOMGLHQYJCGXTQQEntity
})
export class DGMOMGLHQYJCGXTQQRepository extends BefRepository<DGMOMGLHQYJCGXTQQEntity> {
    public name = 'DGMOMGLHQYJCGXTQQRepository';

    public proxy: DGMOMGLHQYJCGXTQQProxy;
    public paginationInfo = {
        DGMOMGLHQYJCGXTQQEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYJCGXTQQProxy, null);
    }
}