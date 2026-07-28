
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDEntity } from './entities/dgmomglsymljpdentity';

import { Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDProxy } from './dgmomglsymljpdproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljpdrwwh_frm',
    entityType: Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDEntity
})
export class Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDRepository extends BefRepository<Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDEntity> {
    public name = 'Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDRepository';

    public proxy: Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDProxy;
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
        this.proxy = injector.get(Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDProxy, null);
    }
}