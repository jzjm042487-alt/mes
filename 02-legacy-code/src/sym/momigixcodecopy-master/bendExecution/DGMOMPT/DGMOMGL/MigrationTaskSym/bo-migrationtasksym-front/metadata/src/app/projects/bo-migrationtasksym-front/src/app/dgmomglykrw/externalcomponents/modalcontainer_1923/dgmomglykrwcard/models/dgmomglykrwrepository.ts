
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWEntity } from './entities/dgmomglykrwentity';

import { Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWProxy } from './dgmomglykrwproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgmomglykrwcard_frm',
    entityType: Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWEntity
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository extends BefRepository<Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWEntity> {
    public name = 'Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository';

    public proxy: Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWProxy;
    @NgVariable({
        mapping: 'materialcode',
        originalDataType: 'String',
        category: "remote"
    })
    public materialcode: any;

    @NgVariable({
        mapping: 'ckId',
        originalDataType: 'String',
        category: "remote"
    })
    public ckId: any;

    @NgVariable({
        mapping: 'status',
        originalDataType: 'String',
        category: "remote"
    })
    public status: any;

    @NgVariable({
        mapping: 'materialId',
        originalDataType: 'String',
        category: "remote"
    })
    public materialId: any;

    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWProxy, null);
    }
}