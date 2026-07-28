
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameEntity } from './entities/gspuserwithorgnameentity';

import { Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameProxy } from './gspuserwithorgnameproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglsymbzglglyhform_frm',
    entityType: Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameEntity
})
export class Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameRepository extends BefRepository<Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameEntity> {
    public name = 'Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameRepository';

    public proxy: Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameProxy, null);
    }
}