
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsEntity } from './entities/unconvenlweldtemsentity';

import { Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsProxy } from './unconvenlweldtemsproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/unweldtesymhqycard_frm',
    entityType: Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsEntity
})
export class Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsRepository extends BefRepository<Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsEntity> {
    public name = 'Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsRepository';

    public proxy: Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsProxy, null);
    }
}