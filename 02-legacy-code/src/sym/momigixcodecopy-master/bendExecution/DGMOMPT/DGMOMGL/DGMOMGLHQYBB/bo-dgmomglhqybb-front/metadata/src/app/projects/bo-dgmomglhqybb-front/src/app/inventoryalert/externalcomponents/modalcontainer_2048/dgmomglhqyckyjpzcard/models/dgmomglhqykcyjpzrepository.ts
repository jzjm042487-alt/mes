
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZEntity } from './entities/dgmomglhqykcyjpzentity';

import { Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZProxy } from './dgmomglhqykcyjpzproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglhqyckyjpzcard_frm',
    entityType: Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZEntity
})
export class Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZRepository extends BefRepository<Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZEntity> {
    public name = 'Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZRepository';

    public proxy: Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZProxy;
    public paginationInfo = {
        Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZEntity: {
            pageSize: 20,
        }
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZProxy, null);
    }
}