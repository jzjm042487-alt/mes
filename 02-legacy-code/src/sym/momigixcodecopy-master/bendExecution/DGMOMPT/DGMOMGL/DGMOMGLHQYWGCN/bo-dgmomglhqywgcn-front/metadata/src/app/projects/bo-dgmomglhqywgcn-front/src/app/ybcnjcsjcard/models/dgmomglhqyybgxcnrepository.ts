
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYYBGXCNEntity } from './entities/dgmomglhqyybgxcnentity';

import { DGMOMGLHQYYBGXCNProxy } from './dgmomglhqyybgxcnproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ybcnjcsjcard_frm',
    entityType: DGMOMGLHQYYBGXCNEntity
})
export class DGMOMGLHQYYBGXCNRepository extends BefRepository<DGMOMGLHQYYBGXCNEntity> {
    public name = 'DGMOMGLHQYYBGXCNRepository';

    public proxy: DGMOMGLHQYYBGXCNProxy;
    public paginationInfo = {
        DGMOMGLHQYYBGXCNEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYYBGXCNProxy, null);
    }
}