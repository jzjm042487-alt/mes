
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer1383selectreportuserAboutUsersEntity } from './entities/aboutusersentity';

import { Modalcontainer1383selectreportuserAboutUsersProxy } from './aboutusersproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gzglanduservo',
    entityType: Modalcontainer1383selectreportuserAboutUsersEntity
})
export class Modalcontainer1383selectreportuserAboutUsersRepository extends BefRepository<Modalcontainer1383selectreportuserAboutUsersEntity> {
    public name = 'Modalcontainer1383selectreportuserAboutUsersRepository';

    public proxy: Modalcontainer1383selectreportuserAboutUsersProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer1383selectreportuserAboutUsersProxy, null);
    }
}