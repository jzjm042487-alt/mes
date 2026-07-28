
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYCZGLEntity } from './entities/dgmomglhqyczglentity';

import { DGMOMGLHQYCZGLProxy } from './dgmomglhqyczglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyczglform_frm',
    entityType: DGMOMGLHQYCZGLEntity
})
export class DGMOMGLHQYCZGLRepository extends BefRepository<DGMOMGLHQYCZGLEntity> {
    public name = 'DGMOMGLHQYCZGLRepository';

    public proxy: DGMOMGLHQYCZGLProxy;
    public paginationInfo = {
        DGMOMGLHQYCZGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYCZGLProxy, null);
    }
}