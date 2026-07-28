
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXEntity } from './entities/dgmomglljjckglkcmxentity';

import { Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXProxy } from './dgmomglljjckglkcmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/startbakingtime_frm',
    entityType: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXEntity
})
export class Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXRepository extends BefRepository<Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXEntity> {
    public name = 'Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXRepository';

    public proxy: Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer7138startbakingtimeDGMOMGLLJJCKGLKCMXProxy, null);
    }
}