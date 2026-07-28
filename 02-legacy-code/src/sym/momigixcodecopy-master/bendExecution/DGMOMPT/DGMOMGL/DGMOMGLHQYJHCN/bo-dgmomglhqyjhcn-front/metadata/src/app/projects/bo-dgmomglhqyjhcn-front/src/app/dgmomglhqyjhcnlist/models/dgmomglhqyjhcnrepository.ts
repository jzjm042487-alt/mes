
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYJHCNEntity } from './entities/dgmomglhqyjhcnentity';

import { DGMOMGLHQYJHCNProxy } from './dgmomglhqyjhcnproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyjhcnlist_frm',
    entityType: DGMOMGLHQYJHCNEntity
})
export class DGMOMGLHQYJHCNRepository extends BefRepository<DGMOMGLHQYJHCNEntity> {
    public name = 'DGMOMGLHQYJHCNRepository';

    public proxy: DGMOMGLHQYJHCNProxy;
    public paginationInfo = {
        DGMOMGLHQYJHCNEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYJHCNProxy, null);
    }
}