
import { Injectable, Injector } from '@angular/core';
import { NgRepository } from '@farris/devkit';
import { BefRepository, NgVariable } from '@farris/bef';
import { KeyprocessmanhqyVoEntity } from './entities/keyprocessmanhqyvoentity';

import { KeyprocessmanhqyVoProxy } from './keyprocessmanhqyvoproxy';

@Injectable()
@NgRepository({
    apiUrl: 'api/dgmompt/dgmomgl/v1.0/keyprocessmanhqyvo',
    entityType: KeyprocessmanhqyVoEntity
})
export class KeyprocessmanhqyVoRepository extends BefRepository<KeyprocessmanhqyVoEntity> {
    public name = 'KeyprocessmanhqyVoRepository';

    public proxy: KeyprocessmanhqyVoProxy;
    public paginationInfo = {
    };
    constructor(injector: Injector) {
        super(injector);
        this.proxy = injector.get(KeyprocessmanhqyVoProxy, null);
    }
}