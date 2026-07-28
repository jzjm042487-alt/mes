
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLWHFrmControllerService as DGMOMGLSYMHJGLWHFrmControllerService1 } from '../../services/dgmomglsymhjglwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class Modalcontainer6733dgmomglsymhjglwhrootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLWHFrmControllerService1: DGMOMGLSYMHJGLWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMHJGLWHFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}