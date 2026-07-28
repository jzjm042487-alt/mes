
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYKCYJPZEntity } from './entities/dgmomglhqykcyjpzentity';

import { DGMOMGLHQYKCYJPZProxy } from './dgmomglhqykcyjpzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyckyjpzcard_frm',
    entityType: DGMOMGLHQYKCYJPZEntity
})
export class DGMOMGLHQYKCYJPZRepository extends BefRepository<DGMOMGLHQYKCYJPZEntity> {
    public name = 'DGMOMGLHQYKCYJPZRepository';

    public proxy: DGMOMGLHQYKCYJPZProxy;
    public paginationInfo = {
        DGMOMGLHQYKCYJPZEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYKCYJPZProxy, null);
    }
}