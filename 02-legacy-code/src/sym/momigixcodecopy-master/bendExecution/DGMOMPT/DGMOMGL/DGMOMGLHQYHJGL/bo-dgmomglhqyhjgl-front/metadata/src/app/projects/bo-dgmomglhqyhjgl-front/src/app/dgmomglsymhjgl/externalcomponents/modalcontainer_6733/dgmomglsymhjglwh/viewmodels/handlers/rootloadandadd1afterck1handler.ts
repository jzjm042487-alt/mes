
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLWHFrmControllerService as DGMOMGLSYMHJGLWHFrmControllerService1 } from '../../services/dgmomglsymhjglwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootLoadAndAdd1afterck1'
})
export class Modalcontainer6733dgmomglsymhjglwhrootLoadAndAdd1afterck1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLWHFrmControllerService1: DGMOMGLSYMHJGLWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('loadAndAdd1afterck', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMHJGLWHFrmControllerService1, 'loadAndAdd1afterck', args, context);
        });

    }
}