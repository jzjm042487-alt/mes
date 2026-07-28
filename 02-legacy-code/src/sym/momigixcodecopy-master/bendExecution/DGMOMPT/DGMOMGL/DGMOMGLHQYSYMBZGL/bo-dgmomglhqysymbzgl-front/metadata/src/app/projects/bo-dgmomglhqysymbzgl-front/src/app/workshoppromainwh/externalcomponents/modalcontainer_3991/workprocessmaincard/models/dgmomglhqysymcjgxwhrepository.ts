
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHEntity } from './entities/dgmomglhqysymcjgxwhentity';

import { Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHProxy } from './dgmomglhqysymcjgxwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/workprocessmaincard_frm',
    entityType: Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHEntity
})
export class Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHRepository extends BefRepository<Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHEntity> {
    public name = 'Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHRepository';

    public proxy: Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHProxy, null);
    }
}