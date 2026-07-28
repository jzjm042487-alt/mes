
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXEntity } from './entities/dgmomglljjckglkcmxentity';

import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXProxy } from './dgmomglljjckglkcmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymkcmx_frm',
    entityType: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXEntity
})
export class Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXRepository extends BefRepository<Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXEntity> {
    public name = 'Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXRepository';

    public proxy: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXProxy;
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
        Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXProxy, null);
    }
}