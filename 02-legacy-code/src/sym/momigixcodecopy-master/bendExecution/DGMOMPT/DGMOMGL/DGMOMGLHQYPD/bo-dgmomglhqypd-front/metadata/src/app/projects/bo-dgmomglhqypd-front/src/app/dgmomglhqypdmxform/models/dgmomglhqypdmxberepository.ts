
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYPDMXBEEntity } from './entities/dgmomglhqypdmxbeentity';

import { DGMOMGLHQYPDMXBEProxy } from './dgmomglhqypdmxbeproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqypdmxform_frm',
    entityType: DGMOMGLHQYPDMXBEEntity
})
export class DGMOMGLHQYPDMXBERepository extends BefRepository<DGMOMGLHQYPDMXBEEntity> {
    public name = 'DGMOMGLHQYPDMXBERepository';

    public proxy: DGMOMGLHQYPDMXBEProxy;
    @NgVariable({
        mapping: 'mainId',
        originalDataType: 'String',
        category: "remote"
    })
    public mainId: any;

    public paginationInfo = {
        DGMOMGLHQYPDMXBEEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYPDMXBEProxy, null);
    }
}