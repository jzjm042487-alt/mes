
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYCZZDEntity } from './entities/dgmomglhqyczzdentity';

import { DGMOMGLHQYCZZDProxy } from './dgmomglhqyczzdproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyczzdform_frm',
    entityType: DGMOMGLHQYCZZDEntity
})
export class DGMOMGLHQYCZZDRepository extends BefRepository<DGMOMGLHQYCZZDEntity> {
    public name = 'DGMOMGLHQYCZZDRepository';

    public proxy: DGMOMGLHQYCZZDProxy;
    public paginationInfo = {
        DGMOMGLHQYCZZDEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYCZZDProxy, null);
    }
}