
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLLJJCKGLKCMXEntity } from './entities/dgmomglljjckglkcmxentity';

import { DGMOMGLLJJCKGLKCMXProxy } from './dgmomglljjckglkcmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymkcmx_frm',
    entityType: DGMOMGLLJJCKGLKCMXEntity
})
export class DGMOMGLLJJCKGLKCMXRepository extends BefRepository<DGMOMGLLJJCKGLKCMXEntity> {
    public name = 'DGMOMGLLJJCKGLKCMXRepository';

    public proxy: DGMOMGLLJJCKGLKCMXProxy;
    @NgVariable({
        mapping: 'momWarehouseId',
        originalDataType: 'String',
        category: "remote"
    })
    public momWarehouseId: any;

    @NgVariable({
        mapping: 'momReservoirAreaId',
        originalDataType: 'String',
        category: "remote"
    })
    public momReservoirAreaId: any;

    public paginationInfo = {
        DGMOMGLLJJCKGLKCMXEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLLJJCKGLKCMXProxy, null);
    }
}