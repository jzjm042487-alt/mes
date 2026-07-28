
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHCDYEntity } from './entities/dgmomglhcdyentity';

import { DGMOMGLHCDYProxy } from './dgmomglhcdyproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/weldmatesubstitut_frm',
    entityType: DGMOMGLHCDYEntity
})
export class DGMOMGLHCDYRepository extends BefRepository<DGMOMGLHCDYEntity> {
    public name = 'DGMOMGLHCDYRepository';

    public proxy: DGMOMGLHCDYProxy;
    public paginationInfo = {
        DGMOMGLHCDYEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHCDYProxy, null);
    }
}