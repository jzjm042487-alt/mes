
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLEntity } from './entities/dgmomglsymhjglentity';

import { Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLProxy } from './dgmomglsymhjglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymhjglwh_frm',
    entityType: Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLEntity
})
export class Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLRepository extends BefRepository<Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLEntity> {
    public name = 'Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLRepository';

    public proxy: Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLProxy;
    @NgVariable({
        mapping: 'momWarehouseId',
        originalDataType: 'String',
        category: "remote"
    })
    public momWarehouseId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLProxy, null);
    }
}