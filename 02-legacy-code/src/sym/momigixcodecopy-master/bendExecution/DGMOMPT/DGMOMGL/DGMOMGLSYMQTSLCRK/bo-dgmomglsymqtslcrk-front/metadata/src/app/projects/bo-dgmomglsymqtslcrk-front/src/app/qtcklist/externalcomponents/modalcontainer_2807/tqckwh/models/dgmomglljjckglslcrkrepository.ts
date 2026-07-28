
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKEntity } from './entities/dgmomglljjckglslcrkentity';

import { Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKProxy } from './dgmomglljjckglslcrkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/tqckwh_frm',
    entityType: Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKEntity
})
export class Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKRepository extends BefRepository<Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKEntity> {
    public name = 'Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKRepository';

    public proxy: Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKProxy;
    @NgVariable({
        mapping: 'ckId',
        originalDataType: 'String',
        category: "remote"
    })
    public ckId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKProxy, null);
    }
}