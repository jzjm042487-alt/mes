
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WTQDFKWH104FrmControllerService as WTQDFKWH104FrmControllerService1 } from '../../services/wtqdfkwh104_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'componentOnInit'
})
export class Modalcontainer8015wtqdfkwh104componentOnInitHandler extends CommandHandler {
    constructor(
        public _WTQDFKWH104FrmControllerService1: WTQDFKWH104FrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('componentOnInit', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WTQDFKWH104FrmControllerService1, 'componentOnInit', args, context);
        });

    }
}