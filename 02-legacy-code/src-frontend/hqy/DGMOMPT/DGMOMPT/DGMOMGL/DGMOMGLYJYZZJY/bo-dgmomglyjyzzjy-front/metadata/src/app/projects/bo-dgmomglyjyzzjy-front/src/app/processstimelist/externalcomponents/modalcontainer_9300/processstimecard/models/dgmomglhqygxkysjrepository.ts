
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJEntity } from './entities/dgmomglhqygxkysjentity';

import { Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJProxy } from './dgmomglhqygxkysjproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/processstimecard_frm',
    entityType: Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJEntity
})
export class Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJRepository extends BefRepository<Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJEntity> {
    public name = 'Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJRepository';

    public proxy: Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer9300processstimecardDGMOMGLHQYGXKYSJProxy, null);
    }
}