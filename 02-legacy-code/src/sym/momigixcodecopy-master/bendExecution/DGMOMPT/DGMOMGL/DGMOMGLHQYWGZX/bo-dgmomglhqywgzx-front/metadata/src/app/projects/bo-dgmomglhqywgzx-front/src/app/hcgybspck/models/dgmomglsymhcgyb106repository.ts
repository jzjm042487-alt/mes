
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLSYMHCGYB106Entity } from './entities/dgmomglsymhcgyb106entity';

import { DGMOMGLSYMHCGYB106Proxy } from './dgmomglsymhcgyb106proxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/hcgybspck_frm',
    entityType: DGMOMGLSYMHCGYB106Entity
})
export class DGMOMGLSYMHCGYB106Repository extends BefRepository<DGMOMGLSYMHCGYB106Entity> {
    public name = 'DGMOMGLSYMHCGYB106Repository';

    public proxy: DGMOMGLSYMHCGYB106Proxy;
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
        this.proxy = injector.get(DGMOMGLSYMHCGYB106Proxy, null);
    }
}