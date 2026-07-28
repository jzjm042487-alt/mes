
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYWGCNEntity } from './entities/dgmomglhqywgcnentity';

import { DGMOMGLHQYWGCNProxy } from './dgmomglhqywgcnproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqywgcnlist_frm',
    entityType: DGMOMGLHQYWGCNEntity
})
export class DGMOMGLHQYWGCNRepository extends BefRepository<DGMOMGLHQYWGCNEntity> {
    public name = 'DGMOMGLHQYWGCNRepository';

    public proxy: DGMOMGLHQYWGCNProxy;
    public paginationInfo = {
        DGMOMGLHQYWGCNEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYWGCNProxy, null);
    }
}