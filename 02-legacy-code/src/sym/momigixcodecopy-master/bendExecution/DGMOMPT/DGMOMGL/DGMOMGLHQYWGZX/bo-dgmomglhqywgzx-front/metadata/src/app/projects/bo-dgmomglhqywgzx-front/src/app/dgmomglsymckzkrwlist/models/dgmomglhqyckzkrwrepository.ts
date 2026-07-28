
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYCKZKRWEntity } from './entities/dgmomglhqyckzkrwentity';

import { DGMOMGLHQYCKZKRWProxy } from './dgmomglhqyckzkrwproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymckzkrwlist_frm',
    entityType: DGMOMGLHQYCKZKRWEntity
})
export class DGMOMGLHQYCKZKRWRepository extends BefRepository<DGMOMGLHQYCKZKRWEntity> {
    public name = 'DGMOMGLHQYCKZKRWRepository';

    public proxy: DGMOMGLHQYCKZKRWProxy;
    public paginationInfo = {
        DGMOMGLHQYCKZKRWEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYCKZKRWProxy, null);
    }
}