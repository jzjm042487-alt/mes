
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZEntity } from './entities/dgmomglhqysdgspzentity';

import { Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZProxy } from './dgmomglhqysdgspzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/hqysdgspzcard_frm',
    entityType: Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZEntity
})
export class Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZRepository extends BefRepository<Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZEntity> {
    public name = 'Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZRepository';

    public proxy: Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZProxy, null);
    }
}