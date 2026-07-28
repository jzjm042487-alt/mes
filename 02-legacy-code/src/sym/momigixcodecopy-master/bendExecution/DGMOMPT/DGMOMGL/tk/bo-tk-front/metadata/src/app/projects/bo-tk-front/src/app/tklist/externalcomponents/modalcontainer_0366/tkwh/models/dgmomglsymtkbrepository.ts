
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer0366tkwhDGMOMGLSYMTKBEntity } from './entities/dgmomglsymtkbentity';

import { Modalcontainer0366tkwhDGMOMGLSYMTKBProxy } from './dgmomglsymtkbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/tkwh_frm',
    entityType: Modalcontainer0366tkwhDGMOMGLSYMTKBEntity
})
export class Modalcontainer0366tkwhDGMOMGLSYMTKBRepository extends BefRepository<Modalcontainer0366tkwhDGMOMGLSYMTKBEntity> {
    public name = 'Modalcontainer0366tkwhDGMOMGLSYMTKBRepository';

    public proxy: Modalcontainer0366tkwhDGMOMGLSYMTKBProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer0366tkwhDGMOMGLSYMTKBProxy, null);
    }
}