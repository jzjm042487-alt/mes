
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DgYjyFurnaceRulesEntity } from './entities/dgyjyfurnacerulesentity';

import { DgYjyFurnaceRulesProxy } from './dgyjyfurnacerulesproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjyfurnaceruleszfrom_frm',
    entityType: DgYjyFurnaceRulesEntity
})
export class DgYjyFurnaceRulesRepository extends BefRepository<DgYjyFurnaceRulesEntity> {
    public name = 'DgYjyFurnaceRulesRepository';

    public proxy: DgYjyFurnaceRulesProxy;
    public paginationInfo = {
        DgYjyFurnaceRulesEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DgYjyFurnaceRulesProxy, null);
    }
}