
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYMJGLEntity } from './entities/dgmomglhqymjglentity';

import { DGMOMGLHQYMJGLProxy } from './dgmomglhqymjglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomhqymgglist_frm',
    entityType: DGMOMGLHQYMJGLEntity
})
export class DGMOMGLHQYMJGLRepository extends BefRepository<DGMOMGLHQYMJGLEntity> {
    public name = 'DGMOMGLHQYMJGLRepository';

    public proxy: DGMOMGLHQYMJGLProxy;
    public paginationInfo = {
        DGMOMGLHQYMJGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYMJGLProxy, null);
    }
}