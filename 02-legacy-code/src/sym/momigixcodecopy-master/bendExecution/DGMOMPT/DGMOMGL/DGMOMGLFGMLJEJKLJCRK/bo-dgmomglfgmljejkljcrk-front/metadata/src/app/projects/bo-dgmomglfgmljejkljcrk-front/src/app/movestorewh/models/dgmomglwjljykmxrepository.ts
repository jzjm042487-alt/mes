
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { DGMOMGLWJLJYKMXEntity } from './entities/dgmomglwjljykmxentity';

import { DGMOMGLWJLJYKMXProxy } from './dgmomglwjljykmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/movestorewh_frm',
    entityType: DGMOMGLWJLJYKMXEntity
})
export class DGMOMGLWJLJYKMXRepository extends BefRepository<DGMOMGLWJLJYKMXEntity> {
    public name = 'DGMOMGLWJLJYKMXRepository';

    public proxy: DGMOMGLWJLJYKMXProxy;
    @NgVariable({
        mapping: 'momstoreid',
        originalDataType: 'String',
        category: "remote"
    })
    public momstoreid: any;

    @NgVariable({
        mapping: 'momjobnumberplanid',
        originalDataType: 'String',
        category: "remote"
    })
    public momjobnumberplanid: any;

    @NgVariable({
        mapping: 'originalid',
        originalDataType: 'String',
        category: "remote"
    })
    public originalid: any;

    @NgVariable({
        mapping: 'reservoirareaid',
        originalDataType: 'String',
        category: "remote"
    })
    public reservoirareaid: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(DGMOMGLWJLJYKMXProxy, null);
    }
}