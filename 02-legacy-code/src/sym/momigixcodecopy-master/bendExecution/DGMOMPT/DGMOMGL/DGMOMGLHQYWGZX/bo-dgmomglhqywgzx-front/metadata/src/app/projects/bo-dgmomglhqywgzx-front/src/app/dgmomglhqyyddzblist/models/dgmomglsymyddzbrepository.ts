
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMYDDZBEntity } from './entities/dgmomglsymyddzbentity';

import { DGMOMGLSYMYDDZBProxy } from './dgmomglsymyddzbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyyddzblist_frm',
    entityType: DGMOMGLSYMYDDZBEntity
})
export class DGMOMGLSYMYDDZBRepository extends BefRepository<DGMOMGLSYMYDDZBEntity> {
    public name = 'DGMOMGLSYMYDDZBRepository';

    public proxy: DGMOMGLSYMYDDZBProxy;
    public paginationInfo = {
        DGMOMGLSYMYDDZBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMYDDZBProxy, null);
    }
}