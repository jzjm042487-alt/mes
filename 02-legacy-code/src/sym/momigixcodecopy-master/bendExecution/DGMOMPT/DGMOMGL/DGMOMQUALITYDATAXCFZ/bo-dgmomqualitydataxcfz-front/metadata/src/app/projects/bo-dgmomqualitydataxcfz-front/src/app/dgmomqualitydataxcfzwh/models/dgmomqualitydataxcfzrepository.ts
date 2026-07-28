
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMQUALITYDATAXCFZEntity } from './entities/dgmomqualitydataxcfzentity';

import { DGMOMQUALITYDATAXCFZProxy } from './dgmomqualitydataxcfzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomqualitydataxcfzwh_frm',
    entityType: DGMOMQUALITYDATAXCFZEntity
})
export class DGMOMQUALITYDATAXCFZRepository extends BefRepository<DGMOMQUALITYDATAXCFZEntity> {
    public name = 'DGMOMQUALITYDATAXCFZRepository';

    public proxy: DGMOMQUALITYDATAXCFZProxy;
    public paginationInfo = {
        DGMOMQUALITYDATAXCFZEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMQUALITYDATAXCFZProxy, null);
    }
}