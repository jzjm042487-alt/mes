
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYBLCNEntity } from './entities/dgmomglhqyblcnentity';

import { DGMOMGLHQYBLCNProxy } from './dgmomglhqyblcnproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyblcnlist_frm',
    entityType: DGMOMGLHQYBLCNEntity
})
export class DGMOMGLHQYBLCNRepository extends BefRepository<DGMOMGLHQYBLCNEntity> {
    public name = 'DGMOMGLHQYBLCNRepository';

    public proxy: DGMOMGLHQYBLCNProxy;
    public paginationInfo = {
        DGMOMGLHQYBLCNEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYBLCNProxy, null);
    }
}