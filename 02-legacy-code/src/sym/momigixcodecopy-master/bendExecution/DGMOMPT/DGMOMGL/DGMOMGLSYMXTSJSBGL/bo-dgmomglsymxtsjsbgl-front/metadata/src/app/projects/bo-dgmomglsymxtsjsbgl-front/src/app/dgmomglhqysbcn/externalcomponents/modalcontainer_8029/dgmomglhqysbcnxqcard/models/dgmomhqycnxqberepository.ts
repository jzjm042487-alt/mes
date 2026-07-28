
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeEntity } from './entities/dgmomhqycnxqbeentity';

import { Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeProxy } from './dgmomhqycnxqbeproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqysbcnxqcard_frm',
    entityType: Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeEntity
})
export class Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeRepository extends BefRepository<Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeEntity> {
    public name = 'Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeRepository';

    public proxy: Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeProxy, null);
    }
}