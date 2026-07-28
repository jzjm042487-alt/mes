
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYPDMXFormFrmControllerService as DGMOMGLHQYPDMXFormFrmControllerService1 } from '../../services/dgmomglhqypdmxform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelinitload1'
})
export class Modalcontainer0593dgmomglhqypdmxformrootviewmodelinitload1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYPDMXFormFrmControllerService1: DGMOMGLHQYPDMXFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('initload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYPDMXFormFrmControllerService1, 'initload', args, context);
        });

    }
}