
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GCJMHQYJDGLEntity } from './entities/gcjmhqyjdglentity';

import { GCJMHQYJDGLProxy } from './gcjmhqyjdglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmhqyjdgl_frm',
    entityType: GCJMHQYJDGLEntity
})
export class GCJMHQYJDGLRepository extends BefRepository<GCJMHQYJDGLEntity> {
    public name = 'GCJMHQYJDGLRepository';

    public proxy: GCJMHQYJDGLProxy;
    public paginationInfo = {
        GCJMHQYJDGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GCJMHQYJDGLProxy, null);
    }
}