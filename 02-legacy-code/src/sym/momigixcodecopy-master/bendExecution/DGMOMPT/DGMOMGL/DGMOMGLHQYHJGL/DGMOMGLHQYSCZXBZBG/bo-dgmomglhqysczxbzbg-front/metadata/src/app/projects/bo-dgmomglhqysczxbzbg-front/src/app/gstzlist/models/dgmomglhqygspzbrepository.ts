
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYGSPZBEntity } from './entities/dgmomglhqygspzbentity';

import { DGMOMGLHQYGSPZBProxy } from './dgmomglhqygspzbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gstzlist_frm',
    entityType: DGMOMGLHQYGSPZBEntity
})
export class DGMOMGLHQYGSPZBRepository extends BefRepository<DGMOMGLHQYGSPZBEntity> {
    public name = 'DGMOMGLHQYGSPZBRepository';

    public proxy: DGMOMGLHQYGSPZBProxy;
    public paginationInfo = {
        DGMOMGLHQYGSPZBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYGSPZBProxy, null);
    }
}