
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMHQYCNXQBeEntity } from './entities/dgmomhqycnxqbeentity';

import { DGMOMHQYCNXQBeProxy } from './dgmomhqycnxqbeproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqysbcnxqcard_frm',
    entityType: DGMOMHQYCNXQBeEntity
})
export class DGMOMHQYCNXQBeRepository extends BefRepository<DGMOMHQYCNXQBeEntity> {
    public name = 'DGMOMHQYCNXQBeRepository';

    public proxy: DGMOMHQYCNXQBeProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMHQYCNXQBeProxy, null);
    }
}