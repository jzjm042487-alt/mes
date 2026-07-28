
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMBZGLWHFormFrmControllerService as DGMOMGLSYMBZGLWHFormFrmControllerService1 } from '../../services/dgmomglsymbzglwhform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momAffFactoryClear'
})
export class Modalcontainer4239dgmomglsymbzglwhformmomAffFactoryClearHandler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMBZGLWHFormFrmControllerService1: DGMOMGLSYMBZGLWHFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momAffFactoryClear', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMBZGLWHFormFrmControllerService1, 'momAffFactoryClear', args, context);
        });

    }
}