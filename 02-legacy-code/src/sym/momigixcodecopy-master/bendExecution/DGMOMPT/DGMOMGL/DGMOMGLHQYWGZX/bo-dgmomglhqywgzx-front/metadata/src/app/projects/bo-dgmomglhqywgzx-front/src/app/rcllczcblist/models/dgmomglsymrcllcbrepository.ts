
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMRCLLCBEntity } from './entities/dgmomglsymrcllcbentity';

import { DGMOMGLSYMRCLLCBProxy } from './dgmomglsymrcllcbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/rcllczcblist_frm',
    entityType: DGMOMGLSYMRCLLCBEntity
})
export class DGMOMGLSYMRCLLCBRepository extends BefRepository<DGMOMGLSYMRCLLCBEntity> {
    public name = 'DGMOMGLSYMRCLLCBRepository';

    public proxy: DGMOMGLSYMRCLLCBProxy;
    public paginationInfo = {
        DGMOMGLSYMRCLLCBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMRCLLCBProxy, null);
    }
}