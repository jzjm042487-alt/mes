
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYXZBZGLEntity } from './entities/dgmomglhqyxzbzglentity';

import { DGMOMGLHQYXZBZGLProxy } from './dgmomglhqyxzbzglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzgllist_frm',
    entityType: DGMOMGLHQYXZBZGLEntity
})
export class DGMOMGLHQYXZBZGLRepository extends BefRepository<DGMOMGLHQYXZBZGLEntity> {
    public name = 'DGMOMGLHQYXZBZGLRepository';

    public proxy: DGMOMGLHQYXZBZGLProxy;
    public paginationInfo = {
        DGMOMGLHQYXZBZGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYXZBZGLProxy, null);
    }
}