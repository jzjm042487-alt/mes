
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHEntity } from './entities/dgmomglhqyhjjtwhentity';

import { Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHProxy } from './dgmomglhqyhjjtwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/welddiagramparamwh_frm',
    entityType: Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHEntity
})
export class Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHRepository extends BefRepository<Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHEntity> {
    public name = 'Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHRepository';

    public proxy: Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer0668welddiagramparamwhDGMOMGLHQYHJJTWHProxy, null);
    }
}