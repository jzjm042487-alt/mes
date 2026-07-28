
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { SytqqlistFrmControllerService as SytqqlistFrmControllerService1 } from '../../services/sytqqlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelopenEdit1'
})
export class rootviewmodelopenEdit1Handler extends CommandHandler {
    constructor(
        public _SytqqlistFrmControllerService1: SytqqlistFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('openEdit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/methods}'
                    ];
            return this.invoke(this._SytqqlistFrmControllerService1, 'openEdit', args, context);
        });

    }
}