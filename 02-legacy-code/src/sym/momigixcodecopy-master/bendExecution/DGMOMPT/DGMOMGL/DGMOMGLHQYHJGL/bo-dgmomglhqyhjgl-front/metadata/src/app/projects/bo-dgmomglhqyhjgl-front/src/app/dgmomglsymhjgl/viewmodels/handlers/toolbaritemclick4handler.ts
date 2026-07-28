
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMHJGLFrmControllerService as DGMOMGLSYMHJGLFrmControllerService1 } from '../../services/dgmomglsymhjgl_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick4'
})
export class toolBarItemClick4Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMHJGLFrmControllerService1: DGMOMGLSYMHJGLFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick4', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainIds}'
                    ];
            return this.invoke(this._DGMOMGLSYMHJGLFrmControllerService1, 'toolBarItemClick4', args, context);
        });

    }
}