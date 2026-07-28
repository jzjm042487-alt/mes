
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMBZGLWHFormFrmControllerService as DGMOMGLSYMBZGLWHFormFrmControllerService1 } from '../../services/dgmomglsymbzglwhform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelmomProductionLineMomProductionLineMomLineNameLookupPicking1'
})
export class Modalcontainer4239dgmomglsymbzglwhformbasicformviewmodelmomProductionLineMomProductionLineMomLineNameLookupPicking1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMBZGLWHFormFrmControllerService1: DGMOMGLSYMBZGLWHFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momProductionLineMomProductionLineMomLineNameLookupPicking', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}'
                    ];
            return this.invoke(this._DGMOMGLSYMBZGLWHFormFrmControllerService1, 'momProductionLineMomProductionLineMomLineNameLookupPicking', args, context);
        });

    }
}