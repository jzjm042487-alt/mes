
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTCKLISTFrmControllerService as QTCKLISTFrmControllerService1 } from '../../services/qtcklist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'toolBarItemClick2'
})
export class toolBarItemClick2Handler extends CommandHandler {
    constructor(
        public _QTCKLISTFrmControllerService1: QTCKLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick2', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._QTCKLISTFrmControllerService1, 'toolBarItemClick2', args, context);
        });

    }
}