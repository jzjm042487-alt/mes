
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDEntity } from './entities/dgmomglsympdentity';

import { Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDProxy } from './dgmomglsympdproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsympdwh_frm',
    entityType: Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDEntity
})
export class Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository extends BefRepository<Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDEntity> {
    public name = 'Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository';

    public proxy: Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDProxy;
    @NgVariable({
        mapping: 'momWareHouseId',
        originalDataType: 'String',
        category: "remote"
    })
    public momWareHouseId: any;

    @NgVariable({
        mapping: 'momReservoirAreaId',
        originalDataType: 'String',
        category: "remote"
    })
    public momReservoirAreaId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDProxy, null);
    }
}