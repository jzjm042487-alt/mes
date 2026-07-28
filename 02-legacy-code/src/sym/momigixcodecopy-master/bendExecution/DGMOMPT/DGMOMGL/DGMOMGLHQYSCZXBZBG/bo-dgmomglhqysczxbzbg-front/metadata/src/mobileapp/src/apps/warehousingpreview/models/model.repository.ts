
import { Injector } from '@farris/mobile-devkit';
import { BefRepository, VariablePropMeta } from '@farris/mobile-bef';
import { DGMOMGLSCZXBZBGEntity } from './entities/dgmomglsczxbzbgentity.entity';

import { DGMOMGLSCZXBZBGProxy } from './model.proxy';

export class ModelRepository extends BefRepository<DGMOMGLSCZXBZBGEntity> {
    public name = 'DGMOMGLSCZXBZBGRepository';

    public apiProxyType = DGMOMGLSCZXBZBGProxy;
    public entityType = DGMOMGLSCZXBZBGEntity;
    public paginationInfo = {
        pageSize: 0
    };
    constructor(injector: Injector) {
        super(injector);
        this.init();
    }
}