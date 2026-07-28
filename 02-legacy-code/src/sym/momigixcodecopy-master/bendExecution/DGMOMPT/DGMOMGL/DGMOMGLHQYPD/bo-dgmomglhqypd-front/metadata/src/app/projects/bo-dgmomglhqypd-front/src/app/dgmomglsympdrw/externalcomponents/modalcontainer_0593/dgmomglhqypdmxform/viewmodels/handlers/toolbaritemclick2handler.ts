
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYPDMXFormFrmControllerService as DGMOMGLHQYPDMXFormFrmControllerService1 } from '../../services/dgmomglhqypdmxform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick2'
})
export class Modalcontainer0593dgmomglhqypdmxformtoolBarItemClick2Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYPDMXFormFrmControllerService1: DGMOMGLHQYPDMXFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYPDMXFormFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}