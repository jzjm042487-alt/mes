
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMBDSPEntity } from './entities/dgmomglsymbdspentity';

import { DGMOMGLSYMBDSPProxy } from './dgmomglsymbdspproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/bgsplist_frm',
    entityType: DGMOMGLSYMBDSPEntity
})
export class DGMOMGLSYMBDSPRepository extends BefRepository<DGMOMGLSYMBDSPEntity> {
    public name = 'DGMOMGLSYMBDSPRepository';

    public proxy: DGMOMGLSYMBDSPProxy;
    @NgVariable({
        mapping: 'bffSysFormConfigId',
        originalDataType: 'String',
        category: "remote"
    })
    public bffSysFormConfigId: any;

    public paginationInfo = {
        DGMOMGLSYMBDSPEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMBDSPProxy, null);
    }
}