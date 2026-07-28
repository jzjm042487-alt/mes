
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLFrmControllerService as DGMOMGLSYMHJGLFrmControllerService1 } from '../../services/dgmomglsymhjgl_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmydel1'
})
export class rootviewmodelmydel1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLFrmControllerService1: DGMOMGLSYMHJGLFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mydel', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMHJGLFrmControllerService1, 'mydel', args, context);
        });

    }
}