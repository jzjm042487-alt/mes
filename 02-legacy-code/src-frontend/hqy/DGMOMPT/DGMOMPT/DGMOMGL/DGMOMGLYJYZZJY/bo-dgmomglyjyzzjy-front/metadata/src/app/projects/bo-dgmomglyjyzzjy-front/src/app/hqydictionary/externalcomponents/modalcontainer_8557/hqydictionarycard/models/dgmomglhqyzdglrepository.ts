
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLEntity } from './entities/dgmomglhqyzdglentity';

import { Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLProxy } from './dgmomglhqyzdglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/hqydictionarycard_frm',
    entityType: Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLEntity
})
export class Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLRepository extends BefRepository<Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLEntity> {
    public name = 'Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLRepository';

    public proxy: Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLProxy, null);
    }
}