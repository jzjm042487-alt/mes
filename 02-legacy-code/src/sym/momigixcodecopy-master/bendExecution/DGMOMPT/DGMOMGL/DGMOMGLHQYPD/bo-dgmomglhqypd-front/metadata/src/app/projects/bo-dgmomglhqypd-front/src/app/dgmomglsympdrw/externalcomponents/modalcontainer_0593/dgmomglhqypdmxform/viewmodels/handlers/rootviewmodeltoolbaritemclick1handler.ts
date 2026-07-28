
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYPDMXFormFrmControllerService as DGMOMGLHQYPDMXFormFrmControllerService1 } from '../../services/dgmomglhqypdmxform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class Modalcontainer0593dgmomglhqypdmxformrootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYPDMXFormFrmControllerService1: DGMOMGLHQYPDMXFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainId}'
                    ];
            return this.invoke(this._DGMOMGLHQYPDMXFormFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}