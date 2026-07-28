
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLLJJCKGLSLCRKEntity } from './entities/dgmomglljjckglslcrkentity';

import { DGMOMGLLJJCKGLSLCRKProxy } from './dgmomglljjckglslcrkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/qthcview_frm',
    entityType: DGMOMGLLJJCKGLSLCRKEntity
})
export class DGMOMGLLJJCKGLSLCRKRepository extends BefRepository<DGMOMGLLJJCKGLSLCRKEntity> {
    public name = 'DGMOMGLLJJCKGLSLCRKRepository';

    public proxy: DGMOMGLLJJCKGLSLCRKProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLLJJCKGLSLCRKProxy, null);
    }
}