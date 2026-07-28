
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYDHHJXXSEntity } from './entities/dgmomglhqydhhjxxsentity';

import { DGMOMGLHQYDHHJXXSProxy } from './dgmomglhqydhhjxxsproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/fixedweldperco_frm',
    entityType: DGMOMGLHQYDHHJXXSEntity
})
export class DGMOMGLHQYDHHJXXSRepository extends BefRepository<DGMOMGLHQYDHHJXXSEntity> {
    public name = 'DGMOMGLHQYDHHJXXSRepository';

    public proxy: DGMOMGLHQYDHHJXXSProxy;
    public paginationInfo = {
        DGMOMGLHQYDHHJXXSEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYDHHJXXSProxy, null);
    }
}