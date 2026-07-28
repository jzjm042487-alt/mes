
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYZPGXTQQEntity } from './entities/dgmomglhqyzpgxtqqentity';

import { DGMOMGLHQYZPGXTQQProxy } from './dgmomglhqyzpgxtqqproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/zpgxtqqlist_frm',
    entityType: DGMOMGLHQYZPGXTQQEntity
})
export class DGMOMGLHQYZPGXTQQRepository extends BefRepository<DGMOMGLHQYZPGXTQQEntity> {
    public name = 'DGMOMGLHQYZPGXTQQRepository';

    public proxy: DGMOMGLHQYZPGXTQQProxy;
    public paginationInfo = {
        DGMOMGLHQYZPGXTQQEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYZPGXTQQProxy, null);
    }
}