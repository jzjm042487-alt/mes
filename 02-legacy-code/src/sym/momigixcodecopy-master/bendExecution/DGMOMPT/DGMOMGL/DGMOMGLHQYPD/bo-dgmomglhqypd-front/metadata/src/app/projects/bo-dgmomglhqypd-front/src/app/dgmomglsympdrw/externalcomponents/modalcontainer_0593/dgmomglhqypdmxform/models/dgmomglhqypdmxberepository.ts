
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEEntity } from './entities/dgmomglhqypdmxbeentity';

import { Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEProxy } from './dgmomglhqypdmxbeproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqypdmxform_frm',
    entityType: Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEEntity
})
export class Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBERepository extends BefRepository<Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEEntity> {
    public name = 'Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBERepository';

    public proxy: Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEProxy;
    @NgVariable({
        mapping: 'mainId',
        originalDataType: 'String',
        category: "remote"
    })
    public mainId: any;

    public paginationInfo = {
        Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEProxy, null);
    }
}