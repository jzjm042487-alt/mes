
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBEntity } from './entities/dgmomglhqyhbjhmbentity';

import { Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBProxy } from './dgmomglhqyhbjhmbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyhbjhmb_frm',
    entityType: Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBEntity
})
export class Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBRepository extends BefRepository<Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBEntity> {
    public name = 'Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBRepository';

    public proxy: Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBProxy, null);
    }
}