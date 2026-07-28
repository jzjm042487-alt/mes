
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTRKLISTFrmControllerService as QTRKLISTFrmControllerService1 } from '../../services/qtrklist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick1'
})
export class rootviewmodeltoolBarItemClick1Handler extends CommandHandler {
    constructor(
        public _QTRKLISTFrmControllerService1: QTRKLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._QTRKLISTFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}