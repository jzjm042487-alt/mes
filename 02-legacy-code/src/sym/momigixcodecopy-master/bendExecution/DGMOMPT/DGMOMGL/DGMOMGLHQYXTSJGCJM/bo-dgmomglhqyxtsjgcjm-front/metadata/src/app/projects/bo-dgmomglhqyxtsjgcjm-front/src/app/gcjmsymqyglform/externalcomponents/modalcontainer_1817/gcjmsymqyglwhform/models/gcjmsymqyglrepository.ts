
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLEntity } from './entities/gcjmsymqyglentity';

import { Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLProxy } from './gcjmsymqyglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmsymqyglwhform_frm',
    entityType: Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLEntity
})
export class Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLRepository extends BefRepository<Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLEntity> {
    public name = 'Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLRepository';

    public proxy: Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer1817gcjmsymqyglwhformGCJMSYMQYGLProxy, null);
    }
}