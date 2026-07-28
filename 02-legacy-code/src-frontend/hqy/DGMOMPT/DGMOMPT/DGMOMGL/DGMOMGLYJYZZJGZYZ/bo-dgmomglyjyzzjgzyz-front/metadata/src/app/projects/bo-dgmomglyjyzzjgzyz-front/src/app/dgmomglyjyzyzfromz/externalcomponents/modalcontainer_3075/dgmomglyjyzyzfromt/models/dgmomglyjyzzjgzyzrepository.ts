
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZEntity } from './entities/dgmomglyjyzzjgzyzentity';

import { Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZProxy } from './dgmomglyjyzzjgzyzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglyjyzyzfromt_frm',
    entityType: Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZEntity
})
export class Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZRepository extends BefRepository<Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZEntity> {
    public name = 'Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZRepository';

    public proxy: Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZProxy, null);
    }
}