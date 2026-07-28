
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKEntity } from './entities/dgmomglljjckglslcrkentity';

import { Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKProxy } from './dgmomglljjckglslcrkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/qthcview_frm',
    entityType: Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKEntity
})
export class Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKRepository extends BefRepository<Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKEntity> {
    public name = 'Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKRepository';

    public proxy: Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer3191qthcviewDGMOMGLLJJCKGLSLCRKProxy, null);
    }
}