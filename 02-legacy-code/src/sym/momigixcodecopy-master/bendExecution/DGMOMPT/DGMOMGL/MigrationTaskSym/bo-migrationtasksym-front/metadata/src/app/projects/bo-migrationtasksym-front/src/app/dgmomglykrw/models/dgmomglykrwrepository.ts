
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLYKRWEntity } from './entities/dgmomglykrwentity';

import { DGMOMGLYKRWProxy } from './dgmomglykrwproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglykrw_frm',
    entityType: DGMOMGLYKRWEntity
})
export class DGMOMGLYKRWRepository extends BefRepository<DGMOMGLYKRWEntity> {
    public name = 'DGMOMGLYKRWRepository';

    public proxy: DGMOMGLYKRWProxy;
    @NgVariable({
        mapping: 'mominspectioncode',
        originalDataType: 'String',
        category: "remote"
    })
    public mominspectioncode: any;

    public paginationInfo = {
        DGMOMGLYKRWEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLYKRWProxy, null);
    }
}