
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGEntity } from './entities/dgmomglsczxbzbgentity';

import { Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGProxy } from './dgmomglsczxbzbgproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/reportingequipmentnew',
    entityType: Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGEntity
})
export class Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGRepository extends BefRepository<Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGEntity> {
    public name = 'Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGRepository';

    public proxy: Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGProxy, null);
    }
}