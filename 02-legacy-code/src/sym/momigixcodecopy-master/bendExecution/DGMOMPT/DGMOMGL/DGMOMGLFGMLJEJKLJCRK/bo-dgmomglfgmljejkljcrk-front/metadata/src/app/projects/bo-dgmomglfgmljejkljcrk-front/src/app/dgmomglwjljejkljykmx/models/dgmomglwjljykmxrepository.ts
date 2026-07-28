
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLWJLJYKMXEntity } from './entities/dgmomglwjljykmxentity';

import { DGMOMGLWJLJYKMXProxy } from './dgmomglwjljykmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglwjljejkljykmx_frm',
    entityType: DGMOMGLWJLJYKMXEntity
})
export class DGMOMGLWJLJYKMXRepository extends BefRepository<DGMOMGLWJLJYKMXEntity> {
    public name = 'DGMOMGLWJLJYKMXRepository';

    public proxy: DGMOMGLWJLJYKMXProxy;
    public paginationInfo = {
        DGMOMGLWJLJYKMXEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLWJLJYKMXProxy, null);
    }
}