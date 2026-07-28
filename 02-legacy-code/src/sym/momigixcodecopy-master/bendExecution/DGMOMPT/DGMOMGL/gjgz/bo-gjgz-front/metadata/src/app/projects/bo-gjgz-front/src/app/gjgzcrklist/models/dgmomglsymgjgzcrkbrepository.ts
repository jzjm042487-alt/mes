
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMGJGZCRKBEntity } from './entities/dgmomglsymgjgzcrkbentity';

import { DGMOMGLSYMGJGZCRKBProxy } from './dgmomglsymgjgzcrkbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gjgzcrklist_frm',
    entityType: DGMOMGLSYMGJGZCRKBEntity
})
export class DGMOMGLSYMGJGZCRKBRepository extends BefRepository<DGMOMGLSYMGJGZCRKBEntity> {
    public name = 'DGMOMGLSYMGJGZCRKBRepository';

    public proxy: DGMOMGLSYMGJGZCRKBProxy;
    public paginationInfo = {
        DGMOMGLSYMGJGZCRKBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMGJGZCRKBProxy, null);
    }
}