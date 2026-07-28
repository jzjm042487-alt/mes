
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GCJMSYMCQGLEntity } from './entities/gcjmsymcqglentity';

import { GCJMSYMCQGLProxy } from './gcjmsymcqglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmsymcqglwhform_frm',
    entityType: GCJMSYMCQGLEntity
})
export class GCJMSYMCQGLRepository extends BefRepository<GCJMSYMCQGLEntity> {
    public name = 'GCJMSYMCQGLRepository';

    public proxy: GCJMSYMCQGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GCJMSYMCQGLProxy, null);
    }
}