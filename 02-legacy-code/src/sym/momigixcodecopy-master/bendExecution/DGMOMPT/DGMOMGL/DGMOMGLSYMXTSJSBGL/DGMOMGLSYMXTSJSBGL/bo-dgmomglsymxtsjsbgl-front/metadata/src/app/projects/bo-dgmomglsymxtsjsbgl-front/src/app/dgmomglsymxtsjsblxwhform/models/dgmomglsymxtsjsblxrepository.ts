
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMXTSJSBLXEntity } from './entities/dgmomglsymxtsjsblxentity';

import { DGMOMGLSYMXTSJSBLXProxy } from './dgmomglsymxtsjsblxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymxtsjsblxwhform_frm',
    entityType: DGMOMGLSYMXTSJSBLXEntity
})
export class DGMOMGLSYMXTSJSBLXRepository extends BefRepository<DGMOMGLSYMXTSJSBLXEntity> {
    public name = 'DGMOMGLSYMXTSJSBLXRepository';

    public proxy: DGMOMGLSYMXTSJSBLXProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMXTSJSBLXProxy, null);
    }
}