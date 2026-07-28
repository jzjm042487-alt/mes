
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMLJPDEntity } from './entities/dgmomglsymljpdentity';

import { DGMOMGLSYMLJPDProxy } from './dgmomglsymljpdproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljpdrwwh_frm',
    entityType: DGMOMGLSYMLJPDEntity
})
export class DGMOMGLSYMLJPDRepository extends BefRepository<DGMOMGLSYMLJPDEntity> {
    public name = 'DGMOMGLSYMLJPDRepository';

    public proxy: DGMOMGLSYMLJPDProxy;
    @NgVariable({
        mapping: 'ckId',
        originalDataType: 'String',
        category: "remote"
    })
    public ckId: any;

    @NgVariable({
        mapping: 'kqId',
        originalDataType: 'String',
        category: "remote"
    })
    public kqId: any;

    @NgVariable({
        mapping: 'hwId',
        originalDataType: 'String',
        category: "remote"
    })
    public hwId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMLJPDProxy, null);
    }
}