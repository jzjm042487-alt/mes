
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GCJMHQYGSGLEntity } from './entities/gcjmhqygsglentity';

import { GCJMHQYGSGLProxy } from './gcjmhqygsglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmhqygsglform_frm',
    entityType: GCJMHQYGSGLEntity
})
export class GCJMHQYGSGLRepository extends BefRepository<GCJMHQYGSGLEntity> {
    public name = 'GCJMHQYGSGLRepository';

    public proxy: GCJMHQYGSGLProxy;
    @NgVariable({
        mapping: 'rowids',
        originalDataType: 'String',
        category: "remote"
    })
    public rowids: any;

    @NgVariable({
        mapping: 'delIds',
        originalDataType: 'String',
        category: "remote"
    })
    public delIds: any;

    public paginationInfo = {
        GCJMHQYGSGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GCJMHQYGSGLProxy, null);
    }
}