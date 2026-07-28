
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { LJJYHHJLEntity } from './entities/ljjyhhjlentity';

import { LJJYHHJLProxy } from './ljjyhhjlproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljjyhhlist_frm',
    entityType: LJJYHHJLEntity
})
export class LJJYHHJLRepository extends BefRepository<LJJYHHJLEntity> {
    public name = 'LJJYHHJLRepository';

    public proxy: LJJYHHJLProxy;
    public paginationInfo = {
        LJJYHHJLEntity: {
            pageSize: 50,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(LJJYHHJLProxy, null);
    }
}