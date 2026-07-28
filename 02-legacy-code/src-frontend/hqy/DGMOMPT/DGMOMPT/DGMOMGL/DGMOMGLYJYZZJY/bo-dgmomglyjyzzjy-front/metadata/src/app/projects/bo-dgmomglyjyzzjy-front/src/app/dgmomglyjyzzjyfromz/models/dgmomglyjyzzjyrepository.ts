
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLYJYZZJYEntity } from './entities/dgmomglyjyzzjyentity';

import { DGMOMGLYJYZZJYProxy } from './dgmomglyjyzzjyproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm',
    entityType: DGMOMGLYJYZZJYEntity
})
export class DGMOMGLYJYZZJYRepository extends BefRepository<DGMOMGLYJYZZJYEntity> {
    public name = 'DGMOMGLYJYZZJYRepository';

    public proxy: DGMOMGLYJYZZJYProxy;
    public paginationInfo = {
        DGMOMGLYJYZZJYEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLYJYZZJYProxy, null);
    }
}