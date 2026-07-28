
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTEntity } from './entities/dgmomhqyzpjtentity';

import { Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTProxy } from './dgmomhqyzpjtproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyzpjtwh_frm',
    entityType: Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTEntity
})
export class Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTRepository extends BefRepository<Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTEntity> {
    public name = 'Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTRepository';

    public proxy: Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTProxy, null);
    }
}