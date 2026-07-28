
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLEntity } from './entities/gcjmsymcqglentity';

import { Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLProxy } from './gcjmsymcqglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmsymcqglwhform_frm',
    entityType: Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLEntity
})
export class Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLRepository extends BefRepository<Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLEntity> {
    public name = 'Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLRepository';

    public proxy: Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLProxy, null);
    }
}