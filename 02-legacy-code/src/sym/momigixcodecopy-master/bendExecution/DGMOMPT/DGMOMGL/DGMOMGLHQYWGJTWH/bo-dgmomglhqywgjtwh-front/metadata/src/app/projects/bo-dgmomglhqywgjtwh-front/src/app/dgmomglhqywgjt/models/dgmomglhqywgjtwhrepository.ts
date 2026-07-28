
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYWGJTWHEntity } from './entities/dgmomglhqywgjtwhentity';

import { DGMOMGLHQYWGJTWHProxy } from './dgmomglhqywgjtwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqywgjt_frm',
    entityType: DGMOMGLHQYWGJTWHEntity
})
export class DGMOMGLHQYWGJTWHRepository extends BefRepository<DGMOMGLHQYWGJTWHEntity> {
    public name = 'DGMOMGLHQYWGJTWHRepository';

    public proxy: DGMOMGLHQYWGJTWHProxy;
    public paginationInfo = {
        DGMOMGLHQYWGJTWHEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYWGJTWHProxy, null);
    }
}