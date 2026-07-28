
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ZPGXTQQListFrmControllerService as ZPGXTQQListFrmControllerService1 } from '../../services/zpgxtqqlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _ZPGXTQQListFrmControllerService1: ZPGXTQQListFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._ZPGXTQQListFrmControllerService1, 'openEdit', args, context);
        });

    }
}