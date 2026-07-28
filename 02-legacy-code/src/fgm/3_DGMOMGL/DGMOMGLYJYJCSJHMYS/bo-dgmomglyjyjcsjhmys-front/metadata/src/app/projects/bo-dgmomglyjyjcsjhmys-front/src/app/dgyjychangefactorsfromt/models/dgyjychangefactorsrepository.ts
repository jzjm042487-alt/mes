
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DgYjyChangeFactorsEntity } from './entities/dgyjychangefactorsentity';

import { DgYjyChangeFactorsProxy } from './dgyjychangefactorsproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjychangefactorsfromt_frm',
    entityType: DgYjyChangeFactorsEntity
})
export class DgYjyChangeFactorsRepository extends BefRepository<DgYjyChangeFactorsEntity> {
    public name = 'DgYjyChangeFactorsRepository';

    public proxy: DgYjyChangeFactorsProxy;
    @NgVariable({
        mapping: 'momAffFactoryid',
        originalDataType: 'String',
        category: "remote"
    })
    public momAffFactoryid: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DgYjyChangeFactorsProxy, null);
    }
}