
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYZDSSCEntity } from './entities/dgmomglhqyzdsscentity';

import { DGMOMGLHQYZDSSCProxy } from './dgmomglhqyzdsscproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/filelist_frm',
    entityType: DGMOMGLHQYZDSSCEntity
})
export class DGMOMGLHQYZDSSCRepository extends BefRepository<DGMOMGLHQYZDSSCEntity> {
    public name = 'DGMOMGLHQYZDSSCRepository';

    public proxy: DGMOMGLHQYZDSSCProxy;
    public paginationInfo = {
        DGMOMGLHQYZDSSCEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYZDSSCProxy, null);
    }
}