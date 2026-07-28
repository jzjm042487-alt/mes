
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DgYjyChangeFactorsEntity } from './entities/dgyjychangefactorsentity';

import { DgYjyChangeFactorsProxy } from './dgyjychangefactorsproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjychangefactorsfromz_frm',
    entityType: DgYjyChangeFactorsEntity
})
export class DgYjyChangeFactorsRepository extends BefRepository<DgYjyChangeFactorsEntity> {
    public name = 'DgYjyChangeFactorsRepository';

    public proxy: DgYjyChangeFactorsProxy;
    public paginationInfo = {
        DgYjyChangeFactorsEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DgYjyChangeFactorsProxy, null);
    }
}