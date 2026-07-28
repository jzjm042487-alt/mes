
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZEntity } from './entities/dgmomglsymydyszentity';

import { Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZProxy } from './dgmomglsymydyszproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ydyszwh_frm',
    entityType: Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZEntity
})
export class Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZRepository extends BefRepository<Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZEntity> {
    public name = 'Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZRepository';

    public proxy: Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZProxy, null);
    }
}