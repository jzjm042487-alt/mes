
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLYJYZZJGZYZEntity } from './entities/dgmomglyjyzzjgzyzentity';

import { DGMOMGLYJYZZJGZYZProxy } from './dgmomglyjyzzjgzyzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglyjyzyzfromz_frm',
    entityType: DGMOMGLYJYZZJGZYZEntity
})
export class DGMOMGLYJYZZJGZYZRepository extends BefRepository<DGMOMGLYJYZZJGZYZEntity> {
    public name = 'DGMOMGLYJYZZJGZYZRepository';

    public proxy: DGMOMGLYJYZZJGZYZProxy;
    public paginationInfo = {
        DGMOMGLYJYZZJGZYZEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLYJYZZJGZYZProxy, null);
    }
}