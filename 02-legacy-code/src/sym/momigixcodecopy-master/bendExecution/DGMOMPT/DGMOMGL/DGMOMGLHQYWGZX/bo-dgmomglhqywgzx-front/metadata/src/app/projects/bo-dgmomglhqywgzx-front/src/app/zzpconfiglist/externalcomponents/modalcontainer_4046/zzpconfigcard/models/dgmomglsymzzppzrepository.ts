
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZEntity } from './entities/dgmomglsymzzppzentity';

import { Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZProxy } from './dgmomglsymzzppzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/zzpconfigcard_frm',
    entityType: Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZEntity
})
export class Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZRepository extends BefRepository<Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZEntity> {
    public name = 'Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZRepository';

    public proxy: Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZProxy, null);
    }
}