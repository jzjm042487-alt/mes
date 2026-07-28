
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYSYMCJGXWHEntity } from './entities/dgmomglhqysymcjgxwhentity';

import { DGMOMGLHQYSYMCJGXWHProxy } from './dgmomglhqysymcjgxwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/workshoppromainwh_frm',
    entityType: DGMOMGLHQYSYMCJGXWHEntity
})
export class DGMOMGLHQYSYMCJGXWHRepository extends BefRepository<DGMOMGLHQYSYMCJGXWHEntity> {
    public name = 'DGMOMGLHQYSYMCJGXWHRepository';

    public proxy: DGMOMGLHQYSYMCJGXWHProxy;
    public paginationInfo = {
        DGMOMGLHQYSYMCJGXWHEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYSYMCJGXWHProxy, null);
    }
}