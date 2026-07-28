
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLFrmControllerService as DGMOMGLSYMHJGLFrmControllerService1 } from '../../services/dgmomglsymhjgl_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick51'
})
export class rootviewmodeltoolBarItemClick51Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLFrmControllerService1: DGMOMGLSYMHJGLFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick5', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainIds}'
                    ];
            return this.invoke(this._DGMOMGLSYMHJGLFrmControllerService1, 'toolBarItemClick5', args, context);
        });

    }
}