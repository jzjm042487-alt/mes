
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DgYjyheatTreatmentEntity } from './entities/dgyjyheattreatmententity';

import { DgYjyheatTreatmentProxy } from './dgyjyheattreatmentproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjyheattreatmentzfrom_frm',
    entityType: DgYjyheatTreatmentEntity
})
export class DgYjyheatTreatmentRepository extends BefRepository<DgYjyheatTreatmentEntity> {
    public name = 'DgYjyheatTreatmentRepository';

    public proxy: DgYjyheatTreatmentProxy;
    public paginationInfo = {
        DgYjyheatTreatmentEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DgYjyheatTreatmentProxy, null);
    }
}