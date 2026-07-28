
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBEntity } from './entities/dgmomglsymstjlbentity';

import { Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBProxy } from './dgmomglsymstjlbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/tkstjlmxwh_frm',
    entityType: Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBEntity
})
export class Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBRepository extends BefRepository<Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBEntity> {
    public name = 'Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBRepository';

    public proxy: Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLBProxy, null);
    }
}