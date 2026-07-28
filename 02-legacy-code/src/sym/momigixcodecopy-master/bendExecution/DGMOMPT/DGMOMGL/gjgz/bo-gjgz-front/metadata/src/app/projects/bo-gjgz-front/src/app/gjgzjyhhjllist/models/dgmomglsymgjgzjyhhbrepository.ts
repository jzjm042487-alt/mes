
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMGJGZJYHHBEntity } from './entities/dgmomglsymgjgzjyhhbentity';

import { DGMOMGLSYMGJGZJYHHBProxy } from './dgmomglsymgjgzjyhhbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gjgzjyhhjllist_frm',
    entityType: DGMOMGLSYMGJGZJYHHBEntity
})
export class DGMOMGLSYMGJGZJYHHBRepository extends BefRepository<DGMOMGLSYMGJGZJYHHBEntity> {
    public name = 'DGMOMGLSYMGJGZJYHHBRepository';

    public proxy: DGMOMGLSYMGJGZJYHHBProxy;
    public paginationInfo = {
        DGMOMGLSYMGJGZJYHHBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMGJGZJYHHBProxy, null);
    }
}