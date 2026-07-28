
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYXZBZGLRYEntity } from './entities/dgmomglhqyxzbzglryentity';

import { DGMOMGLHQYXZBZGLRYProxy } from './dgmomglhqyxzbzglryproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzglrylist_frm',
    entityType: DGMOMGLHQYXZBZGLRYEntity
})
export class DGMOMGLHQYXZBZGLRYRepository extends BefRepository<DGMOMGLHQYXZBZGLRYEntity> {
    public name = 'DGMOMGLHQYXZBZGLRYRepository';

    public proxy: DGMOMGLHQYXZBZGLRYProxy;
    public paginationInfo = {
        DGMOMGLHQYXZBZGLRYEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYXZBZGLRYProxy, null);
    }
}