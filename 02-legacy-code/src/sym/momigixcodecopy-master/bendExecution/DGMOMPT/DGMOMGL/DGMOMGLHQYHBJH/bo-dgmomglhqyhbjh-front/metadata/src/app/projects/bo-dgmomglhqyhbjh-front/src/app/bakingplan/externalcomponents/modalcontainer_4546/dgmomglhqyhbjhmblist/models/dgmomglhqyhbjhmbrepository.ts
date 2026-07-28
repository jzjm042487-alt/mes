
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBEntity } from './entities/dgmomglhqyhbjhmbentity';

import { Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBProxy } from './dgmomglhqyhbjhmbproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyhbjhmblist_frm',
    entityType: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBEntity
})
export class Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBRepository extends BefRepository<Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBEntity> {
    public name = 'Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBRepository';

    public proxy: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBProxy;
    public paginationInfo = {
        Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBProxy, null);
    }
}