
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGEntity } from './entities/dgmomglsczxbzbgentity';

import { Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGProxy } from './dgmomglsczxbzbgproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/reportingequipmentnew',
    entityType: Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGEntity
})
export class Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGRepository extends BefRepository<Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGEntity> {
    public name = 'Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGRepository';

    public proxy: Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGProxy;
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
        this.proxy = injector.get(Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGProxy, null);
    }
}