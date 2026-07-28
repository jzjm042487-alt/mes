
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLEntity } from './entities/dgmomglsympbjhglentity';

import { Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLProxy } from './dgmomglsympbjhglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqypbjhwh_frm',
    entityType: Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLEntity
})
export class Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLRepository extends BefRepository<Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLEntity> {
    public name = 'Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLRepository';

    public proxy: Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLProxy, null);
    }
}