
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { MajorProcessesManageVoEntity } from './entities/majorprocessesmanagevoentity';

import { MajorProcessesManageVoProxy } from './majorprocessesmanagevoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/majorprocessesmanagevo',
    entityType: MajorProcessesManageVoEntity
})
export class MajorProcessesManageVoRepository extends BefRepository<MajorProcessesManageVoEntity> {
    public name = 'MajorProcessesManageVoRepository';

    public proxy: MajorProcessesManageVoProxy;
    public paginationInfo = {
        MajorProcessesManageVoEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(MajorProcessesManageVoProxy, null);
    }
}