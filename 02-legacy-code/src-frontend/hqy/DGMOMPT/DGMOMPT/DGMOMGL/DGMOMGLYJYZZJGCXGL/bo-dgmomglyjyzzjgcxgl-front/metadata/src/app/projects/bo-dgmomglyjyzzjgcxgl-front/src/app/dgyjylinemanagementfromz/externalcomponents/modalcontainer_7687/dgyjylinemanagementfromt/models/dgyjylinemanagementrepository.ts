
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity } from './entities/dgyjylinemanagemententity';

import { Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy } from './dgyjylinemanagementproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromt_frm',
    entityType: Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity
})
export class Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository extends BefRepository<Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity> {
    public name = 'Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository';

    public proxy: Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy, null);
    }
}