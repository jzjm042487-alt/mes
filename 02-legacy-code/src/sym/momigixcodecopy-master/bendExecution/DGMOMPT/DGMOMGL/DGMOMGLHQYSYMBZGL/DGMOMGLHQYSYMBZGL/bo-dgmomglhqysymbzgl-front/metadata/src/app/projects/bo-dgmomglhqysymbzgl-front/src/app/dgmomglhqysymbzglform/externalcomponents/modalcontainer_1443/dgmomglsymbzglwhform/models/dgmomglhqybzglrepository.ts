
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLEntity } from './entities/dgmomglhqybzglentity';

import { Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLProxy } from './dgmomglhqybzglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymbzglwhform_frm',
    entityType: Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLEntity
})
export class Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLRepository extends BefRepository<Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLEntity> {
    public name = 'Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLRepository';

    public proxy: Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLProxy;
    @NgVariable({
        mapping: 'momAffFactory',
        originalDataType: 'String',
        category: "remote"
    })
    public momAffFactory: any;

    @NgVariable({
        mapping: 'momWorkCenterId',
        originalDataType: 'String',
        category: "remote"
    })
    public momWorkCenterId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer1443dgmomglsymbzglwhformDGMOMGLHQYBZGLProxy, null);
    }
}