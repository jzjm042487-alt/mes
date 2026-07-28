
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLEntity } from './entities/dgmomglhqyczglentity';

import { Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLProxy } from './dgmomglhqyczglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyczglwhform_frm',
    entityType: Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLEntity
})
export class Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLRepository extends BefRepository<Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLEntity> {
    public name = 'Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLRepository';

    public proxy: Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLProxy, null);
    }
}