
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGEntity } from './entities/dgmomglsczxbzbgentity';

import { Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGProxy } from './dgmomglsczxbzbgproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/hqyreportwindow_frm',
    entityType: Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGEntity
})
export class Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository extends BefRepository<Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGEntity> {
    public name = 'Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository';

    public proxy: Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGProxy, null);
    }
}