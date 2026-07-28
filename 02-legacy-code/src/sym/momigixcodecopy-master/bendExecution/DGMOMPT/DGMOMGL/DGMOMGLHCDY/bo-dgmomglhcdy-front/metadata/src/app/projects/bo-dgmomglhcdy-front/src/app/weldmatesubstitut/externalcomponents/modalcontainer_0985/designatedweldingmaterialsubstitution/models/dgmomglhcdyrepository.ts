
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYEntity } from './entities/dgmomglhcdyentity';

import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYProxy } from './dgmomglhcdyproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/designatedweldingmaterialsubstitution_frm',
    entityType: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYEntity
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository extends BefRepository<Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYEntity> {
    public name = 'Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository';

    public proxy: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYProxy, null);
    }
}