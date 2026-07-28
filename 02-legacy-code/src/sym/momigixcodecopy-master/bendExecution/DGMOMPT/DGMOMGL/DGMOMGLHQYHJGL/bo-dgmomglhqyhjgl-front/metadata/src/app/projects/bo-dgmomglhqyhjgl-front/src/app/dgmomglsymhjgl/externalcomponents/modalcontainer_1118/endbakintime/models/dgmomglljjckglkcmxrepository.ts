
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXEntity } from './entities/dgmomglljjckglkcmxentity';

import { Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXProxy } from './dgmomglljjckglkcmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/endbakintime_frm',
    entityType: Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXEntity
})
export class Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXRepository extends BefRepository<Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXEntity> {
    public name = 'Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXRepository';

    public proxy: Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer1118endbakintimeDGMOMGLLJJCKGLKCMXProxy, null);
    }
}