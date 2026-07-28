
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYBLCNListFrmControllerService as DGMOMGLHQYBLCNListFrmControllerService1 } from '../../services/dgmomglhqyblcnlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYBLCNListFrmControllerService1: DGMOMGLHQYBLCNListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYBLCNListFrmControllerService1, 'openEdit', args, context);
        });

    }
}