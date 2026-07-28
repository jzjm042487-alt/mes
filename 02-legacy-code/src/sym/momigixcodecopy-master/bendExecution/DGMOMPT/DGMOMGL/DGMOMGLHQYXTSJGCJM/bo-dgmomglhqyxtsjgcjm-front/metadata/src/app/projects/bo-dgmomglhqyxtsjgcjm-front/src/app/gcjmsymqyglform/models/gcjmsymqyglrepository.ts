
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { GCJMSYMQYGLEntity } from './entities/gcjmsymqyglentity';

import { GCJMSYMQYGLProxy } from './gcjmsymqyglproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/gcjmsymqyglform_frm',
    entityType: GCJMSYMQYGLEntity
})
export class GCJMSYMQYGLRepository extends BefRepository<GCJMSYMQYGLEntity> {
    public name = 'GCJMSYMQYGLRepository';

    public proxy: GCJMSYMQYGLProxy;
    public paginationInfo = {
        GCJMSYMQYGLEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(GCJMSYMQYGLProxy, null);
    }
}