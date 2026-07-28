
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { QTRKVOEntity } from './entities/qtrkvoentity';

import { QTRKVOProxy } from './qtrkvoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/qtrkvo',
    entityType: QTRKVOEntity
})
export class QTRKVORepository extends BefRepository<QTRKVOEntity> {
    public name = 'QTRKVORepository';

    public proxy: QTRKVOProxy;
    public paginationInfo = {
        QTRKVOEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(QTRKVOProxy, null);
    }
}