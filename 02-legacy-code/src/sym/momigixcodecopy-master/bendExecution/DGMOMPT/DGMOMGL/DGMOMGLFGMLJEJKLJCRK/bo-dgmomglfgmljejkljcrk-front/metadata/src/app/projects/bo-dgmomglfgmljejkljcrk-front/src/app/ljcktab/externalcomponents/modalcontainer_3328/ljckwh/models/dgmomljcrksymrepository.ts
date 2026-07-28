
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer3328ljckwhDGMOMLJCRKSYMEntity } from './entities/dgmomljcrksymentity';

import { Modalcontainer3328ljckwhDGMOMLJCRKSYMProxy } from './dgmomljcrksymproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljckwh_frm',
    entityType: Modalcontainer3328ljckwhDGMOMLJCRKSYMEntity
})
export class Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository extends BefRepository<Modalcontainer3328ljckwhDGMOMLJCRKSYMEntity> {
    public name = 'Modalcontainer3328ljckwhDGMOMLJCRKSYMRepository';

    public proxy: Modalcontainer3328ljckwhDGMOMLJCRKSYMProxy;
    @NgVariable({
        mapping: 'momjobnumberplanidck',
        originalDataType: 'String',
        category: "remote"
    })
    public momjobnumberplanidck: any;

    @NgVariable({
        mapping: 'momstoreidck',
        originalDataType: 'String',
        category: "remote"
    })
    public momstoreidck: any;

    @NgVariable({
        mapping: 'reservoirareaidck',
        originalDataType: 'String',
        category: "remote"
    })
    public reservoirareaidck: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer3328ljckwhDGMOMLJCRKSYMProxy, null);
    }
}