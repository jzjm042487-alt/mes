
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYEntity } from './entities/dgmomglyjyzzjyentity';

import { Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYProxy } from './dgmomglyjyzzjyproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromt_frm',
    entityType: Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYEntity
})
export class Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYRepository extends BefRepository<Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYEntity> {
    public name = 'Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYRepository';

    public proxy: Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer3371dgmomglyjyzzjyfromtDGMOMGLYJYZZJYProxy, null);
    }
}