
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKEntity } from './entities/dgmomglhqyhjjttkentity';

import { Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKProxy } from './dgmomglhqyhjjttkproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/sketchlibrarywh_frm',
    entityType: Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKEntity
})
export class Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKRepository extends BefRepository<Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKEntity> {
    public name = 'Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKRepository';

    public proxy: Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer8872sketchlibrarywhDGMOMGLHQYHJJTTKProxy, null);
    }
}