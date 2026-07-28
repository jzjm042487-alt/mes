
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMLJCRKSYMEntity } from './entities/dgmomljcrksymentity';

import { DGMOMLJCRKSYMProxy } from './dgmomljcrksymproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljrkwh_frm',
    entityType: DGMOMLJCRKSYMEntity
})
export class DGMOMLJCRKSYMRepository extends BefRepository<DGMOMLJCRKSYMEntity> {
    public name = 'DGMOMLJCRKSYMRepository';

    public proxy: DGMOMLJCRKSYMProxy;
    @NgVariable({
        mapping: 'momjobnumberplanid',
        originalDataType: 'String',
        category: "remote"
    })
    public momjobnumberplanid: any;

    @NgVariable({
        mapping: 'momstoreid',
        originalDataType: 'String',
        category: "remote"
    })
    public momstoreid: any;

    @NgVariable({
        mapping: 'originalid',
        originalDataType: 'String',
        category: "remote"
    })
    public originalid: any;

    @NgVariable({
        mapping: 'reservoirareaid',
        originalDataType: 'String',
        category: "remote"
    })
    public reservoirareaid: any;

    @NgVariable({
        mapping: 'drawing',
        originalDataType: 'String',
        category: "remote"
    })
    public drawing: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMLJCRKSYMProxy, null);
    }
}