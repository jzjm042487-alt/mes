
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GspUserWithOrgNameEntity } from './entities/gspuserwithorgnameentity';

import { GspUserWithOrgNameProxy } from './gspuserwithorgnameproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/userconnectcard_frm',
    entityType: GspUserWithOrgNameEntity
})
export class GspUserWithOrgNameRepository extends BefRepository<GspUserWithOrgNameEntity> {
    public name = 'GspUserWithOrgNameRepository';

    public proxy: GspUserWithOrgNameProxy;
    @NgVariable({
        mapping: 'mainId',
        originalDataType: 'String',
        category: "remote"
    })
    public mainId: any;

    public paginationInfo = {
        GspUserWithOrgNameEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GspUserWithOrgNameProxy, null);
    }
}