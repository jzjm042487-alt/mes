
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GCJMHQYGSGLEntity } from './entities/gcjmhqygsglentity';

import { GCJMHQYGSGLProxy } from './gcjmhqygsglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gsglhqycardform_frm',
    entityType: GCJMHQYGSGLEntity
})
export class GCJMHQYGSGLRepository extends BefRepository<GCJMHQYGSGLEntity> {
    public name = 'GCJMHQYGSGLRepository';

    public proxy: GCJMHQYGSGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GCJMHQYGSGLProxy, null);
    }
}