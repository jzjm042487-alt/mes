
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYZPCNListFrmControllerService as DGMOMGLHQYZPCNListFrmControllerService1 } from '../../services/dgmomglhqyzpcnlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYZPCNListFrmControllerService1: DGMOMGLHQYZPCNListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLHQYZPCNListFrmControllerService1, 'openEdit', args, context);
        });

    }
}