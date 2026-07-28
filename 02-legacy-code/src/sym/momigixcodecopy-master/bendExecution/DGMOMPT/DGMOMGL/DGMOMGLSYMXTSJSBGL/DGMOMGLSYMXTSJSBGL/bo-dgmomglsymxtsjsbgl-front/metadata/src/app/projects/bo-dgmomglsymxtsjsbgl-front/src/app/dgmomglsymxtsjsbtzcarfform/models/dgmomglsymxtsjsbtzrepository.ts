
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMXTSJSBTZEntity } from './entities/dgmomglsymxtsjsbtzentity';

import { DGMOMGLSYMXTSJSBTZProxy } from './dgmomglsymxtsjsbtzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymxtsjsbtzcarfform_frm',
    entityType: DGMOMGLSYMXTSJSBTZEntity
})
export class DGMOMGLSYMXTSJSBTZRepository extends BefRepository<DGMOMGLSYMXTSJSBTZEntity> {
    public name = 'DGMOMGLSYMXTSJSBTZRepository';

    public proxy: DGMOMGLSYMXTSJSBTZProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMXTSJSBTZProxy, null);
    }
}