
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsEntity } from './entities/dgyjychangefactorsentity';

import { Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsProxy } from './dgyjychangefactorsproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjychangefactorsfromt_frm',
    entityType: Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsEntity
})
export class Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsRepository extends BefRepository<Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsEntity> {
    public name = 'Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsRepository';

    public proxy: Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsProxy;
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
        this.proxy = injector.get(Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsProxy, null);
    }
}