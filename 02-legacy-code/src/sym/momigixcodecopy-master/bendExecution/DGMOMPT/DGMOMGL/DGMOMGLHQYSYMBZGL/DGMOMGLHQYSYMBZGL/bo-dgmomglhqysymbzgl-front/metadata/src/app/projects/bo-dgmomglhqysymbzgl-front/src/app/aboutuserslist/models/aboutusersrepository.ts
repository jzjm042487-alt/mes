
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { AboutUsersEntity } from './entities/aboutusersentity';

import { AboutUsersProxy } from './aboutusersproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm',
    entityType: AboutUsersEntity
})
export class AboutUsersRepository extends BefRepository<AboutUsersEntity> {
    public name = 'AboutUsersRepository';

    public proxy: AboutUsersProxy;
    public paginationInfo = {
        AboutUsersEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(AboutUsersProxy, null);
    }
}