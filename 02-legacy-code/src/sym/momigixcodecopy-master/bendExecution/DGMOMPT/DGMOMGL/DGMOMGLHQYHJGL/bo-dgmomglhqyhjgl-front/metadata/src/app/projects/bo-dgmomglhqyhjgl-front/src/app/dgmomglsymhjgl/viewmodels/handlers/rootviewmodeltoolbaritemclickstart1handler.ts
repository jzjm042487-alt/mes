
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLFrmControllerService as DGMOMGLSYMHJGLFrmControllerService1 } from '../../services/dgmomglsymhjgl_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClickstart1'
})
export class rootviewmodeltoolBarItemClickstart1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLFrmControllerService1: DGMOMGLSYMHJGLFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClickstart', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMHJGLFrmControllerService1, 'toolBarItemClickstart', args, context);
        });

    }
}