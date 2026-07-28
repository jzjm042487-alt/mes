
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYJCYQPZEntity } from './entities/dgmomglhqyjcyqpzentity';

import { DGMOMGLHQYJCYQPZProxy } from './dgmomglhqyjcyqpzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/jcyqpzlist_frm',
    entityType: DGMOMGLHQYJCYQPZEntity
})
export class DGMOMGLHQYJCYQPZRepository extends BefRepository<DGMOMGLHQYJCYQPZEntity> {
    public name = 'DGMOMGLHQYJCYQPZRepository';

    public proxy: DGMOMGLHQYJCYQPZProxy;
    public paginationInfo = {
        DGMOMGLHQYJCYQPZEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYJCYQPZProxy, null);
    }
}