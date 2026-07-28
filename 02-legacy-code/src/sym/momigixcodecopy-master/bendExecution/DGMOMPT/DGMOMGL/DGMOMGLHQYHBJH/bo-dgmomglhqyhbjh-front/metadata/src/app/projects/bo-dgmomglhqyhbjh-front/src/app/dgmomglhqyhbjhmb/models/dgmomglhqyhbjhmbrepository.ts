
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYHBJHMBEntity } from './entities/dgmomglhqyhbjhmbentity';

import { DGMOMGLHQYHBJHMBProxy } from './dgmomglhqyhbjhmbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyhbjhmb_frm',
    entityType: DGMOMGLHQYHBJHMBEntity
})
export class DGMOMGLHQYHBJHMBRepository extends BefRepository<DGMOMGLHQYHBJHMBEntity> {
    public name = 'DGMOMGLHQYHBJHMBRepository';

    public proxy: DGMOMGLHQYHBJHMBProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYHBJHMBProxy, null);
    }
}