
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEEntity } from './entities/dgmomglhqypdmxbeentity';

import { Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEProxy } from './dgmomglhqypdmxbeproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/pdzxmxwh_frm',
    entityType: Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEEntity
})
export class Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBERepository extends BefRepository<Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEEntity> {
    public name = 'Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBERepository';

    public proxy: Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEProxy;
    @NgVariable({
        mapping: 'mainId',
        originalDataType: 'String',
        category: "remote"
    })
    public mainId: any;

    public paginationInfo = {
        Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBEProxy, null);
    }
}