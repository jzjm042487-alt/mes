
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMLJCRKSYMEntity } from './entities/dgmomljcrksymentity';

import { DGMOMLJCRKSYMProxy } from './dgmomljcrksymproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/partinehistory_frm',
    entityType: DGMOMLJCRKSYMEntity
})
export class DGMOMLJCRKSYMRepository extends BefRepository<DGMOMLJCRKSYMEntity> {
    public name = 'DGMOMLJCRKSYMRepository';

    public proxy: DGMOMLJCRKSYMProxy;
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
        this.proxy = injector.get(DGMOMLJCRKSYMProxy, null);
    }
}