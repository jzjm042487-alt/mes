
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GspUserWithOrgNameEntity } from './entities/gspuserwithorgnameentity';

import { GspUserWithOrgNameProxy } from './gspuserwithorgnameproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymbzglglyhform_frm',
    entityType: GspUserWithOrgNameEntity
})
export class GspUserWithOrgNameRepository extends BefRepository<GspUserWithOrgNameEntity> {
    public name = 'GspUserWithOrgNameRepository';

    public proxy: GspUserWithOrgNameProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GspUserWithOrgNameProxy, null);
    }
}