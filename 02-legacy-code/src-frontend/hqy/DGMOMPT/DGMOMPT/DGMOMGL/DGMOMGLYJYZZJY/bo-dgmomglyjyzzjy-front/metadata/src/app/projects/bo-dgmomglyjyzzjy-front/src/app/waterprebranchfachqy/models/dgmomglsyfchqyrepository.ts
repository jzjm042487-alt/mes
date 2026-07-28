
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYFCHQYEntity } from './entities/dgmomglsyfchqyentity';

import { DGMOMGLSYFCHQYProxy } from './dgmomglsyfchqyproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/waterprebranchfachqy_frm',
    entityType: DGMOMGLSYFCHQYEntity
})
export class DGMOMGLSYFCHQYRepository extends BefRepository<DGMOMGLSYFCHQYEntity> {
    public name = 'DGMOMGLSYFCHQYRepository';

    public proxy: DGMOMGLSYFCHQYProxy;
    public paginationInfo = {
        DGMOMGLSYFCHQYEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYFCHQYProxy, null);
    }
}