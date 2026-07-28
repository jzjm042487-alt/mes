
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMPDMXEntity } from './entities/dgmomglsympdmxentity';

import { DGMOMGLSYMPDMXProxy } from './dgmomglsympdmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsympdmxvo',
    entityType: DGMOMGLSYMPDMXEntity
})
export class DGMOMGLSYMPDMXRepository extends BefRepository<DGMOMGLSYMPDMXEntity> {
    public name = 'DGMOMGLSYMPDMXRepository';

    public proxy: DGMOMGLSYMPDMXProxy;
    @NgVariable({
        mapping: 'mainId',
        originalDataType: 'String',
        category: "remote"
    })
    public mainId: any;

    public paginationInfo = {
        DGMOMGLSYMPDMXEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMPDMXProxy, null);
    }
}