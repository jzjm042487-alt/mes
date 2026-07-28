
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLEntity } from './entities/dgmomhqybcglentity';

import { Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLProxy } from './dgmomhqybcglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomhqybcglwhform_frm',
    entityType: Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLEntity
})
export class Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLRepository extends BefRepository<Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLEntity> {
    public name = 'Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLRepository';

    public proxy: Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer1009dgmomhqybcglwhformDGMOMHQYBCGLProxy, null);
    }
}