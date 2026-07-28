
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GCJMSYMGCGLEntity } from './entities/gcjmsymgcglentity';

import { GCJMSYMGCGLProxy } from './gcjmsymgcglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm',
    entityType: GCJMSYMGCGLEntity
})
export class GCJMSYMGCGLRepository extends BefRepository<GCJMSYMGCGLEntity> {
    public name = 'GCJMSYMGCGLRepository';

    public proxy: GCJMSYMGCGLProxy;
    public paginationInfo = {
        GCJMSYMGCGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GCJMSYMGCGLProxy, null);
    }
}