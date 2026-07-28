
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLEntity } from './entities/gcjmhqyjdglentity';

import { Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLProxy } from './gcjmhqyjdglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmhqyjdglcardform_frm',
    entityType: Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLEntity
})
export class Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLRepository extends BefRepository<Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLEntity> {
    public name = 'Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLRepository';

    public proxy: Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLProxy, null);
    }
}