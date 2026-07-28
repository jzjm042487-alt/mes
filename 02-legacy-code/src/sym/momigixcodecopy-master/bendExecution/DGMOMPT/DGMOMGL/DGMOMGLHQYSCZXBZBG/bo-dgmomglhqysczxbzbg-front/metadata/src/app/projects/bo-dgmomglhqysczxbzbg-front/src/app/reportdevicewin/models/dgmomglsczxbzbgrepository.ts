
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSCZXBZBGEntity } from './entities/dgmomglsczxbzbgentity';

import { DGMOMGLSCZXBZBGProxy } from './dgmomglsczxbzbgproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/reportingequipmentnew',
    entityType: DGMOMGLSCZXBZBGEntity
})
export class DGMOMGLSCZXBZBGRepository extends BefRepository<DGMOMGLSCZXBZBGEntity> {
    public name = 'DGMOMGLSCZXBZBGRepository';

    public proxy: DGMOMGLSCZXBZBGProxy;
    @NgVariable({
        mapping: 'lineid',
        originalDataType: 'String',
        category: "remote"
    })
    public lineid: any;

    @NgVariable({
        mapping: 'uuid',
        originalDataType: 'String',
        category: "remote"
    })
    public uuid: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLSCZXBZBGProxy, null);
    }
}