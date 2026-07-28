
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GCJMHQYGZZXGLEntity } from './entities/gcjmhqygzzxglentity';

import { GCJMHQYGZZXGLProxy } from './gcjmhqygzzxglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmhqygzzxwhs_frm',
    entityType: GCJMHQYGZZXGLEntity
})
export class GCJMHQYGZZXGLRepository extends BefRepository<GCJMHQYGZZXGLEntity> {
    public name = 'GCJMHQYGZZXGLRepository';

    public proxy: GCJMHQYGZZXGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GCJMHQYGZZXGLProxy, null);
    }
}