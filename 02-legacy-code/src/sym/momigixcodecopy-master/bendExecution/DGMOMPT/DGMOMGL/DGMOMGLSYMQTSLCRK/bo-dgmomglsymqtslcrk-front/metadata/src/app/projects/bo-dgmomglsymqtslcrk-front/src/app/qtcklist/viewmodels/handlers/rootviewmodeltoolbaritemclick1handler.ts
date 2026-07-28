
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTCKLISTFrmControllerService as QTCKLISTFrmControllerService1 } from '../../services/qtcklist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class rootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _QTCKLISTFrmControllerService1: QTCKLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._QTCKLISTFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}