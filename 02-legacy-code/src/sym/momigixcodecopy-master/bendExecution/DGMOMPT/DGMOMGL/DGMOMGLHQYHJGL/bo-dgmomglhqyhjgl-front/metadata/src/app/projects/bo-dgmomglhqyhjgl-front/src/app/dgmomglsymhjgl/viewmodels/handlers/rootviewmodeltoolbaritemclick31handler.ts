
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLFrmControllerService as DGMOMGLSYMHJGLFrmControllerService1 } from '../../services/dgmomglsymhjgl_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick31'
})
export class rootviewmodeltoolBarItemClick31Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLFrmControllerService1: DGMOMGLSYMHJGLFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick3', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMHJGLFrmControllerService1, 'toolBarItemClick3', args, context);
        });

    }
}