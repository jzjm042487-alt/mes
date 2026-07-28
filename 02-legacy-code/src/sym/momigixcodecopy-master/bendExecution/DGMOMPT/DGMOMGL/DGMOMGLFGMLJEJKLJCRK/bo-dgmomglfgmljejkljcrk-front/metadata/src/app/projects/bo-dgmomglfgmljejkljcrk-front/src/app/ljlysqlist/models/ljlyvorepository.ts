
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { LJLYVOEntity } from './entities/ljlyvoentity';

import { LJLYVOProxy } from './ljlyvoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/ljlyvo',
    entityType: LJLYVOEntity
})
export class LJLYVORepository extends BefRepository<LJLYVOEntity> {
    public name = 'LJLYVORepository';

    public proxy: LJLYVOProxy;
    public paginationInfo = {
        LJLYVOEntity: {
            pageSize: 50,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(LJLYVOProxy, null);
    }
}