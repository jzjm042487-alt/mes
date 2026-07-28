
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYGXKYSJEntity } from './entities/dgmomglhqygxkysjentity';

import { DGMOMGLHQYGXKYSJProxy } from './dgmomglhqygxkysjproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/processstimelist_frm',
    entityType: DGMOMGLHQYGXKYSJEntity
})
export class DGMOMGLHQYGXKYSJRepository extends BefRepository<DGMOMGLHQYGXKYSJEntity> {
    public name = 'DGMOMGLHQYGXKYSJRepository';

    public proxy: DGMOMGLHQYGXKYSJProxy;
    public paginationInfo = {
        DGMOMGLHQYGXKYSJEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYGXKYSJProxy, null);
    }
}