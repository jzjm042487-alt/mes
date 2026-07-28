
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYHBJHEntity } from './entities/dgmomglhqyhbjhentity';

import { DGMOMGLHQYHBJHProxy } from './dgmomglhqyhbjhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/bakingplanwh_frm',
    entityType: DGMOMGLHQYHBJHEntity
})
export class DGMOMGLHQYHBJHRepository extends BefRepository<DGMOMGLHQYHBJHEntity> {
    public name = 'DGMOMGLHQYHBJHRepository';

    public proxy: DGMOMGLHQYHBJHProxy;
    @NgVariable({
        mapping: 'storid',
        originalDataType: 'String',
        category: "remote"
    })
    public storid: any;

    @NgVariable({
        mapping: 'templateid',
        originalDataType: 'String',
        category: "remote"
    })
    public templateid: any;

    @NgVariable({
        mapping: 'userid',
        originalDataType: 'String',
        category: "remote"
    })
    public userid: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYHBJHProxy, null);
    }
}