
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXEntity } from './entities/dgmomglljpdsymmxentity';

import { Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXProxy } from './dgmomglljpdsymmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljpdmxlist_frm',
    entityType: Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXEntity
})
export class Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXRepository extends BefRepository<Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXEntity> {
    public name = 'Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXRepository';

    public proxy: Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXProxy;
    public paginationInfo = {
        Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXProxy, null);
    }
}