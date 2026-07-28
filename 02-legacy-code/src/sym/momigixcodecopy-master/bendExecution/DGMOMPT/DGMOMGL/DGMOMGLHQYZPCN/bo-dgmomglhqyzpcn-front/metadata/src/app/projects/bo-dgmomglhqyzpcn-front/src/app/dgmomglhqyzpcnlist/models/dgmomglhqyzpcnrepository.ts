
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYZPCNEntity } from './entities/dgmomglhqyzpcnentity';

import { DGMOMGLHQYZPCNProxy } from './dgmomglhqyzpcnproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyzpcnlist_frm',
    entityType: DGMOMGLHQYZPCNEntity
})
export class DGMOMGLHQYZPCNRepository extends BefRepository<DGMOMGLHQYZPCNEntity> {
    public name = 'DGMOMGLHQYZPCNRepository';

    public proxy: DGMOMGLHQYZPCNProxy;
    public paginationInfo = {
        DGMOMGLHQYZPCNEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYZPCNProxy, null);
    }
}