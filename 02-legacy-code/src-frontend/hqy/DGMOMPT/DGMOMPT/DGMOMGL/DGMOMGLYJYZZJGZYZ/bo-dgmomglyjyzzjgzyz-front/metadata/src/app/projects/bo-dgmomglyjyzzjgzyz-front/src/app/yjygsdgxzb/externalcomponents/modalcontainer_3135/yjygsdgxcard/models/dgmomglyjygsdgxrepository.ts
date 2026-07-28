
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXEntity } from './entities/dgmomglyjygsdgxentity';

import { Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXProxy } from './dgmomglyjygsdgxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/yjygsdgxcard_frm',
    entityType: Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXEntity
})
export class Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXRepository extends BefRepository<Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXEntity> {
    public name = 'Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXRepository';

    public proxy: Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXProxy, null);
    }
}