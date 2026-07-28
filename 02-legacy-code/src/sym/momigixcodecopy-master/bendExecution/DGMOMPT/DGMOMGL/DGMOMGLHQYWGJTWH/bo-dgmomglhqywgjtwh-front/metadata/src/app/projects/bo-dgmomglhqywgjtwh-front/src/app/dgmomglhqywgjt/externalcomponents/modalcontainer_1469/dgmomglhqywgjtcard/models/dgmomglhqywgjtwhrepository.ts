
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHEntity } from './entities/dgmomglhqywgjtwhentity';

import { Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHProxy } from './dgmomglhqywgjtwhproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqywgjtcard_frm',
    entityType: Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHEntity
})
export class Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHRepository extends BefRepository<Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHEntity> {
    public name = 'Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHRepository';

    public proxy: Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHProxy, null);
    }
}