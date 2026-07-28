
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYHBJLKEntity } from './entities/dgmomglhqyhbjlkentity';

import { DGMOMGLHQYHBJLKProxy } from './dgmomglhqyhbjlkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyhbjlkgzy_frm',
    entityType: DGMOMGLHQYHBJLKEntity
})
export class DGMOMGLHQYHBJLKRepository extends BefRepository<DGMOMGLHQYHBJLKEntity> {
    public name = 'DGMOMGLHQYHBJLKRepository';

    public proxy: DGMOMGLHQYHBJLKProxy;
    public paginationInfo = {
        DGMOMGLHQYHBJLKEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYHBJLKProxy, null);
    }
}