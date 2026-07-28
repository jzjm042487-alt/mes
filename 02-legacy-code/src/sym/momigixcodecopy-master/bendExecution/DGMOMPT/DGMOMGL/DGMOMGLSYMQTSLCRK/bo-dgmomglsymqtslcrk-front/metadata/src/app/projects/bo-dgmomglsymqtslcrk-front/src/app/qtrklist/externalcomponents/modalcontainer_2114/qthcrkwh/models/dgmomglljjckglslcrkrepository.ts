
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKEntity } from './entities/dgmomglljjckglslcrkentity';

import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKProxy } from './dgmomglljjckglslcrkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/qthcrkwh_frm',
    entityType: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKEntity
})
export class Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKRepository extends BefRepository<Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKEntity> {
    public name = 'Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKRepository';

    public proxy: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKProxy;
    @NgVariable({
        mapping: 'iscopy',
        originalDataType: 'String',
        category: "remote"
    })
    public iscopy: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLSLCRKProxy, null);
    }
}