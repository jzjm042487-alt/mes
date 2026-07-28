
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMPDEntity } from './entities/dgmomglsympdentity';

import { DGMOMGLSYMPDProxy } from './dgmomglsympdproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsympdwh_frm',
    entityType: DGMOMGLSYMPDEntity
})
export class DGMOMGLSYMPDRepository extends BefRepository<DGMOMGLSYMPDEntity> {
    public name = 'DGMOMGLSYMPDRepository';

    public proxy: DGMOMGLSYMPDProxy;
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
        this.proxy = injector.get(DGMOMGLSYMPDProxy, null);
    }
}