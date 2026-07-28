
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMWTQDFKEntity } from './entities/dgmomglsymwtqdfkentity';

import { DGMOMGLSYMWTQDFKProxy } from './dgmomglsymwtqdfkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqywtqdfklist_frm',
    entityType: DGMOMGLSYMWTQDFKEntity
})
export class DGMOMGLSYMWTQDFKRepository extends BefRepository<DGMOMGLSYMWTQDFKEntity> {
    public name = 'DGMOMGLSYMWTQDFKRepository';

    public proxy: DGMOMGLSYMWTQDFKProxy;
    public paginationInfo = {
        DGMOMGLSYMWTQDFKEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMWTQDFKProxy, null);
    }
}