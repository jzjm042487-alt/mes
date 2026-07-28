
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { SteelballhqyEntity } from './entities/steelballhqyentity';

import { SteelballhqyProxy } from './steelballhqyproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/steelballhqy_frm',
    entityType: SteelballhqyEntity
})
export class SteelballhqyRepository extends BefRepository<SteelballhqyEntity> {
    public name = 'SteelballhqyRepository';

    public proxy: SteelballhqyProxy;
    public paginationInfo = {
        SteelballhqyEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(SteelballhqyProxy, null);
    }
}