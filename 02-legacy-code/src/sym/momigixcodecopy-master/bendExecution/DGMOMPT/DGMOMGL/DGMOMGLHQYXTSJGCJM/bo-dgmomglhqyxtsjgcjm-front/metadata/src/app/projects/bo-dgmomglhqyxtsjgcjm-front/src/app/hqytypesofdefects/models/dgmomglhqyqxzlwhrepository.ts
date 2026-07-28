
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYQXZLWHEntity } from './entities/dgmomglhqyqxzlwhentity';

import { DGMOMGLHQYQXZLWHProxy } from './dgmomglhqyqxzlwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/hqytypesofdefects_frm',
    entityType: DGMOMGLHQYQXZLWHEntity
})
export class DGMOMGLHQYQXZLWHRepository extends BefRepository<DGMOMGLHQYQXZLWHEntity> {
    public name = 'DGMOMGLHQYQXZLWHRepository';

    public proxy: DGMOMGLHQYQXZLWHProxy;
    public paginationInfo = {
        DGMOMGLHQYQXZLWHEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYQXZLWHProxy, null);
    }
}