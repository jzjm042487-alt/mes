
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { QTCKLISTFrmControllerService as QTCKLISTFrmControllerService1 } from '../../services/qtcklist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelsearch1'
})
export class rootviewmodelsearch1Handler extends CommandHandler {
    constructor(
        public _QTCKLISTFrmControllerService1: QTCKLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('search', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._QTCKLISTFrmControllerService1, 'search', args, context);
        });

    }
}