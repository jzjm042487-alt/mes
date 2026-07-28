
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BbgxtqqlistFrmControllerService as BbgxtqqlistFrmControllerService1 } from '../../services/bbgxtqqlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _BbgxtqqlistFrmControllerService1: BbgxtqqlistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._BbgxtqqlistFrmControllerService1, 'openEdit', args, context);
        });

    }
}