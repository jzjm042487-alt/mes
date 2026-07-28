
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYHBJHEntity } from './entities/dgmomglhqyhbjhentity';

import { DGMOMGLHQYHBJHProxy } from './dgmomglhqyhbjhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/bakingplan_frm',
    entityType: DGMOMGLHQYHBJHEntity
})
export class DGMOMGLHQYHBJHRepository extends BefRepository<DGMOMGLHQYHBJHEntity> {
    public name = 'DGMOMGLHQYHBJHRepository';

    public proxy: DGMOMGLHQYHBJHProxy;
    @NgVariable({
        mapping: 'id',
        originalDataType: 'String',
        category: "remote"
    })
    public id: any;

    public paginationInfo = {
        DGMOMGLHQYHBJHEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYHBJHProxy, null);
    }
}