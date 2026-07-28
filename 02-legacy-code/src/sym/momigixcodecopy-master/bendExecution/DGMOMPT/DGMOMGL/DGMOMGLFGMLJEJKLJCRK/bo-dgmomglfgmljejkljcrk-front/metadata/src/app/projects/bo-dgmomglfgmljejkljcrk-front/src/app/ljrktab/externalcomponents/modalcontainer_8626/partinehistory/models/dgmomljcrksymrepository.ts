
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer8626partinehistoryDGMOMLJCRKSYMEntity } from './entities/dgmomljcrksymentity';

import { Modalcontainer8626partinehistoryDGMOMLJCRKSYMProxy } from './dgmomljcrksymproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/partinehistory_frm',
    entityType: Modalcontainer8626partinehistoryDGMOMLJCRKSYMEntity
})
export class Modalcontainer8626partinehistoryDGMOMLJCRKSYMRepository extends BefRepository<Modalcontainer8626partinehistoryDGMOMLJCRKSYMEntity> {
    public name = 'Modalcontainer8626partinehistoryDGMOMLJCRKSYMRepository';

    public proxy: Modalcontainer8626partinehistoryDGMOMLJCRKSYMProxy;
    @NgVariable({
        mapping: 'originalid',
        originalDataType: 'String',
        category: "remote"
    })
    public originalid: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer8626partinehistoryDGMOMLJCRKSYMProxy, null);
    }
}