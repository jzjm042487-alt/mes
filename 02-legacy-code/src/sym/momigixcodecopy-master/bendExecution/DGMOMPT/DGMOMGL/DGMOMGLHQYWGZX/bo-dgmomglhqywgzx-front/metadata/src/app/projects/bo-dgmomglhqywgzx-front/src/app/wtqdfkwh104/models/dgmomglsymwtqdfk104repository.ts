
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMWTQDFK104Entity } from './entities/dgmomglsymwtqdfk104entity';

import { DGMOMGLSYMWTQDFK104Proxy } from './dgmomglsymwtqdfk104proxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/wtqdfkwh104_frm',
    entityType: DGMOMGLSYMWTQDFK104Entity
})
export class DGMOMGLSYMWTQDFK104Repository extends BefRepository<DGMOMGLSYMWTQDFK104Entity> {
    public name = 'DGMOMGLSYMWTQDFK104Repository';

    public proxy: DGMOMGLSYMWTQDFK104Proxy;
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
        this.proxy = injector.get(DGMOMGLSYMWTQDFK104Proxy, null);
    }
}