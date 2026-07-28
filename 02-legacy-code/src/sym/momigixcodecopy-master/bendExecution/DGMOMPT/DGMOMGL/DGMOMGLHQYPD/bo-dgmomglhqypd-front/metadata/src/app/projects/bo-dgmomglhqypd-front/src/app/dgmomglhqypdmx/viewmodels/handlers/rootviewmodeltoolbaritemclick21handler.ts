
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYPDMXFrmControllerService as DGMOMGLHQYPDMXFrmControllerService1 } from '../../services/dgmomglhqypdmx_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick21'
})
export class rootviewmodeltoolBarItemClick21Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYPDMXFrmControllerService1: DGMOMGLHQYPDMXFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYPDMXFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}