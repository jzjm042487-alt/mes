
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMGJGZJCXXBEntity } from './entities/dgmomglsymgjgzjcxxbentity';

import { DGMOMGLSYMGJGZJCXXBProxy } from './dgmomglsymgjgzjcxxbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gjgzjcxxlist_frm',
    entityType: DGMOMGLSYMGJGZJCXXBEntity
})
export class DGMOMGLSYMGJGZJCXXBRepository extends BefRepository<DGMOMGLSYMGJGZJCXXBEntity> {
    public name = 'DGMOMGLSYMGJGZJCXXBRepository';

    public proxy: DGMOMGLSYMGJGZJCXXBProxy;
    public paginationInfo = {
        DGMOMGLSYMGJGZJCXXBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMGJGZJCXXBProxy, null);
    }
}