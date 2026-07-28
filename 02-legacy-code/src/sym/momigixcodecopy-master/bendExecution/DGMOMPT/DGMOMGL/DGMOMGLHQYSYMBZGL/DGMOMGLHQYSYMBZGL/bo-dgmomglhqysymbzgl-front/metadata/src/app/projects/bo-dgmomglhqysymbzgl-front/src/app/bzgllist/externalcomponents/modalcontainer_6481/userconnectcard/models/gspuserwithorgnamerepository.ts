
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer6481userconnectcardGspUserWithOrgNameEntity } from './entities/gspuserwithorgnameentity';

import { Modalcontainer6481userconnectcardGspUserWithOrgNameProxy } from './gspuserwithorgnameproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/userconnectcard_frm',
    entityType: Modalcontainer6481userconnectcardGspUserWithOrgNameEntity
})
export class Modalcontainer6481userconnectcardGspUserWithOrgNameRepository extends BefRepository<Modalcontainer6481userconnectcardGspUserWithOrgNameEntity> {
    public name = 'Modalcontainer6481userconnectcardGspUserWithOrgNameRepository';

    public proxy: Modalcontainer6481userconnectcardGspUserWithOrgNameProxy;
    @NgVariable({
        mapping: 'mainId',
        originalDataType: 'String',
        category: "remote"
    })
    public mainId: any;

    public paginationInfo = {
        Modalcontainer6481userconnectcardGspUserWithOrgNameEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer6481userconnectcardGspUserWithOrgNameProxy, null);
    }
}