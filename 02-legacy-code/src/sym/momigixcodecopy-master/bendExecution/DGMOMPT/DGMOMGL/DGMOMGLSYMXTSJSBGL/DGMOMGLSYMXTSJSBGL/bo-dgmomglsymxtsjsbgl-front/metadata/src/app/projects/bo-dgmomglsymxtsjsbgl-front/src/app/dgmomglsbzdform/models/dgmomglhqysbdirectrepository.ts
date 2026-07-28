
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHqySBDirectEntity } from './entities/dgmomglhqysbdirectentity';

import { DGMOMGLHqySBDirectProxy } from './dgmomglhqysbdirectproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsbzdform_frm',
    entityType: DGMOMGLHqySBDirectEntity
})
export class DGMOMGLHqySBDirectRepository extends BefRepository<DGMOMGLHqySBDirectEntity> {
    public name = 'DGMOMGLHqySBDirectRepository';

    public proxy: DGMOMGLHqySBDirectProxy;
    public paginationInfo = {
        DGMOMGLHqySBDirectEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHqySBDirectProxy, null);
    }
}