
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMEntity } from './entities/dgmomljcrksymentity';

import { Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMProxy } from './dgmomljcrksymproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/partreturnhistory_frm',
    entityType: Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMEntity
})
export class Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository extends BefRepository<Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMEntity> {
    public name = 'Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository';

    public proxy: Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMProxy, null);
    }
}