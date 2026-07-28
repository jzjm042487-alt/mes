
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMPDMXFrmControllerService as DGMOMGLSYMPDMXFrmControllerService1 } from '../../services/dgmomglsympdmx_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick'
})
export class toolBarItemClickHandler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMPDMXFrmControllerService1: DGMOMGLSYMPDMXFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMPDMXFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}