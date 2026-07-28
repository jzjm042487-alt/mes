
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKEntity } from './entities/dgmomglljjckglslcrkentity';

import { Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKProxy } from './dgmomglljjckglslcrkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/qthcview_frm',
    entityType: Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKEntity
})
export class Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKRepository extends BefRepository<Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKEntity> {
    public name = 'Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKRepository';

    public proxy: Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKProxy, null);
    }
}