
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYRCLGXCNEntity } from './entities/dgmomglhqyrclgxcnentity';

import { DGMOMGLHQYRCLGXCNProxy } from './dgmomglhqyrclgxcnproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/rclcnjcsjcard_frm',
    entityType: DGMOMGLHQYRCLGXCNEntity
})
export class DGMOMGLHQYRCLGXCNRepository extends BefRepository<DGMOMGLHQYRCLGXCNEntity> {
    public name = 'DGMOMGLHQYRCLGXCNRepository';

    public proxy: DGMOMGLHQYRCLGXCNProxy;
    public paginationInfo = {
        DGMOMGLHQYRCLGXCNEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYRCLGXCNProxy, null);
    }
}