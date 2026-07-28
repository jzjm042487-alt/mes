
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLEntity } from './entities/gcjmsymgcglentity';

import { Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLProxy } from './gcjmsymgcglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmsymgcglwhform_frm',
    entityType: Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLEntity
})
export class Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLRepository extends BefRepository<Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLEntity> {
    public name = 'Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLRepository';

    public proxy: Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLProxy, null);
    }
}