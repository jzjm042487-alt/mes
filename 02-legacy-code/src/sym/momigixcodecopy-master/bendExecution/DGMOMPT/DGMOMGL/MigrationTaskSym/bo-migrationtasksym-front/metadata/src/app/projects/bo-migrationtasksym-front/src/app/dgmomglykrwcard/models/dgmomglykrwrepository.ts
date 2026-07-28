
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLYKRWEntity } from './entities/dgmomglykrwentity';

import { DGMOMGLYKRWProxy } from './dgmomglykrwproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglykrwcard_frm',
    entityType: DGMOMGLYKRWEntity
})
export class DGMOMGLYKRWRepository extends BefRepository<DGMOMGLYKRWEntity> {
    public name = 'DGMOMGLYKRWRepository';

    public proxy: DGMOMGLYKRWProxy;
    @NgVariable({
        mapping: 'materialcode',
        originalDataType: 'String',
        category: "remote"
    })
    public materialcode: any;

    @NgVariable({
        mapping: 'ckId',
        originalDataType: 'String',
        category: "remote"
    })
    public ckId: any;

    @NgVariable({
        mapping: 'status',
        originalDataType: 'String',
        category: "remote"
    })
    public status: any;

    @NgVariable({
        mapping: 'materialId',
        originalDataType: 'String',
        category: "remote"
    })
    public materialId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLYKRWProxy, null);
    }
}