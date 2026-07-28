
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer6126partouthistoryDGMOMLJCRKSYMEntity } from './entities/dgmomljcrksymentity';

import { Modalcontainer6126partouthistoryDGMOMLJCRKSYMProxy } from './dgmomljcrksymproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/partouthistory_frm',
    entityType: Modalcontainer6126partouthistoryDGMOMLJCRKSYMEntity
})
export class Modalcontainer6126partouthistoryDGMOMLJCRKSYMRepository extends BefRepository<Modalcontainer6126partouthistoryDGMOMLJCRKSYMEntity> {
    public name = 'Modalcontainer6126partouthistoryDGMOMLJCRKSYMRepository';

    public proxy: Modalcontainer6126partouthistoryDGMOMLJCRKSYMProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer6126partouthistoryDGMOMLJCRKSYMProxy, null);
    }
}