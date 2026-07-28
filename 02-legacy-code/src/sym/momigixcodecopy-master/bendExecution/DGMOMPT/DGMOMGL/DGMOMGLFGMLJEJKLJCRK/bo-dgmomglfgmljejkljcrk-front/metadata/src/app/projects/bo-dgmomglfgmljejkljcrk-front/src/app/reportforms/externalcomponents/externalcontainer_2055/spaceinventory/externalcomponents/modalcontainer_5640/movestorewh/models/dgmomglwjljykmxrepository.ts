
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer5640movestorewhDGMOMGLWJLJYKMXEntity } from './entities/dgmomglwjljykmxentity';

import { Modalcontainer5640movestorewhDGMOMGLWJLJYKMXProxy } from './dgmomglwjljykmxproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/movestorewh_frm',
    entityType: Modalcontainer5640movestorewhDGMOMGLWJLJYKMXEntity
})
export class Modalcontainer5640movestorewhDGMOMGLWJLJYKMXRepository extends BefRepository<Modalcontainer5640movestorewhDGMOMGLWJLJYKMXEntity> {
    public name = 'Modalcontainer5640movestorewhDGMOMGLWJLJYKMXRepository';

    public proxy: Modalcontainer5640movestorewhDGMOMGLWJLJYKMXProxy;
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
        this.proxy = injector.get(Modalcontainer5640movestorewhDGMOMGLWJLJYKMXProxy, null);
    }
}