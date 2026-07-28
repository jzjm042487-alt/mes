
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SycnjcsjlistFrmControllerService as SycnjcsjlistFrmControllerService1 } from '../../services/sycnjcsjlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _SycnjcsjlistFrmControllerService1: SycnjcsjlistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._SycnjcsjlistFrmControllerService1, 'openEdit', args, context);
        });

    }
}