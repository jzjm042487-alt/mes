
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Externalcontainer4890aboutuserslistAboutUsersEntity } from './entities/aboutusersentity';

import { Externalcontainer4890aboutuserslistAboutUsersProxy } from './aboutusersproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm',
    entityType: Externalcontainer4890aboutuserslistAboutUsersEntity
})
export class Externalcontainer4890aboutuserslistAboutUsersRepository extends BefRepository<Externalcontainer4890aboutuserslistAboutUsersEntity> {
    public name = 'Externalcontainer4890aboutuserslistAboutUsersRepository';

    public proxy: Externalcontainer4890aboutuserslistAboutUsersProxy;
    public paginationInfo = {
        Externalcontainer4890aboutuserslistAboutUsersEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Externalcontainer4890aboutuserslistAboutUsersProxy, null);
    }
}