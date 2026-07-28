
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLEntity } from './entities/dgmomglhqybzglentity';

import { Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLProxy } from './dgmomglhqybzglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymbzglwhform_frm',
    entityType: Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLEntity
})
export class Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLRepository extends BefRepository<Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLEntity> {
    public name = 'Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLRepository';

    public proxy: Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLProxy;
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
        this.proxy = injector.get(Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLProxy, null);
    }
}