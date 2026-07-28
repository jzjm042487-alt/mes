
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYWGCNListFrmControllerService as DGMOMGLHQYWGCNListFrmControllerService1 } from '../../services/dgmomglhqywgcnlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmysave1'
})
export class rootviewmodelmysave1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYWGCNListFrmControllerService1: DGMOMGLHQYWGCNListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysave', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYWGCNListFrmControllerService1, 'mysave', args, context);
        });

    }
}