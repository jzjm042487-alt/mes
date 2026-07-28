
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYBZGLEntity } from './entities/dgmomglhqybzglentity';

import { DGMOMGLHQYBZGLProxy } from './dgmomglhqybzglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqysymbzglform_frm',
    entityType: DGMOMGLHQYBZGLEntity
})
export class DGMOMGLHQYBZGLRepository extends BefRepository<DGMOMGLHQYBZGLEntity> {
    public name = 'DGMOMGLHQYBZGLRepository';

    public proxy: DGMOMGLHQYBZGLProxy;
    public paginationInfo = {
        DGMOMGLHQYBZGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYBZGLProxy, null);
    }
}