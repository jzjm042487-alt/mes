
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMZLJYBXCLEntity } from './entities/dgmomglsymzljybxclentity';

import { DGMOMGLSYMZLJYBXCLProxy } from './dgmomglsymzljybxclproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/zlxcllist_frm',
    entityType: DGMOMGLSYMZLJYBXCLEntity
})
export class DGMOMGLSYMZLJYBXCLRepository extends BefRepository<DGMOMGLSYMZLJYBXCLEntity> {
    public name = 'DGMOMGLSYMZLJYBXCLRepository';

    public proxy: DGMOMGLSYMZLJYBXCLProxy;
    @NgVariable({
        mapping: 'bffSysFormConfigId',
        originalDataType: 'String',
        category: "remote"
    })
    public bffSysFormConfigId: any;

    public paginationInfo = {
        DGMOMGLSYMZLJYBXCLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSYMZLJYBXCLProxy, null);
    }
}