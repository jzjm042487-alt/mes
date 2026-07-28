
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Entity } from './entities/dgmomglsymwtqdfk104entity';

import { Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Proxy } from './dgmomglsymwtqdfk104proxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/wtqdfkwh104_frm',
    entityType: Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Entity
})
export class Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository extends BefRepository<Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Entity> {
    public name = 'Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository';

    public proxy: Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Proxy;
    @NgVariable({
        mapping: 'bffSysFormConfigId',
        originalDataType: 'String',
        category: "remote"
    })
    public bffSysFormConfigId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Proxy, null);
    }
}