
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYHJJTTKEntity } from './entities/dgmomglhqyhjjttkentity';

import { DGMOMGLHQYHJJTTKProxy } from './dgmomglhqyhjjttkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/sketchlibrary_frm',
    entityType: DGMOMGLHQYHJJTTKEntity
})
export class DGMOMGLHQYHJJTTKRepository extends BefRepository<DGMOMGLHQYHJJTTKEntity> {
    public name = 'DGMOMGLHQYHJJTTKRepository';

    public proxy: DGMOMGLHQYHJJTTKProxy;
    public paginationInfo = {
        DGMOMGLHQYHJJTTKEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYHJJTTKProxy, null);
    }
}