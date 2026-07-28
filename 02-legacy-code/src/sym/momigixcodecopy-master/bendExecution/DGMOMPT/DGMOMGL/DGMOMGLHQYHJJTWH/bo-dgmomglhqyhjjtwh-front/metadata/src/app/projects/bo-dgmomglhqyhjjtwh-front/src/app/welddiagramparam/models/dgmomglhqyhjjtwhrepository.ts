
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYHJJTWHEntity } from './entities/dgmomglhqyhjjtwhentity';

import { DGMOMGLHQYHJJTWHProxy } from './dgmomglhqyhjjtwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/welddiagramparam_frm',
    entityType: DGMOMGLHQYHJJTWHEntity
})
export class DGMOMGLHQYHJJTWHRepository extends BefRepository<DGMOMGLHQYHJJTWHEntity> {
    public name = 'DGMOMGLHQYHJJTWHRepository';

    public proxy: DGMOMGLHQYHJJTWHProxy;
    public paginationInfo = {
        DGMOMGLHQYHJJTWHEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYHJJTWHProxy, null);
    }
}