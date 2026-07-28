
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLEntity } from './entities/gcjmhqygzzxglentity';

import { Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLProxy } from './gcjmhqygzzxglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmhqygzzxwhs_frm',
    entityType: Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLEntity
})
export class Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLRepository extends BefRepository<Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLEntity> {
    public name = 'Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLRepository';

    public proxy: Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer6512gcjmhqygzzxwhsGCJMHQYGZZXGLProxy, null);
    }
}