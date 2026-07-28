
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMBZGLGLYHFormFrmControllerService as DGMOMGLSYMBZGLGLYHFormFrmControllerService1 } from '../../services/dgmomglsymbzglglyhform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelinit1'
})
export class Modalcontainer5343dgmomglsymbzglglyhformrootviewmodelinit1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMBZGLGLYHFormFrmControllerService1: DGMOMGLSYMBZGLGLYHFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('init', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMBZGLGLYHFormFrmControllerService1, 'init', args, context);
        });

    }
}