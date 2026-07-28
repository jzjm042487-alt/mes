
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMHQYZPJTEntity } from './entities/dgmomhqyzpjtentity';

import { DGMOMHQYZPJTProxy } from './dgmomhqyzpjtproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyzpjtwh_frm',
    entityType: DGMOMHQYZPJTEntity
})
export class DGMOMHQYZPJTRepository extends BefRepository<DGMOMHQYZPJTEntity> {
    public name = 'DGMOMHQYZPJTRepository';

    public proxy: DGMOMHQYZPJTProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMHQYZPJTProxy, null);
    }
}