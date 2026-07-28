
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMHQYBCGLEntity } from './entities/dgmomhqybcglentity';

import { DGMOMHQYBCGLProxy } from './dgmomhqybcglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomhqybcglform_frm',
    entityType: DGMOMHQYBCGLEntity
})
export class DGMOMHQYBCGLRepository extends BefRepository<DGMOMHQYBCGLEntity> {
    public name = 'DGMOMHQYBCGLRepository';

    public proxy: DGMOMHQYBCGLProxy;
    public paginationInfo = {
        DGMOMHQYBCGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMHQYBCGLProxy, null);
    }
}