
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYWGCNListFrmControllerService as DGMOMGLHQYWGCNListFrmControllerService1 } from '../../services/dgmomglhqywgcnlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmydel1'
})
export class rootviewmodelmydel1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYWGCNListFrmControllerService1: DGMOMGLHQYWGCNListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mydel', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYWGCNListFrmControllerService1, 'mydel', args, context);
        });

    }
}