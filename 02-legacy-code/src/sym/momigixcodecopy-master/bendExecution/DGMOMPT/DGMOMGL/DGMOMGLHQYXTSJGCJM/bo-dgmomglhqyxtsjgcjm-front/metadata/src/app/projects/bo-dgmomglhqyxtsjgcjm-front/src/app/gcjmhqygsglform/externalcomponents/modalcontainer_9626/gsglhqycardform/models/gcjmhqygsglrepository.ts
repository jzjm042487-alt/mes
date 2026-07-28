
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer9626gsglhqycardformGCJMHQYGSGLEntity } from './entities/gcjmhqygsglentity';

import { Modalcontainer9626gsglhqycardformGCJMHQYGSGLProxy } from './gcjmhqygsglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gsglhqycardform_frm',
    entityType: Modalcontainer9626gsglhqycardformGCJMHQYGSGLEntity
})
export class Modalcontainer9626gsglhqycardformGCJMHQYGSGLRepository extends BefRepository<Modalcontainer9626gsglhqycardformGCJMHQYGSGLEntity> {
    public name = 'Modalcontainer9626gsglhqycardformGCJMHQYGSGLRepository';

    public proxy: Modalcontainer9626gsglhqycardformGCJMHQYGSGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer9626gsglhqycardformGCJMHQYGSGLProxy, null);
    }
}