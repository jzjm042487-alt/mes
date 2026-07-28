
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMYDYSZEntity } from './entities/dgmomglsymydyszentity';

import { DGMOMGLSYMYDYSZProxy } from './dgmomglsymydyszproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ydyszlist_frm',
    entityType: DGMOMGLSYMYDYSZEntity
})
export class DGMOMGLSYMYDYSZRepository extends BefRepository<DGMOMGLSYMYDYSZEntity> {
    public name = 'DGMOMGLSYMYDYSZRepository';

    public proxy: DGMOMGLSYMYDYSZProxy;
    public paginationInfo = {
        DGMOMGLSYMYDYSZEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMYDYSZProxy, null);
    }
}