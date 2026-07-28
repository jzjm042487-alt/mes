
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLYJYGSDGXEntity } from './entities/dgmomglyjygsdgxentity';

import { DGMOMGLYJYGSDGXProxy } from './dgmomglyjygsdgxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/yjygsdgxzb_frm',
    entityType: DGMOMGLYJYGSDGXEntity
})
export class DGMOMGLYJYGSDGXRepository extends BefRepository<DGMOMGLYJYGSDGXEntity> {
    public name = 'DGMOMGLYJYGSDGXRepository';

    public proxy: DGMOMGLYJYGSDGXProxy;
    public paginationInfo = {
        DGMOMGLYJYGSDGXEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLYJYGSDGXProxy, null);
    }
}