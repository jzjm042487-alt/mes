
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYZDGLEntity } from './entities/dgmomglhqyzdglentity';

import { DGMOMGLHQYZDGLProxy } from './dgmomglhqyzdglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/hqydictionary_frm',
    entityType: DGMOMGLHQYZDGLEntity
})
export class DGMOMGLHQYZDGLRepository extends BefRepository<DGMOMGLHQYZDGLEntity> {
    public name = 'DGMOMGLHQYZDGLRepository';

    public proxy: DGMOMGLHQYZDGLProxy;
    public paginationInfo = {
        DGMOMGLHQYZDGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYZDGLProxy, null);
    }
}