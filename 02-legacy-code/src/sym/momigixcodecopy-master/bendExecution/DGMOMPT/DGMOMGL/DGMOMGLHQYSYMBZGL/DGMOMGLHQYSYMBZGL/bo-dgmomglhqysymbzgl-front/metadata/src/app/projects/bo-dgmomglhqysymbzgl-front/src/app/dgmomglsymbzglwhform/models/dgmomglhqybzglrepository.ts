
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLHQYBZGLEntity } from './entities/dgmomglhqybzglentity';

import { DGMOMGLHQYBZGLProxy } from './dgmomglhqybzglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymbzglwhform_frm',
    entityType: DGMOMGLHQYBZGLEntity
})
export class DGMOMGLHQYBZGLRepository extends BefRepository<DGMOMGLHQYBZGLEntity> {
    public name = 'DGMOMGLHQYBZGLRepository';

    public proxy: DGMOMGLHQYBZGLProxy;
    @NgVariable({
        mapping: 'momAffFactory',
        originalDataType: 'String',
        category: "remote"
    })
    public momAffFactory: any;

    @NgVariable({
        mapping: 'momWorkCenterId',
        originalDataType: 'String',
        category: "remote"
    })
    public momWorkCenterId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLHQYBZGLProxy, null);
    }
}