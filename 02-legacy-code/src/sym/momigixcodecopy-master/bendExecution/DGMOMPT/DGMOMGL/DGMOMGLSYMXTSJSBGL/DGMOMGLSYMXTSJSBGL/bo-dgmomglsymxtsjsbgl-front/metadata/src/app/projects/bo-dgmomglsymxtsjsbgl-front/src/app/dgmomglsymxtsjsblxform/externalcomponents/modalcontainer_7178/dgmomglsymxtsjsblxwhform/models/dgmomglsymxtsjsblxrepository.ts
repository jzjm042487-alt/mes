
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXEntity } from './entities/dgmomglsymxtsjsblxentity';

import { Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXProxy } from './dgmomglsymxtsjsblxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymxtsjsblxwhform_frm',
    entityType: Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXEntity
})
export class Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXRepository extends BefRepository<Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXEntity> {
    public name = 'Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXRepository';

    public proxy: Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXProxy, null);
    }
}