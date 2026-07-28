
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer6460ljrkwhDGMOMLJCRKSYMEntity } from './entities/dgmomljcrksymentity';

import { Modalcontainer6460ljrkwhDGMOMLJCRKSYMProxy } from './dgmomljcrksymproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljrkwh_frm',
    entityType: Modalcontainer6460ljrkwhDGMOMLJCRKSYMEntity
})
export class Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository extends BefRepository<Modalcontainer6460ljrkwhDGMOMLJCRKSYMEntity> {
    public name = 'Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository';

    public proxy: Modalcontainer6460ljrkwhDGMOMLJCRKSYMProxy;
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
        this.proxy = injector.get(Modalcontainer6460ljrkwhDGMOMLJCRKSYMProxy, null);
    }
}