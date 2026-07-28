
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DgYjylineManagementEntity } from './entities/dgyjylinemanagemententity';

import { DgYjylineManagementProxy } from './dgyjylinemanagementproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromz_frm',
    entityType: DgYjylineManagementEntity
})
export class DgYjylineManagementRepository extends BefRepository<DgYjylineManagementEntity> {
    public name = 'DgYjylineManagementRepository';

    public proxy: DgYjylineManagementProxy;
    public paginationInfo = {
        DgYjylineManagementEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DgYjylineManagementProxy, null);
    }
}